public class Player {



    private String username;
    private int accuracy;
    private int totalGuesses;
    private int cryptogramsPlayed;
    private int getCryptogramsCompleted;

    public Player(){

    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAccuracy() {
        return accuracy;
    }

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

    public int getGetCryptogramsCompleted() {
        return getCryptogramsCompleted;
    }

    public void setGetCryptogramsCompleted(int getCryptogramsCompleted) {
        this.getCryptogramsCompleted = getCryptogramsCompleted;
    }

    public void updateAccuracy(){

    }

   public void incrementCryptogramsCompleted(){

    }

    public void incrementCryptogramsPlayed(){

    }

}
