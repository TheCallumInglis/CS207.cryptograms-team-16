import java.util.ArrayList;
import java.util.HashMap;

public class LetterCryptogram extends Cryptogram {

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
     * Select a unique character to use as and encrypted value
     * @param cryptogram Current mapping from enciphered to deciphered characters
     * @return A unique character not already in the cryptogram mapping
     */
    public String encipherCharacter(HashMap<String, Character> cryptogram) {
        int MAX = ALPHABET.length() - 1;

        // Choose a random character to map to from the alphabet
        String enciphered = String.valueOf(ALPHABET.charAt(getRandomNumber(0, MAX)));

        // Check this character does not already have a mapping
        while (cryptogram.containsKey(enciphered)) {
            enciphered = String.valueOf(ALPHABET.charAt(getRandomNumber(0, MAX)));
        }

        return enciphered;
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
