import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

abstract class Cryptogram {
    protected static ArrayList<Character> phrase; // Deciphered phrase
    protected static HashMap<Character, Character> cryptogramAlphabet; // Mapping from phrase to enciphered

    protected static final String filepath = "src/main/resources/";


    /**
     * @return frequency of each character in the game
     */
    abstract HashMap<Character, Integer> getFrequencies();

    /**
     * Load a new cryptogram from a file
     * @param filename Name of the file to load cryptograms from
     */
    abstract ArrayList<Character> loadCryptogramFile(String filename);


    abstract char getPlainLetter(char cryptoLetter) throws CharacterNotFoundException;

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
}
