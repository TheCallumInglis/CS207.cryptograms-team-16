import java.util.ArrayList;
import java.util.HashMap;


// Each letter is assigned a number
public class NumberCryptogram extends Cryptogram {

    /**
     * Generate a new cryptogram randomly from the bank of available cryptograms
     */
    public NumberCryptogram() {
        new NumberCryptogram("number-cryptograms.txt");
    }


    /**
     * Open an existing cryptogram from a file
     * @param file File from which to open cryptogram
     */
    public NumberCryptogram(String file) {
        // Choose a phrase from the file, this is deciphered
        ArrayList<Character> deciphered = loadCryptogramFile(file);

        // Generate encrypted cryptogram - Use a HashMap to map an encrypted number to it's real value
        cryptogramAlphabet = encipherCryptogram(deciphered);
    }

    /**
     * Select a unique character from our alphabet
     * @param cryptogram Current mapping from enciphered to deciphered characters
     * @return A unique character not already in the cryptogram mapping
     */
    protected Character encipherCharacter(HashMap<Character, Character> cryptogram) {
        int MIN = 10;
        int MAX = 99;

        char enciphered = (char) getRandomNumber(MIN, MAX);

        // Check this character does not already have a mapping
        while (cryptogram.containsKey(enciphered)) {
            enciphered = (char) getRandomNumber(MIN, MAX);
        }

        return enciphered;
    }
}
