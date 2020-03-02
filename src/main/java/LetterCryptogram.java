import java.util.ArrayList;
import java.util.HashMap;

public class LetterCryptogram extends Cryptogram {

    /**
     * Generate a new cryptogram randomly from the bank of available cryptograms
     */
    public LetterCryptogram() {
        new LetterCryptogram("letter-cryptograms.txt");
    }


    /**
     * Open an existing cryptogram from a file
     * @param file File from which to open cryptogram
     */
    public LetterCryptogram(String file) {
        // Choose a phrase from the file, this is deciphered
        ArrayList<Character> deciphered = loadCryptogramFile(file);

        // Generate encrypted cryptogram - Use a HashMap to map an encrypted letter to it's real value
        cryptogramAlphabet = encipherCryptogram(deciphered);
    }


    /**
     * Select a unique character from our alphabet
     * @param cryptogram Current mapping from enciphered to deciphered characters
     * @return A unique character not already in the cryptogram mapping
     */
    protected Character encipherCharacter(HashMap<Character, Character> cryptogram) {
        int MAX = ALPHABET.length() - 1;

        // Choose a random character to map to from the alphabet
        char enciphered = ALPHABET.charAt(getRandomNumber(0, MAX));

        // Check this character does not already have a mapping
        while (cryptogram.containsKey(enciphered)) {
            enciphered = ALPHABET.charAt(getRandomNumber(0, MAX));
        }

        return enciphered;
    }
}
