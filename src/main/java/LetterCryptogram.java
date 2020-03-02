import java.util.*;
import java.io.*;


public class LetterCryptogram implements Cryptogram {

    private final ArrayList<Character> phrase;
    private final ArrayList<Character> cryptogramAlphabet;

    /**
     * Open an existing cryptogram from a file
     * @param file File from which to open cryptogram
     */
    public LetterCryptogram(String file) {
        ArrayList<ArrayList<Character>> cryptogram = loadCryptogramFile(file);

        this.phrase = cryptogram.get(0); // Decrypted Alphabet
        this.cryptogramAlphabet = cryptogram.get(1); // Encrypted Alphabet
    }

    /**
     * Generate a new cryptogram
     */
    public LetterCryptogram() {
        ArrayList<ArrayList<Character>> cryptogram = loadCryptogramFile("letter-cryptograms.txt");

        this.phrase = cryptogram.get(0); // Decrypted Alphabet
        this.cryptogramAlphabet = cryptogram.get(1); // Encrypted Alphabet
    }

    /**
     * @return
     */
    public HashMap<Character, Integer> getFrequencies() {
        // @TODO Implement
        return null;
    }

    /**
     * Load all cryptograms from the file and choose a random game
     * @return New cryptogram
     */
    public ArrayList<ArrayList<Character>> loadCryptogramFile(String filename) {

        // Open file
        List<String> lines = new ArrayList<>();

        File file = new File(filepath + filename);
        try {
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine())
                lines.add(sc.nextLine());

        } catch (IOException e) {
            System.out.println("Unable to locate cryptogram file. Please ensure this file exists: " + filepath + filename);
            return null;
        }

        // Choose random line number
        int randomLine = lines.size() - 1; // @TODO get a random integer between 0 and size of list

        // Separate decrypted & encrypted strings
        String[] puzzle = lines.get(randomLine).split("|");
        String decrypted_puzzle = puzzle[0];
        String encrypted_puzzle = puzzle[1];

        // Check lengths are the same
        if (decrypted_puzzle.length() != encrypted_puzzle.length()) {
            System.out.println("Error: Unexpected input. Decrypted & encrypted strings do not match");
            return null;
        }

        // Array for decrypted & encrypted strings
        ArrayList<ArrayList<Character>> cryptogram = new ArrayList<>();

        ArrayList<Character> decrypted = new ArrayList<>();
        ArrayList<Character> encrypted = new ArrayList<>();

        // Add each character to the appropriate array
        for (int i = 0; i < encrypted_puzzle.length(); i++) {
            decrypted.add(encrypted_puzzle.charAt(i));
            encrypted.add(encrypted_puzzle.charAt(i));
        }

        // Combine to array
        cryptogram.add(decrypted);
        cryptogram.add(encrypted);


        // Return ArrayList
        return cryptogram;
    }

    /**
     * Return the unencrypted value of this character
     * @param cryptoLetter The encrypted character
     * @return Decrypted character
     */
    public char getPlainLetter(char cryptoLetter) throws CharacterNotFoundException {
        int index = cryptogramAlphabet.indexOf(cryptoLetter);

        if (index == -1) {
            throw new CharacterNotFoundException(cryptoLetter);

        } else {
            return phrase.get(index);
        }
    }
}
