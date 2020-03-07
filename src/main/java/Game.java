import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Game {

    private Cryptogram cryptogram;
    private String filepath;

    private boolean playing = true;

    private HashMap<Character, Character> playerGameMapping = new HashMap<>(); // Cipher, Guess
    private int correctGuesses;
    private int incorrectGuesses;

    /**
     * Create a new game with the specified type
     * @param cryptogramType Type of cryptogram to be played, letter or cryptogram
     * @param filepath Path to our cryptogram puzzles
     */
    Game(String cryptogramType, String filepath){
        try {
            this.filepath = filepath;
            this.cryptogram = generateCryptogram(cryptogramType);  // Make our cryptogram

            Running();

        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

    }

    /**
     * Main game loop. We will keep going until the player wins the game
     */
    private void Running() {
        while (playing) {
            // Display enciphered phrase
            System.out.println(cryptogram.displayEncryptedPhrase());

            displayGuesses();

            checkWon();

            if (playing) {
                enterLetter(); // Get a user input
            }
        }

        System.out.println("\nCongrats! You've won\n" +correctGuesses+ " Correct guesses\n"+incorrectGuesses+" Incorrect Guesses");
        System.exit(0);
    }

    private void displayGuesses() {
        // Display current guesses
        for (Object character : cryptogram.getPhrase()) {
            if (character.toString().equals(" ")) {
                System.out.print(" ");
            } else {
                if (playerGameMapping.containsKey(character.toString().toCharArray()[0])) {
                    System.out.print(playerGameMapping.get(character.toString().toCharArray()[0]));
                } else {
                    System.out.print("-");
                }

                if (cryptogram.getClass() == NumberCryptogram.class) {
                    System.out.print(" ");
                }
            }
        }
    }

    private void checkWon() {
        System.out.println();
        // Check user has entered all letters
        if (playerGameMapping.size() != cryptogram.getCryptogramAlphabet().size()) {
            return;
        }

        // Check if the user has won the game
        for(Object c:cryptogram.getPhrase()){
            try {
                if (playerGameMapping.containsKey(c.toString().toCharArray()[0])) {
                    if (playerGameMapping.get(c.toString().toCharArray()[0]) != cryptogram.getPlainLetter(c)) {
                        return; // At least one letter not correct
                    }
                }

            } catch (CharacterNotFoundException e) {
                e.printStackTrace(); // @TODO
            }
        }

        playing = false;
    }

    /**
    * Read an input from the user and add it to the list of characters the user has stored
    */
    private void enterLetter(){
        System.out.print("\n");

        Scanner in = new Scanner(System.in);

        // Character the user wants to try and decipher
        System.out.print("Enter a character to decipher: ");
        char input = in.nextLine().toCharArray()[0];

        boolean exists = false;
        for (Object o:cryptogram.getPhrase()) {
            if (o.toString().charAt(0) == input) {
                exists = true;
            }
        }

        if (!exists) {
            System.out.println("Error, this character does not exist in our cryptogram.\n\n");
            return;
        }


        // Character the user thinks this represents
        System.out.print("Enter the value you think this represents: ");
        Character guess = in.nextLine().toCharArray()[0];

        if(!isUndoLetter(input, guess)){

            if (hasGuessBeenUsed(guess)) {
                System.out.println("Error, this guess has already been used. Please un-assign this letter or try again.\n\n");
                return;
            }

            // Add this to the user guesses
            playerGameMapping.put(input, guess);
        }

        checkLetter(input, guess);

        System.out.print("\n\n");
    }


    private void checkLetter(Character input, Character guess) {

        try {
            if (cryptogram.getPlainLetter(input) == guess) {
                correctGuesses ++;
            } else {
                incorrectGuesses ++;
            }
        } catch (CharacterNotFoundException e) {
            incorrectGuesses ++;
        }
    }


    /**
     * Has the user already used this character as a guess?
     * @param guess The character already entered
     * @return if this guess has already been made
     */
    private boolean hasGuessBeenUsed(Character guess){
        return (playerGameMapping.containsValue(guess.toString().charAt(0)));
    }


    public String getHint(){
        return "";
    }

    public void loadPlayer(){}

    public void playGame(Game g){}


    /**
     * Create a new cryptogram of the correct type
     * @param cryptType Letter or number cryptogram
     * @return A new cryptogram
     * @throws IllegalAccessException Invalid type supplied
     */
    private Cryptogram generateCryptogram(String cryptType) throws IllegalAccessException{
        if(cryptType.equals("letter")){
            return new LetterCryptogram(filepath);

        } else if(cryptType.equals("number")){
            return new NumberCryptogram(filepath);

        } else{
            throw new IllegalAccessException("Please enter a valid type: 'letter' or 'number'");
        }
    }


    /**
     * Check if the user is trying to undo a letter
     * @param input The character they are currently guessing
     * @param guess The guess made for this character
     * @return If this is an undo move
     */
    private boolean isUndoLetter(Character input, Character guess){
        if(playerGameMapping.containsKey(input) && playerGameMapping.get(input) == guess){
            playerGameMapping.remove(input);
            return true;
        }
        return false;
    }


    public void viewFrequencies(){}

    public void saveGame(){}

    public Game loadGame(){ return null; }

    public void showSolution(){}

}

