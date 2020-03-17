//import com.google.gson.JsonObject;
//import org.json.JSONArray;
//import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class NumberCryptogram extends Cryptogram {

    private static final int MIN_NUMBER = 10;
    private static final int MAX_NUMBER = 99;


//    /**
//     * Generate a new Number cryptogram from a saved game file
//     * @param game JSON object from which to build a game
//     */
//    NumberCryptogram(JSONObject game) {
//
//        // Enciphered phrase
//        phrase = new ArrayList<>();
//        JSONObject phraseObject = game.getJSONObject("Phrase");
//
//        for (int i=0; i < phraseObject.length(); i++) {
//            phrase.add(phraseObject.get(String.valueOf(i)).toString());
//        }
//
//        // Enciphered mappings
//        cryptogramAlphabet = new HashMap<>(); // Enciphered > Deciphered
//        for (String enciphered:phrase) {
//            if (!cryptogramAlphabet.containsKey(enciphered)) {
//                Character deciphered = game.getJSONObject("Mappings").get(enciphered).toString().toCharArray()[0];
//                cryptogramAlphabet.put(enciphered, deciphered); // Enciphered > Actual Value
//
//                if (ALPHABET.contains(deciphered.toString())) {
//                    numberEncipheredChars++; // Number of uniquely enciphered characters
//                }
//            }
//        }
//    }

    /**
     * Generate a new cryptogram from an existing file file
     * @param file File from which to open cryptogram
     */
    NumberCryptogram(String file) {
        // Choose a phrase from the file, this is deciphered
        ArrayList<Character> deciphered = loadCryptogramFile(file);

        // Generate encrypted cryptogram - Use a HashMap to map an encrypted number to it's real value
        cryptogramAlphabet = encipherCryptogram(deciphered);
    }

    /**
     * Select a unique integer to use as encrypted value
     * @param cryptogram Current mapping from enciphered to deciphered characters
     * @return A unique integer not already in the cryptogram mapping
     */
    public String encipherCharacter(HashMap<String, Character> cryptogram) {

        int enciphered = getRandomNumber(MIN_NUMBER, MAX_NUMBER);

        // Check this character does not already have a mapping
        while (cryptogram.containsKey(String.valueOf(enciphered))) {
            enciphered = getRandomNumber(MIN_NUMBER, MAX_NUMBER);
        }

        return String.valueOf(enciphered);
    }


    public ArrayList<String> getAlphabet() {
        ArrayList<String> alphabet = new ArrayList<>();

        for (int i = MIN_NUMBER; i <= MAX_NUMBER; i++) {
            alphabet.add(String.valueOf(i));
        }

        return alphabet;
    }
}
