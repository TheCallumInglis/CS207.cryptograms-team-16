import java.io.FileNotFoundException;
import java.util.Scanner;

public class driver {

    public static void main(String[] args){

        // @TODO We should let the user select an account or create a new account

        // Get user inputs
        Scanner in = new Scanner(System.in);
        Players players = new Players();

        System.out.print("Please enter a username: ");
        String username = in.nextLine();

        // Check if this player exists - If player does not exist then we create a new player
        Player player = players.isPlayer(username);
        
//        if(!isExistingPlayer){
//            try {
//                File myObj = new File("src/main/resources/stateful/" + username + ".txt");
//                if (myObj.createNewFile()) {
//                    System.out.println("File created: " + myObj.getName());
//                } else {
//                    System.out.println("File already exists.");
//                }
//            } catch (IOException e) {
//                System.out.println("An error occurred.");
//                e.printStackTrace();
//            }
//        }
//
//
//        Player player = new Player(username, 0, 0, 0, 0);

        System.out.println("\nYou are playing as: " + player.getUsername());

        System.out.println("\n------------------------------");
        System.out.println("SCOREBOARD");
       // System.out.println("__________");

        System.out.println("\n" + player.getUsername() + ", Here are your stats:" + "\nCryptograms played: "
                + player.getCryptogramsPlayed() + "\nCryptograms completed: "
                + player.getCryptogramsCompleted() + "\nCorrect guesses: " + player.getCorrectGuesses()
                + "\nTotal Guesses: " + player.getTotalGuesses() + "\nAccuracy (collective): " + player.getAccuracy());
        System.out.println("------------------------------" + "\n");
        // Startup info
        System.out.print("To guess a letter/number, you should first enter the letter/number for which you are guessing, then enter the guess you are making.\n" +
                "To undo a guess, you can either enter the letter/number you guessed for, and the guess you made again; or type \"undo\" when asked for a character to decipher.\n" +
                "You can save the game at any point by typing \"save\" when asked for a character to decipher\n\n");

        Game game = null;

        // Resume game?
        System.out.print("Would you like to resume [1] a previous game or create a new [2] game? ");

        boolean resume;
        if (resume = in.nextLine().toCharArray()[0] == '1') { // Attempt to resume the game
            try {
                game = new Game(player);
                System.out.println("Game successfully loaded from file!");

            } catch (FileNotFoundException e) {
                System.out.println("Error: Could not resume a game; We will now create a new game: " + e.getMessage() + "\n");
                resume = false;
            }
        }

        if (!resume) { // Create a new game
            System.out.print("Would you like to play with the test [1] or demo [2] dataset? ");
            char dataSet = in.nextLine().toCharArray()[0];
            String filepath = "games/cryptograms.txt";

            if (dataSet == '1') { filepath = "games/test.txt"; }

            System.out.print("Would you like to play a letter [1] or number [2] cryptogram? ");
            char cryptogramType = in.nextLine().toCharArray()[0];

            while (cryptogramType != '1' && cryptogramType != '2') {
                System.out.println("Please choose either a letter [1] or number [2] cryptogram: ");
                cryptogramType = in.nextLine().toCharArray()[0];
            }

            if (cryptogramType == '1') {
                game = new Game(player, "letter", filepath);

            } else {
                game = new Game(player, "number", filepath);
            }

        }

        System.out.println("\n");

        game.running();
    }

    public void createNewFile(String username){



    }


}
