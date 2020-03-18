public class Player {

    private String username;
    private int accuracy;
    private int totalGuesses;
    private int cryptogramsPlayed;
    private int cryptogramsCompleted;

    public Player(){

    }

    // Set initial values for player instance

    Player(String username, int accuracy, int totalGuesses, int cryptogramsPlayed, int cryptogramsCompleted) {
        this.username = username;
        this.accuracy = accuracy;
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

    private int getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }

    private int getTotalGuesses() {
        return totalGuesses;
    }

    public void setTotalGuesses(int totalGuesses) {
        this.totalGuesses = totalGuesses;
    }

    private int getCryptogramsPlayed() {
        return cryptogramsPlayed;
    }

    public void setCryptogramsPlayed(int cryptogramsPlayed) {
        this.cryptogramsPlayed = cryptogramsPlayed;
    }

    private int getCryptogramsCompleted() {
        return cryptogramsCompleted;
    }

    public void setCryptogramsCompleted(int cryptogramsCompleted) {
        this.cryptogramsCompleted = cryptogramsCompleted;
    }

    // Update accuracy.
    public void updateAccuracy(int cryptogramsPlayed, int cryptogramsCompleted){
        accuracy = cryptogramsCompleted * 100/ cryptogramsPlayed;
    }
    // Increment cryptograms completed by 1.
    public void incrementCryptogramsCompleted(int cryptogramsCompleted){
        cryptogramsCompleted = cryptogramsCompleted + 1;
    }

    public void incrementCryptogramsPlayed(int cryptogramsPlayed){
        cryptogramsPlayed = cryptogramsPlayed + 1;
    }

    public void incrementTotalGuesses(int totalGuesses) { totalGuesses = totalGuesses + 1; }

    @Override
    public String toString() {
        return  username + Game.DELIMITER +
                accuracy + Game.DELIMITER +
                totalGuesses + Game.DELIMITER +
                cryptogramsPlayed + Game.DELIMITER +
                cryptogramsCompleted;
    }

}
