public class driver {
    // @TODO Testing only
    public static void main(String[] args) {

        System.out.println("\n==============================\nLETTERS\n==============================");
        Cryptogram letterCryptogram = new LetterCryptogram();

        display(letterCryptogram);

        System.out.println("\n\n==============================\nNUMBERS\n==============================");
        Cryptogram numberCryptogram = new NumberCryptogram();

        display(numberCryptogram);
    }

    private static void display(Cryptogram cryptogram) {

        System.out.print("Enciphered Puzzle: ");

        for (Object c : cryptogram.getPhrase()) {
            System.out.print(c);
            if (cryptogram.getClass() == NumberCryptogram.class) {
                System.out.print(",");
            }
        }

        System.out.print("\nFrequencies      : ");

        for (Object c : cryptogram.getPhrase()) {
            System.out.print(c + "=" + cryptogram.getFrequencies().get(c) + ", ");
        }

        System.out.print("\nMAPPINGS         : ");

        for (Object c : cryptogram.getPhrase()) {
            try {
                System.out.print(cryptogram.getPlainLetter(c));

            } catch (CharacterNotFoundException e) {
                System.out.print("*");
            }
        }
    }
}
