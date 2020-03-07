import java.util.Scanner;

public class Driver {

    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Would you like to play a letter [1] or number [2] cryptogram? ");
        char cryptogramType = in.nextLine().toCharArray()[0];

        while (cryptogramType != '1' && cryptogramType != '2') {
            System.out.println("Please choose either a letter [1] or number [2] cryptogram: ");
            cryptogramType = in.nextLine().toCharArray()[0];
        }

        String filepath = "test.txt";

        if (cryptogramType == '1') {
            new Game("letter", filepath);

        } else if (cryptogramType == '2') {
            new Game("number", filepath);
        }
    }

}
