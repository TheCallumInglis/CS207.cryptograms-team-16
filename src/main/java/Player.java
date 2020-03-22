import java.io.File;
import java.text.DecimalFormat;

public class Player {

    private String username;
    private int accuracy;
    private int correctGuesses;
    private int totalGuesses;
    private int cryptogramsPlayed;
    private int cryptogramsCompleted;

    public Player(String username, int accuracy, int totalGuesses, int correctGuesses, int cryptogramsPlayed, int cryptogramsCompleted) {
        this.username = username;
        this.accuracy = accuracy;
        this.correctGuesses = correctGuesses;
        this.totalGuesses = totalGuesses;
        this.cryptogramsPlayed = cryptogramsPlayed;
        this.cryptogramsCompleted = cryptogramsCompleted;
    }

    String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    String getAccuracy() {
        if (totalGuesses == 0) {
            return "0%";
        }

        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        return decimalFormat.format(((double) correctGuesses/ (double) totalGuesses)*100) + "%";
    }

    int getCorrectGuesses() { return correctGuesses;}

    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }

    int getTotalGuesses() {
        return totalGuesses;
    }

    public void setTotalGuesses(int totalGuesses) {
        this.totalGuesses = totalGuesses;
    }

    int getCryptogramsPlayed() {
        return cryptogramsPlayed;
    }

    public void setCryptogramsPlayed(int cryptogramsPlayed) {
        this.cryptogramsPlayed = cryptogramsPlayed;
    }

    int getCryptogramsCompleted() {
        return cryptogramsCompleted;
    }

    public void setCryptogramsCompleted(int cryptogramsCompleted) {
        this.cryptogramsCompleted = cryptogramsCompleted;
    }

    // Update accuracy.
    void updateAccuracy(){
        accuracy = (correctGuesses / totalGuesses)*100;
    }

    // Increment cryptograms completed by 1.
    void incrementCryptogramsCompleted(){
        cryptogramsCompleted = cryptogramsCompleted + 1;
    }

    void incrementCryptogramsPlayed(){
        cryptogramsPlayed = cryptogramsPlayed + 1;
    }

    void incrementCorrectGuesses() { correctGuesses = correctGuesses + 1;}

    void incrementTotalGuesses() { totalGuesses = totalGuesses + 1; }

    boolean hasSavedGame() {
        FileService fileService = new FileService("stateful/" + username + ".txt");
        return fileService.exists();
    }

    void displayStatistics() {
        System.out.println("Cryptograms played: " + this.getCryptogramsPlayed() + "\n" +
                "Cryptograms completed: " + this.getCryptogramsCompleted() + "\n" +
                "Correct guesses: " + this.getCorrectGuesses() + "\n" +
                "Total Guesses: " + this.getTotalGuesses() + "\n" +
                "Accuracy (collective): " + this.getAccuracy() + "\n" +
                "Has Saved Game: " + this.hasSavedGame() + "\n");
    }

    void deleteSavedGame() {
        FileService fileService = new FileService("stateful/" + username + ".txt");
        fileService.deleteFile();
    }

    @Override
    public String toString() {
        return  username + Game.DELIMITER +
                accuracy + Game.DELIMITER +
                totalGuesses + Game.DELIMITER +
                correctGuesses + Game.DELIMITER +
                cryptogramsPlayed + Game.DELIMITER +
                cryptogramsCompleted + Game.DELIMITER ;
    }
}
