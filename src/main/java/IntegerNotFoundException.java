public class IntegerNotFoundException extends Exception {

    int c;

    public IntegerNotFoundException(int c) {
        this.c = c;
    }

    public String toString() {
        return "Integer " + c + " does not exist in this cryptogram";
    }
}
