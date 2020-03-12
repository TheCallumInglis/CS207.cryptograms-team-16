import java.util.Scanner;

public class driver {

    public static void main(String[] args){
        System.out.print("To guess a letter/number, you should first enter the letter/number for which you are guessing, then enter the guess you are making.\n" +
                "To undo a guess, you can either enter the letter/number you guessed for, and the guess you made again; or type \"undo\" when asked for a character to decipher.\n\n");

        Scanner in = new Scanner(System.in);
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

        Game game;
        if (cryptogramType == '1') {
            game = new Game("letter", filepath);

        } else {
            game =new Game("number", filepath);
        }

        game.running();
    }

}
