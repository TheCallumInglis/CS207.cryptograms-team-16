import java.util.ArrayList;
import java.util.HashMap;

public class NumberCryptogram extends Cryptogram {

    private static ArrayList<Integer> phrase; // Deciphered phrase
    private static HashMap<Integer, Character> cryptogramAlphabet; // Mapping from phrase to enciphered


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
    private NumberCryptogram(String file) {
        // Choose a phrase from the file, this is deciphered
        ArrayList<Character> deciphered = loadCryptogramFile(file);

        // Generate encrypted cryptogram - Use a HashMap to map an encrypted number to it's real value
        cryptogramAlphabet = encipherCryptogram(deciphered);
    }


    /**
     * @return Encrypted phrase
     */
    public ArrayList<Integer> getPhrase() {
        return phrase;
    }


    /**
     * @return Mapping from enciphered integer to deciphered character
     */
    public HashMap<Integer, Character> getCryptogramAlphabet() {
        return cryptogramAlphabet;
    }


    /**
     * Encipher a phrase and return the mappings of the numbers as a HashMap
     * CryptogramReverse is used to keep a temp record of what deciphered numbers have already been used
     *
     * @param phraseToEncrypt Array of numbers that make up the deciphered phrase
     * @return A mapping from enciphered to deciphered characters
     */
    private HashMap<Integer, Character> encipherCryptogram(ArrayList<Character> phraseToEncrypt) {
        HashMap<Integer, Character> cryptogram = new HashMap<>(); // Enciphered > Deciphered
        HashMap<Character, Integer> cryptogramReverse = new HashMap<>(); // Deciphered > Enciphered

        phrase = new ArrayList<>(); // Encrypted Phrase

        // For each character, assign it an enciphered value
        for (Character c:phraseToEncrypt) {

            // Ensure this does not already exist
            if (cryptogram.containsValue(c)) {
                phrase.add(cryptogramReverse.get(c));
                continue;
            }

            // Generate a random character to map this to
            Integer enciphered = encipherCharacter(cryptogram);

            // Add this to our mappings
            cryptogram.put(enciphered, c); // Enciphered > Actual Value
            cryptogramReverse.put(c, enciphered);
            phrase.add(enciphered);
        }

        return cryptogram;
    }


    /**
     * Select a unique integer to use as encrypted value
     * @param cryptogram Current mapping from enciphered to deciphered characters
     * @return A unique integer not already in the cryptogram mapping
     */
    private Integer encipherCharacter(HashMap<Integer, Character> cryptogram) {
        int MIN = 10;
        int MAX = 99;

        int enciphered = getRandomNumber(MIN, MAX);

        // Check this character does not already have a mapping
        while (cryptogram.containsKey(enciphered)) {
            enciphered = getRandomNumber(MIN, MAX);
        }

        return enciphered;
    }


    /**
     * @return Number of times each integer is used in cryptogram
     */
    public HashMap<?, Integer> getFrequencies() {
        HashMap<Integer, Integer> frequencies = new HashMap<>();

        for (Integer c:getPhrase()) {
            if (frequencies.containsKey(c)) {
                frequencies.put(c, frequencies.get(c) + 1);
            } else {
                frequencies.put(c, 1);
            }
        }

        return frequencies;
    }

}
