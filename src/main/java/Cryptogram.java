import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;

import java.io.File;
import java.io.IOException;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

abstract class Cryptogram {

    final static String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"; // Available alphabet - Characters that we can encrypt
    private static ArrayList<String> phrase; // Deciphered phrase

    private static final String filepath = "src/main/resources/"; // Path to cryptogram file
    private int numberEncipheredChars; // Number of distinct characters enciphered in this cryptogram
    HashMap<String, Character> cryptogramAlphabet; // Mapping from phrase to enciphered

    abstract public ArrayList<String> getAlphabet();
    protected abstract String encipherCharacter(HashMap<String, Character> cryptogram);


    /**
     * Load all cryptograms from the file and choose a random cryptogram to play
     * @return New deciphered cryptogram
     */
    ArrayList<Character> loadCryptogramFile(String filename) {

        // Load all cryptograms from file
        ArrayList<String> cryptograms = loadCryptograms(filename);

        // Ensure cryptograms loaded correctly
        if (cryptograms == null) { return null; }

        // Choose random cryptogram
        int random = getRandomNumber(0, cryptograms.size() - 1);
        String cryptogramString = cryptograms.get(random);

        // Convert String to ArrayList of characters
        ArrayList<Character> cryptogram = new ArrayList<>();
        CharacterIterator it = new StringCharacterIterator(cryptogramString);

        while (it.current() != CharacterIterator.DONE) {
            cryptogram.add(it.current());
            it.next();
        }

        return cryptogram;
    }


    /**
     * Load all cryptogram(s) from given file into an array list
     * NOTE: If opening a users' saved cryptogram, then there will only be one item in the ArrayList
     * @param filename File where cryptogram(s) are stored
     * @return ArrayList of cryptograms from this file
     */
    ArrayList<String> loadCryptograms(String filename) {
        ArrayList<String> cryptograms = new ArrayList<>();

        File file = new File(filepath + filename);

        try {
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine())
                cryptograms.add(sc.nextLine());

        } catch (IOException e) {
            System.out.println("Unable to locate cryptogram file. Please ensure this file exists: " + filepath + filename);
            return null;
        }

