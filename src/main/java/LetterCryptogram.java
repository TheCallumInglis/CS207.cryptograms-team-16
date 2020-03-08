import java.util.ArrayList;
import java.util.HashMap;

public class LetterCryptogram extends Cryptogram {

    private static ArrayList<String> phrase; // Deciphered phrase
    private static HashMap<String, Character> cryptogramAlphabet; // Mapping from phrase to enciphered

    /* Generate a new cryptogram randomly from the bank of available cryptograms */
    LetterCryptogram() {
        new LetterCryptogram("cryptograms.txt");
    }


    /**
     * Open an existing cryptogram from a file
     * @param file File from which to open cryptogram
     */
    LetterCryptogram(String file) {
        // Choose a phrase from the file, this is deciphered
        ArrayList<Character> deciphered = loadCryptogramFile(file);

        // Generate encrypted cryptogram - Use a HashMap to map an encrypted letter to it's real value
        cryptogramAlphabet = encipherCryptogram(deciphered);
    }


    /**
     * @return Encrypted phrase
     */
    public ArrayList<String> getPhrase() {
        return phrase;
    }


    /**
     * @return Mapping from enciphered to deciphered characters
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
     * Select a unique character to use as and encrypted value
     * @param cryptogram Current mapping from enciphered to deciphered characters
     * @return A unique character not already in the cryptogram mapping
     */
    private String encipherCharacter(HashMap<String, Character> cryptogram) {
        int MAX = ALPHABET.length() - 1;

        // Choose a random character to map to from the alphabet
        String enciphered = String.valueOf(ALPHABET.charAt(getRandomNumber(0, MAX)));

        // Check this character does not already have a mapping
        while (cryptogram.containsKey(enciphered)) {
            enciphered = String.valueOf(ALPHABET.charAt(getRandomNumber(0, MAX)));
        }

        return enciphered;
    }


    /**
     * @return Number of times each character is used in cryptogram
     */
    public HashMap<String, Integer> getFrequencies() {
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

    public ArrayList<String> getAlphabet() {
        char[] temp = ALPHABET.toCharArray();

        ArrayList<String> alphabet = new ArrayList<>();

        for (char c:temp) {
            alphabet.add(String.valueOf(c));
        }

        return alphabet;
    }
}
