public class Player {

    private String username;
    private int accuracy;
    private int correctGuesses;
    private int totalGuesses;
    private int cryptogramsPlayed;
    private int cryptogramsCompleted;

    public Player(){

    }

    // Set initial values for player instance

    public Player(String username, int accuracy, int totalGuesses, int correctGuesses, int cryptogramsPlayed, int cryptogramsCompleted) {
        this.username = username;
        this.accuracy = accuracy;
        this.correctGuesses = correctGuesses;
        this.totalGuesses = totalGuesses;
        this.cryptogramsPlayed = cryptogramsPlayed;
        this.cryptogramsCompleted = cryptogramsCompleted;
    }

    // Getters & setters for player class

    String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public int getCorrectGuesses() { return correctGuesses;}

    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }

    public int getTotalGuesses() {
        return totalGuesses;
    }

    public void setTotalGuesses(int totalGuesses) {
        this.totalGuesses = totalGuesses;
    }

    public int getCryptogramsPlayed() {
        return cryptogramsPlayed;
    }

    public void setCryptogramsPlayed(int cryptogramsPlayed) {
        this.cryptogramsPlayed = cryptogramsPlayed;
    }

    public int getCryptogramsCompleted() {
        return cryptogramsCompleted;
    }

    public void setCryptogramsCompleted(int cryptogramsCompleted) {
        this.cryptogramsCompleted = cryptogramsCompleted;
    }

    // Update accuracy.
    public void updateAccuracy(){
        accuracy = (correctGuesses / totalGuesses)*100;
    }
    // Increment cryptograms completed by 1.
    public void incrementCryptogramsCompleted(){
        cryptogramsCompleted = cryptogramsCompleted + 1;
    }

    public void incrementCryptogramsPlayed(){
        cryptogramsPlayed = cryptogramsPlayed + 1;
    }

    public void incrementCorrectGuesses() { correctGuesses = correctGuesses + 1;}

    public void incrementTotalGuesses() { totalGuesses = totalGuesses + 1; }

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
