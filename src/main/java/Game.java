import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Game {

    private Cryptogram cryptogram;
    private boolean playing = true;

    Player currentPlayer;

    private ArrayList<?> cypheredAlphabet; // @TODO Huh?
    private HashMap<Character, Character> playerGameMapping; // Cipher, Guess
    private int correctGuesses;
    private int incorrectGuesses;

    Game(String cryptType){
        try {
            this.cryptogram = generateCryptogram(cryptType);  // Make our cryptogram
            this.cypheredAlphabet = cryptogram.getPhrase();
            this.playerGameMapping = new HashMap<>(); // Initialise user gusses
            Running();

        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

    }

    private void Running() {
        while (playing) {
            // Display current game state
            for (Object character : cypheredAlphabet) {
                System.out.print(character);
            }

            System.out.print("\n");

            for (Object character : cypheredAlphabet) {
                if (character.toString().equals(" ")) {
                    System.out.print(" ");
                } else {
                    if (playerGameMapping.containsKey(character)) {
                        System.out.print(playerGameMapping.get(character));
                    } else {
                        System.out.print("-");

                    }
                }
            }

            System.out.print("\n");

            // Get a user input
            enterLetter();

            checkWon();
        }

        System.out.println("Congrats! You've won\n" +correctGuesses+ " Correct guesses\n"+incorrectGuesses+" Incorrect Guesses");
        System.exit(0);
    }

    private void checkWon() {
        // Check user has entered all letters
        if (playerGameMapping.size() != cryptogram.getCryptogramAlphabet().size()) {
            return;
        }

        // Check if the user has won the game
        for(Object c:cypheredAlphabet){
            try {
                if (playerGameMapping.containsKey(c)) {
                    if (playerGameMapping.get(c) != cryptogram.getPlainLetter(c)) {
                        return; // At least one letter not correct
                    }
                }

                playing = false;

            } catch (CharacterNotFoundException e) {
                e.printStackTrace(); // @TODO
            }
        }
    }

    /**
    * Read an input from the user and add it to the list of characters the user has stored
    */
    private void enterLetter(){
        Scanner in = new Scanner(System.in);

        // Character the user wants to try and decipher
        System.out.print("Enter a character to decipher: ");
        Character input = in.nextLine().toCharArray()[0];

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
            // @TODO This should never happen. We're trying to check if a character in our
            //  cryptogram exists but it can't be found
        }
    }


    /**
     * Has the user already used this character as a guess?
     * @param guess The character already entered
     * @return if this guess has already been made
     */
    private boolean hasGuessBeenUsed(Character guess){
        return (playerGameMapping.containsValue(guess));
    }

    public String getHint(){
        return "";
    }


    public void loadPlayer(){

    }


    public void playGame(Game g){


    }


    /**
     * Create a new cryptogram of the correct type
     * @param cryptType Letter or number cyptogram
     * @return A new cryptogram
     * @throws IllegalAccessException Invalid type supplied
     */
    private Cryptogram generateCryptogram(String cryptType) throws IllegalAccessException{
        if(cryptType.equals("letter")){
            return new LetterCryptogram("test.txt");

        } else if(cryptType.equals("number")){
            return new NumberCryptogram();

        } else{
            throw new IllegalAccessException("Please enter a valid type: 'letter' or 'number'");
        }
    }




    private boolean isUndoLetter(Character input, Character guess){
        if(playerGameMapping.containsKey(input) && playerGameMapping.get(input) == guess){
            playerGameMapping.remove(input);
            return true;
        }
        return false;
    }


    public void viewFrequencies(){

    }


    public void saveGame(){
        // write to file
    }


    public Game loadGame(){
        // load from file
        return new Game("letter");
    }


    public void showSolution(){

    }

}

