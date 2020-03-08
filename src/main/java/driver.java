import java.util.Scanner;

public class driver {

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Would you like to play with the test [1] or demo [2] dataset? ");
        char dataSet = in.nextLine().toCharArray()[0];
        String filepath = "cryptograms.txt";

        if (dataSet == '1') { filepath = "test.txt"; }

        System.out.print("Would you like to play a letter [1] or number [2] cryptogram? ");
        char cryptogramType = in.nextLine().toCharArray()[0];

        while (cryptogramType != '1' && cryptogramType != '2') {
            System.out.println("Please choose either a letter [1] or number [2] cryptogram: ");
            cryptogramType = in.nextLine().toCharArray()[0];
        }

        if (cryptogramType == '1') {
            new Game("letter", filepath);

        } else {
            new Game("number", filepath);
        }
    }

}
