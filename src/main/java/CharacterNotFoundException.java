public class CharacterNotFoundException extends Exception {

    char c;

    public CharacterNotFoundException(Character c) {
        this.c = c;
    }

    public String toString() {
        return "Character " + c + " does not exist in this cryptogram";
    }
}
