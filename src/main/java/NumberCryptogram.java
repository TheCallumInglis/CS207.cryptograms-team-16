import java.util.ArrayList;
import java.util.HashMap;

public class NumberCryptogram implements Cryptogram {

    private final ArrayList<Character> phrase;
    private final ArrayList<Character> cryptogramAlphabet;

    /**
     * Open an existing cryptogram from a file
     * @param file File from which to open cryptogram
     */
    public NumberCryptogram(String file) {
        ArrayList<ArrayList<Character>> cryptogram = loadCryptogramFile(file);

        this.phrase = cryptogram.get(0); // Decrypted Alphabet
        this.cryptogramAlphabet = cryptogram.get(1); // Encrypted Alphabet
    }

    /**
     * Generate a new cryptogram
     */
    public NumberCryptogram() {
        ArrayList<ArrayList<Character>> cryptogram = loadCryptogramFile("number-cryptogram");

        this.phrase = cryptogram.get(0); // Decrypted Alphabet
        this.cryptogramAlphabet = cryptogram.get(1); // Encrypted Alphabet
    }

    /**
     * @return Frequencies of each letter
     */
    public HashMap<Character, Integer> getFrequencies() {
        // @TODO Implement
        return null;
    }

    public ArrayList<ArrayList<Character>> loadCryptogramFile(String filename) {
        // @TODO Implement
        return null;
    }

    /**
     * Return the unencrypted value of this integer
     * @param cryptoNumber The encrypted integer
     * @return Decrypted character
     */
    public char getPlainLetter(int cryptoNumber) throws IntegerNotFoundException {

        int index = cryptogramAlphabet.indexOf(cryptoNumber);

        if (index == -1) {
            throw new IntegerNotFoundException(cryptoNumber);

        } else {
            return phrase.get(index);
        }
    }
}
