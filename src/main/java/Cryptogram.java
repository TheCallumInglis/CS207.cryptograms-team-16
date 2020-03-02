import java.util.ArrayList;
import java.util.HashMap;

public interface Cryptogram {
//    ArrayList<Character> phrase = null;
//    ArrayList<Character> cryptogramAlphabet = new ArrayList<>();

    String filepath = "src/main/resources/";


    /**
     * @return frequency of each character in the game
     */
    HashMap<Character, Integer> getFrequencies();

    /**
     * Load a new cryptogram from a file
     * @param filename Name of the file to load
     * @return A new cryptogram from file
     */
    ArrayList<ArrayList<Character>> loadCryptogramFile(String filename);
}