        return cryptograms;
    }


    /**
     * Return the unencrypted value of this character
     * @param cryptoLetter The encrypted character
     * @return Decrypted character
     */
    char getPlainLetter(String cryptoLetter) throws CharacterNotFoundException {

        if (!getCryptogramAlphabet().containsKey(cryptoLetter)) {
            throw new CharacterNotFoundException(cryptoLetter);
        }

        return getCryptogramAlphabet().get(cryptoLetter);
    }

    /**
     * Generate a random number between two given values
     * @param min Minimum value
     * @param max Maximum value
     * @return A random number between min & max
     */
    int getRandomNumber(int min, int max) {
        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }

    /**
     * @return Enciphered phrase as a string
     */
    String displayEncryptedPhrase() {
        StringBuilder response = new StringBuilder();

        for (Object character : getPhrase()) {
            response.append(character);

            if (getClass() == NumberCryptogram.class) {
                response.append(" ");
            }
        }

        return response.toString();
    }

    /* Return number of distinct characters enciphered */
    int getNumberEncipheredChars(){
        return this.numberEncipheredChars;
    }


    /**
     * Encipher a phrase and return the mappings of the numbers as a HashMap
     * CryptogramReverse is used to keep a temp record of what deciphered numbers have already been used
     *
     * @param phraseToEncrypt Array of numbers that make up the deciphered phrase
     * @return A mapping from enciphered to deciphered characters
     */
    HashMap<String, Character> encipherCryptogram(ArrayList<Character> phraseToEncrypt) {
        HashMap<String, Character> cryptogram = new HashMap<>(); // Enciphered > Deciphered
        HashMap<Character, String> cryptogramReverse = new HashMap<>(); // Deciphered > Enciphered

        phrase = new ArrayList<>(); // Encrypted Phrase

        // For each character, assign it an enciphered value
        for (Character c:phraseToEncrypt) {

            // Ensure this does not already exist
            if (cryptogram.containsValue(c)) {
                phrase.add(cryptogramReverse.get(c));
                continue;
            }

            // We will only modify what we consider to be a character
            if (ALPHABET.indexOf(c) == -1) {
                cryptogram.put(String.valueOf(c), c);
                cryptogramReverse.put(c, String.valueOf(c));
                phrase.add(String.valueOf(c));
                continue;
            }

            // Generate a random character to map this to
            String enciphered = encipherCharacter(cryptogram);

            // Add this to our mappings
            cryptogram.put(enciphered, c); // Enciphered > Actual Value
            cryptogramReverse.put(c, enciphered);
            phrase.add(enciphered);

            // Increment number of distinct characters enciphered
            numberEncipheredChars++;
        }

        return cryptogram;
    }

    /**
     * @return Encrypted phrase
     */
    ArrayList<String> getPhrase() {
        return phrase;
    }


    /**
     * @return Number of times each character is used in cryptogram
     */
    HashMap<String, Integer> getFrequencies() {
        HashMap<String, Integer> frequencies = new HashMap<>();

        for (String c:getPhrase()) {
            if (frequencies.containsKey(c)) {
                frequencies.put(c, frequencies.get(c) + 1);
            } else {
                frequencies.put(c, 1);
            }
        }

        return frequencies;
    }

    /**
     * @return Mapping from enciphered character to deciphered character
     */
    HashMap<String, Character> getCryptogramAlphabet() {
        return cryptogramAlphabet;
    }


    /**
     * Save the current state of the cryptogram to a file
     * @param playerGameMapping Mapping from Enciphered character to the players' guess for current cryptogram
     * @param correctGuesses Number of correct guesses made by the player so far
     * @param incorrectGuesses Number of incorrect guesses made by the player so far
     * @param charactersPlayed List of characters player by the player, in the order they were played
     */
    void saveCryptogram(HashMap<String, Character> playerGameMapping, int correctGuesses, int incorrectGuesses, ArrayList<String> charactersPlayed) {

        String filename = "PLAYER_ID.json"; // @TODO Should be the a unique identifier for the player

        // Create a JSON object to store current game state
        JsonObject output = new JsonObject();
        output.addProperty("Player", "PLAYER_ID"); // @TODO Should be the a unique identifier for the player
        output.addProperty("Type", getClass().getName());
        output.addProperty("correctGuesses", correctGuesses);
        output.addProperty("incorrectGuesses", incorrectGuesses);


        // Create JSON Object for enciphered phrase & characters that the player has entered so far
        output.add("Enciphered", arrayToJson(phrase));


        // Correct Mappings, ensure we only save once
        JsonObject mappings = new JsonObject(); // Enciphered: Correct Value
        for (String p:phrase) {
            try {
                mappings.addProperty(p, getPlainLetter(p));
            } catch (CharacterNotFoundException e){
                mappings.addProperty(p, p);
            }
        }
        output.add("Mappings", mappings);


        // Player guesses
        JsonObject guesses = new JsonObject(); // Enciphered: Guess
        playerGameMapping.forEach(guesses::addProperty);
        output.add("Guesses", guesses);


        // Characters the user has played and in the order they have been played - allows for undo-ing a move
        output.add("CharactersUsed", arrayToJson(charactersPlayed));

        // Save object to file
        FileService fileService = new FileService(filename);
        System.out.println("Saving to file: " + fileService.save(output));

        System.out.println(output.toString());
    }

    /**
     * @param array Array of string values to be converted to a JSON object
     * @return JSON Object of array values: Index > Value
     */
    private JsonObject arrayToJson(ArrayList<String> array) {

        JsonObject json = new JsonObject();
        for (int i = 0; i < array.size(); i++) {
            json.addProperty(String.valueOf(i), array.get(i));
        }

        return json;
    }
}
