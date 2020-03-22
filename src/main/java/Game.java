import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class Game {

    private Cryptogram cryptogram;
    private String filepath;

    private boolean playing = true;
    private HashMap<String, Character> playerGameMapping = new HashMap<>(); // Cipher, Guess
    private int correctGuesses;
    private int incorrectGuesses;
    private int totalGuesses;
    private double guessAccuracy;
    private ArrayList<String> charactersPlayed = new ArrayList<>();

    public final static String ESCAPE_DELIMITER = "\\|";
    public final static String DELIMITER = "|";

    private Player player;

    /**
     * Create a new game with the specified type
     *
     * @param cryptogramType Type of cryptogram to be played, letter or cryptogram
     * @param filepath       Path to our cryptogram puzzles
     */
    Game(Player player, String cryptogramType, String filepath) {
        try {
            this.player = player;
            this.filepath = filepath;
            this.cryptogram = generateCryptogram(cryptogramType);  // Make our cryptogram

        } catch (IllegalAccessException e) {
            e.printStackTrace(); // @TODO  Handle this exception
        }
    }

    /**
     * Try and resume a new game for the current player
     * @param player Current player
     */
    Game(Player player) throws FileNotFoundException {
        this.player = player;

        // Filepath for this users' saved game
        String savedGameFilepath = "stateful/" + player.getUsername() + ".txt";

        // Try and load the game
        FileService fileService = new FileService(savedGameFilepath);
        ArrayList<String> game = fileService.read();

        // No saved game found
        if (game == null) { throw new FileNotFoundException("File not found"); }

        // Setup The Game
        this.cryptogram = generateCryptogram(game);
        if (this.cryptogram == null) { throw new FileNotFoundException("Invalid game type"); }
    }


    /**
     * Create a new cryptogram of the correct type
     *
     * @param cryptType Letter or number cryptogram
     * @return A new cryptogram
     * @throws IllegalAccessException Invalid type supplied
     */
    Cryptogram generateCryptogram(String cryptType) throws IllegalAccessException {
        if (cryptType.equals("letter")) {
            player.incrementCryptogramsPlayed();
            return new LetterCryptogram(filepath);

        } else if (cryptType.equals("number")) {
            player.incrementCryptogramsPlayed();
            return new NumberCryptogram(filepath);

        } else {
            throw new IllegalAccessException("Please enter a valid type: 'letter' or 'number'");
        }
    }

    /**
     * Create a new cryptogram built from a saved instance
     * @param game The array from which the cryptogram should be built
     * @return A new cryptogram
     */
    private Cryptogram generateCryptogram(ArrayList<String> game) {

        /*
        File Format will be:
        [Line 0] {Username}
        [Line 1] Cryptogram Type {Class name}
        [Line 2] Number of {correct guesses}
        [Line 3] Number of {incorrect guesses}
        [Line 4] Enciphered {phrase}, pipe separated
        [Line 5] {Enciphered} > {Deciphered} Mapping, pipe separated. Actual Mapping
        [Line 6] {Enciphered} > {Guess} Mapping, pipe separated. Player Guesses
        [Line 7] {charactersPlayed} by the player, pipe separated. Used to undo a move
         */

        // Populate player guesses (Line 2 & 3)
        correctGuesses = Integer.parseInt(game.get(2));
        incorrectGuesses = Integer.parseInt(game.get(3));


        // charactersPlayed by the user (Line 7)
        ArrayList<String> charactersPlayedArr = new ArrayList<>(Arrays.asList(game.get(7).split(ESCAPE_DELIMITER)));

        // List of characters the user has made guesses for (Line 6)
        charactersPlayed.addAll(charactersPlayedArr);

        // Player game mappings - Guesses that the user has already made {enciphered} > {deciphered}
        ArrayList<String> line6 = new ArrayList<>(Arrays.asList(game.get(6).split(ESCAPE_DELIMITER)));

        for (String guess:line6) {
            if (!guess.equals("")) {
                String[] guessParsed = guess.split(">"); // Split {enciphered}>{deciphered} to {enciphered} and {deciphered}
                this.playerGameMapping.put(guessParsed[0], guessParsed[1].charAt(0));
            }
        }

        // Create cryptogram object
        if (game.get(1).equals("LetterCryptogram")) {
            return new LetterCryptogram(game);

        } else if (game.get(1).equals("NumberCryptogram")) {
            return  new NumberCryptogram(game);

        } else {
            return null;
        }
    }


    /* Main game loop. We will keep going until the player wins the game */
    void running() {
        while (playing) {
            System.out.println(cryptogram.displayEncryptedPhrase());
            displayGuesses();
            checkWon();


            if (playing) {
                enterLetter(); // Get a user input
            }
        }
        player.incrementCryptogramsCompleted();
        player.updateAccuracy();
        System.out.println("\nCongrats! You've won\n" + correctGuesses + " Correct guesses\n" + incorrectGuesses + " Incorrect Guesses");
        totalGuesses = correctGuesses + incorrectGuesses;
        guessAccuracy = (correctGuesses/totalGuesses)*100;
        System.out.println("Total Guesses: " + totalGuesses + "\nAccuracy for this cryptogram: " + guessAccuracy + "%");

        System.out.println("\n" + player.getUsername() + ", Here are your stats:" + "\nCryptograms played: "
                + player.getCryptogramsPlayed() + "\nCryptograms completed: "
                + player.getCryptogramsCompleted() + "\nCorrect guesses: " + player.getCorrectGuesses()
        + "\nTotal Guesses: " + player.getTotalGuesses() + "\nAccuracy (collective): " + player.getAccuracy() + "%");

        Players p = new Players();
        p.updatePlayer(player);

        System.exit(0);
    }


    /**
     * Display the current state of the cryptogram
     * If the user has made a guess for a character, display their guess
     * If the user hasn't made a guess for a character, display a placeholder "-"
     * We also check to see if this character could have actually been encrypted, if not, then we will just display its unencrypted value to the user
     * <p>
     * NOTE: displayNumericSpace() is purely here to add padding for a 2-digit enciphered number and serves no logical purpose
     */
    private void displayGuesses() {
        // Display current guesses
        for (String character : cryptogram.getPhrase()) {

            // Is this a character that could have been enciphered? If not, then just display its normal value
            if (!cryptogram.getAlphabet().contains(character)) {
                System.out.print(character);
                displayNumericSpace(); // Display an extra space if playing a numeric cryptogram
                continue;
            }

            // Has the user already made a guess for this character? If so, display their guess
            // Display an extra space if playing a numeric cryptogram
            if (playerGameMapping.containsKey(character)) {
                System.out.print(playerGameMapping.get(character));

            } else { // They've not yet made a guess
                System.out.print("-");
            }

            displayNumericSpace(); // Display an extra space if playing a numeric cryptogram
            displayNumericSpace(); // Display an extra space if playing a numeric cryptogram
        }
    }


    /* Display an extra space if we are playing a numeric cryptogram */
    private void displayNumericSpace() {
        if (cryptogram.getClass() == NumberCryptogram.class) {
            System.out.print(" ");
        }
    }


    /**
     * Check if the user has won the cryptogram
     * Have they provided a guess for each character?
     * Check each guess, if any guess is wrong, the user has not yet won the game
     */
    private void checkWon() {
        System.out.println();

        // Check user has entered all letters
        if (playerGameMapping.size() != cryptogram.getNumberEncipheredChars()) {
            return;
        }

        // Check if the user has won the game
        for (String c : cryptogram.getPhrase()) {
            try {
                if (playerGameMapping.containsKey(c)) {
                    if (playerGameMapping.get(c) != cryptogram.getPlainLetter(c)) {
                        return; // At least one letter not correct
                    }
                }

                // Should never end up here
            } catch (CharacterNotFoundException e) {
                System.out.println("That's odd, you shouldn't have ended up here!");
            }
        }

        // The player has won the game
        playing = false;
    }


    /* Read an input from the user and add it to the list of characters the user has stored */
    private void enterLetter() {
        // @TODO No input validation here as this is purely a proof of concept that the system works. We will of course be making use a GUI in the next stage
        System.out.print("\n");

        Scanner in = new Scanner(System.in);

        // Character the user wants to try and decipher
        System.out.print("Enter a character to decipher: ");
        String input = in.nextLine();

        if (input.equals("save")) {
            this.saveGame();
        }

        if (input.equals("exit")) {
            System.exit(0);
        }

        if (input.equals("undo")) {
            if (charactersPlayed.size() > 0) {
                playerGameMapping.remove(charactersPlayed.get(charactersPlayed.size() - 1));
                charactersPlayed.remove(charactersPlayed.size() - 1);
            } else {
                System.out.println("You must first play a letter before you can undo it!");
            }
            return;
        } else {
            charactersPlayed.removeIf(c -> c.equals(input));
            charactersPlayed.add(input);
        }

        // Check if this is a character exists in our cryptogram
        try {
            cryptogram.getPlainLetter(input);
        } catch (CharacterNotFoundException e) {
            System.out.println("Error, this character does not exist in our cryptogram.\n\n");
            return;
        }

        // Character the user thinks this represents
        System.out.print("Enter the value you think this represents: ");
        Character guess = in.nextLine().toCharArray()[0];

        if (!isUndoLetter(input, guess)) {

            if (hasGuessBeenUsed(guess)) {
                System.out.println("Error, this guess has already been used. Please un-assign this letter or try again.\n\n");
                return;
            }

            // Add this to the user guesses
            playerGameMapping.put(input, guess);
        }

        // Check if this guess was correct
        checkLetter(input, guess);
        System.out.print("\n\n");
    }


    /**
     * Check if the user is trying to undo a letter
     *
     * @param input The character they are currently guessing
     * @param guess The guess made for this character
     * @return If this is an undo move
     */
    boolean isUndoLetter(String input, Character guess) {
        if (playerGameMapping.containsKey(input) && playerGameMapping.get(input) == guess) {
            playerGameMapping.remove(input);
            return true;
        }
        return false;
    }


    /**
     * Check if the user made a correct guess, increment appropriate counter
     *
     * @param input The character for which they are making the guess
     * @param guess Their answer
     */
    private void checkLetter(String input, Character guess) {

        try {
            if (cryptogram.getPlainLetter(input) == guess) {
                player.incrementCorrectGuesses();
                player.incrementTotalGuesses();
                player.updateAccuracy();
                correctGuesses++;

            } else {
                incorrectGuesses++;
                player.incrementTotalGuesses();
                player.updateAccuracy();
            }

            // If the character does not exist, then it was obviously wrong
        } catch (CharacterNotFoundException e) {
            incorrectGuesses++;
            player.incrementTotalGuesses();
            player.updateAccuracy();
        }
    }


    /**
     * Has the user already used this character as a guess?
     *
     * @param guess The character already entered
     * @return if this guess has already been made
     */
    boolean hasGuessBeenUsed(Character guess) {
        return (playerGameMapping.containsValue(guess.toString().charAt(0)));
    }


    // @TODO Future sprints
    String getHint() {return "";}
    public void loadPlayer() {
        ArrayList<String> playerInfo ;
        String filename = "stateful/" + player.getUsername() + ".txt";
        FileService fileService = new FileService(filename);
        playerInfo= fileService.read();

        System.out.println("Name: " + playerInfo.get(0).trim());
        System.out.println("Accuracy: " + playerInfo.get(1).trim());
        System.out.println("Total Guesses: " + playerInfo.get(2).trim());
        System.out.println("Cryptograms Played: " + playerInfo.get(3).trim());
        System.out.println("Cryptograms Completed: " + playerInfo.get(4).trim());

    }
    public void playGame(Game g) {}
    public void viewFrequencies() {}


    public void saveGame() {
        cryptogram.saveCryptogram(this.player, this);
        System.exit(0);
    }


    public Game loadGame() {return null;}
    public void showSolution() {}

    void addPlayerGameMapping(String input, Character guess) {
        playerGameMapping.put(input, guess);
    }

    int getCorrectGuesses() {
        return this.correctGuesses;
    }

    int getIncorrectGuesses() {
        return this.incorrectGuesses;
    }

    HashMap<String, Character> getPlayerGameMapping() {
        return this.playerGameMapping;
    }

    ArrayList<String> getCharactersPlayed() {
        return this.charactersPlayed;
    }
}

