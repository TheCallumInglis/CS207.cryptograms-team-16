import java.util.ArrayList;
import java.util.HashMap;

public class NumberCryptogram extends Cryptogram {

    private final ArrayList<Character> cryptogramAlphabet = null;

    /**
     * Open an existing cryptogram from a file
     * @param file File from which to open cryptogram
     */
    public NumberCryptogram(String file) {
        ArrayList<Character> cryptogram = loadCryptogramFile(file);

    }

    /**
     * Generate a new cryptogram
     */
    public NumberCryptogram() {
        ArrayList<Character> cryptogram = loadCryptogramFile("number-cryptogram");


    }

    /**
     * @return Frequencies of each letter
     */
    public HashMap<Character, Integer> getFrequencies() {
        // @TODO Implement
        return null;
    }

    public ArrayList<Character> loadCryptogramFile(String filename) {
        // @TODO Implement
        return null;
    }

    /**
     * Return the unencrypted value of this integer
     * @param cryptoNumber The encrypted integer
     * @return Decrypted character
     */
    public char getPlainLetter(char cryptoNumber) throws CharacterNotFoundException {

        return ' ';
//        int index = cryptogramAlphabet.indexOf(cryptoNumber);
//
//        if (index == -1) {
//            throw new IntegerNotFoundException(cryptoNumber);
//
//        } else {
//            return phrase.get(index);
//        }
    }


}
