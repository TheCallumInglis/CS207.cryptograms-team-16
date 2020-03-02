import java.io.File;
import java.io.IOException;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

abstract class Cryptogram {
    protected static ArrayList<Character> phrase; // Deciphered phrase
    protected static HashMap<Character, Character> cryptogramAlphabet; // Mapping from phrase to enciphered

    protected static final String filepath = "src/main/resources/";

    // Available alphabet
    protected final static String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrztuvwxyz";

    /**
     * Generate a random number between two given values
     * @param min Minimum value
     * @param max Maximum value
     * @return A random number between min & max
     */
    protected int getRandomNumber(int min, int max) {
        Random r = new Random();
        return r.nextInt((max - min) + 1) + min;
    }


    public ArrayList<Character> getPhrase() {
        return phrase;
    }


    public HashMap<Character, Character> getCryptogramAlphabet() {
        return cryptogramAlphabet;
    }

    /**
     * Encipher a phrase and return the mappings of the numbers as a HashMap
     * CryptogramReverse is used to keep a temp record of what deciphered numbers have already been used
     *
     * @param phraseToEncrypt Array of numbers that make up the deciphered phrase
     * @return A mapping from enciphered to deciphered characters
     */
    public HashMap<Character, Character> encipherCryptogram(ArrayList<Character> phraseToEncrypt) {
        HashMap<Character, Character> cryptogram = new HashMap<>(); // Enciphered > Deciphered
        HashMap<Character, Character> cryptogramReverse = new HashMap<>(); // Deciphered > Enciphered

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
                cryptogram.put(c, c);
                cryptogramReverse.put(c, c);
                phrase.add(c);
                continue;
            }

            // Generate a random character to map this to
            Character enciphered = encipherCharacter(cryptogram);

            // Add this to our mappings
            cryptogram.put(enciphered, c); // Enciphered > Actual Value
            cryptogramReverse.put(c, enciphered);
            phrase.add(enciphered);
        }

        return cryptogram;
    }

    abstract Character encipherCharacter(HashMap<Character, Character> cryptogram);


    /**
     * Load all cryptograms from the file and choose a random cryptogram to play
     * @return New deciphered cryptogram
     */
    public ArrayList<Character> loadCryptogramFile(String filename) {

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
    private ArrayList<String> loadCryptograms(String filename) {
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
     * @return Number of times each character is used in cryptogram
     */
    public HashMap<Character, Integer> getFrequencies() {
        HashMap<Character, Integer> frequencies = new HashMap<>();

        for (Character c:phrase) {
            if (frequencies.containsKey(c)) {
                frequencies.put(c, frequencies.get(c) + 1);
            } else {
                frequencies.put(c, 1);
            }
        }

        return frequencies;
    }


    /**
     * Return the unencrypted value of this character
     * @param cryptoLetter The encrypted character
     * @return Decrypted character
     */
    public char getPlainLetter(char cryptoLetter) throws CharacterNotFoundException {

        if (!cryptogramAlphabet.containsKey(cryptoLetter)) {
            throw new CharacterNotFoundException(cryptoLetter);
        }

        return cryptogramAlphabet.get(cryptoLetter);
    }
}
