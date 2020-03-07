import java.io.File;
import java.io.IOException;
import java.text.CharacterIterator;
import java.text.StringCharacterIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

abstract class Cryptogram {

    private static final String filepath = "src/main/resources/"; // Path to cryptogram files
    final static String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrztuvwxyz"; // Available alphabet

    abstract public ArrayList<?> getPhrase();
    abstract public HashMap<?, Character> getCryptogramAlphabet();
    abstract public HashMap<?, Integer> getFrequencies();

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
     * Return the unencrypted value of this character
     * @param cryptoLetter The encrypted character
     * @return Decrypted character
     */
    char getPlainLetter(Object cryptoLetter) throws CharacterNotFoundException {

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
}
