public class driver {
    public static void main(String[] args) {
        Cryptogram cryptogram = new LetterCryptogram();

        System.out.print("Enciphered Puzzle: ");

        for (Character c:cryptogram.getPhrase()) {
            System.out.print(c);
        }

        System.out.print("\nFrequencies      : ");

        for (Character c:cryptogram.getPhrase()) {
            System.out.print(cryptogram.getFrequencies().get(c) + ",");
        }

        System.out.print("\nMAPPINGS         : ");

        for (Character c:cryptogram.getPhrase()) {
            try {
                System.out.print(cryptogram.getPlainLetter(c));

            } catch (CharacterNotFoundException e) {
                System.out.print("*");
            }
        }
    }
}
