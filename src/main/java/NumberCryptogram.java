import java.util.ArrayList;
import java.util.HashMap;

public class NumberCryptogram extends Cryptogram {

    private static ArrayList<String> phrase; // Deciphered phrase
    private static HashMap<String, Character> cryptogramAlphabet; // Mapping from phrase to enciphered

    private static final int MIN_NUMBER = 10;
    private static final int MAX_NUMBER = 99;


    /**
     * Generate a new cryptogram randomly from the bank of available cryptograms
     */
    NumberCryptogram() {
        new NumberCryptogram("cryptograms.txt");
    }


    /**
     * Open an existing cryptogram from a file
     * @param file File from which to open cryptogram
     */
    NumberCryptogram(String file) {
        // Choose a phrase from the file, this is deciphered
        ArrayList<Character> deciphered = loadCryptogramFile(file);

        // Generate encrypted cryptogram - Use a HashMap to map an encrypted number to it's real value
        cryptogramAlphabet = encipherCryptogram(deciphered);
    }


    /**
     * @return Encrypted phrase
     */
    public ArrayList<String> getPhrase() {
        return phrase;
    }


    /**
     * @return Mapping from enciphered integer to deciphered character
     */
    public HashMap<String, Character> getCryptogramAlphabet() {
        return cryptogramAlphabet;
    }


    /**
     * Encipher a phrase and return the mappings of the numbers as a HashMap
     * CryptogramReverse is used to keep a temp record of what deciphered numbers have already been used
     *
     * @param phraseToEncrypt Array of numbers that make up the deciphered phrase
     * @return A mapping from enciphered to deciphered characters
     */
    private HashMap<String, Character> encipherCryptogram(ArrayList<Character> phraseToEncrypt) {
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

            // @TODO Only encipher certain chars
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
     * Select a unique integer to use as encrypted value
     * @param cryptogram Current mapping from enciphered to deciphered characters
     * @return A unique integer not already in the cryptogram mapping
     */
    private String encipherCharacter(HashMap<String, Character> cryptogram) {

        int enciphered = getRandomNumber(MIN_NUMBER, MAX_NUMBER);

        // Check this character does not already have a mapping
        while (cryptogram.containsKey(String.valueOf(enciphered))) {
            enciphered = getRandomNumber(MIN_NUMBER, MAX_NUMBER);
        }

        return String.valueOf(enciphered);
    }


    /**
     * @return Number of times each integer is used in cryptogram
     */
    public HashMap<String, Integer> getFrequencies() {
        HashMap<String, Integer> frequencies = new HashMap<>();

        for (String c:getPhrase()) {
            if (frequencies.containsKey(c)) {
                frequencies.put(String.valueOf(c), frequencies.get(c) + 1);
            } else {
                frequencies.put(String.valueOf(c), 1);
            }
        }

        return frequencies;
    }


    public ArrayList<String> getAlphabet() {
        ArrayList<String> alphabet = new ArrayList<>();

        for (int i = MIN_NUMBER; i <= MAX_NUMBER; i++) {
            alphabet.add(String.valueOf(i));
        }

        return alphabet;
    }
}
