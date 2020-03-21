import java.util.ArrayList;

public class Players {

    private ArrayList<Player> allPlayers;
    private ArrayList<Integer> allPlayersAccuracy;
    private ArrayList<Integer> allPlayersCryptogramsPlayed;
    private ArrayList<Integer> allPlayersCryptogramsCompleted;

    public Players(){

    }

    public Players(ArrayList<Player> allPlayers, ArrayList<Integer> allPlayersAccuracy, ArrayList<Integer> allPlayersCryptogramsPlayed, ArrayList<Integer> allPlayersCryptogramsCompleted) {
        this.allPlayers = allPlayers;
        this.allPlayersAccuracy = allPlayersAccuracy;
        this.allPlayersCryptogramsPlayed = allPlayersCryptogramsPlayed;
        this.allPlayersCryptogramsCompleted = allPlayersCryptogramsCompleted;
    }

    public ArrayList<Player> getAllPlayers() {
        return allPlayers;
    }

    public void setAllPlayers(ArrayList<Player> allPlayers) {
        this.allPlayers = allPlayers;
    }

    public ArrayList<Integer> getAllPlayersAccuracy() {
        return allPlayersAccuracy;
    }

    public void setAllPlayersAccuracy(ArrayList<Integer> allPlayersAccuracy) {
        this.allPlayersAccuracy = allPlayersAccuracy;
    }

    public ArrayList<Integer> getAllPlayersCryptogramsPlayed() {
        return allPlayersCryptogramsPlayed;
    }

    public void setAllPlayersCryptogramsPlayed(ArrayList<Integer> allPlayersCryptogramsPlayed) {
        this.allPlayersCryptogramsPlayed = allPlayersCryptogramsPlayed;
    }

    public ArrayList<Integer> getAllPlayersCryptogramsCompleted() {
        return allPlayersCryptogramsCompleted;
    }

    public void setAllPlayersCryptogramsCompleted(ArrayList<Integer> allPlayersCryptogramsCompleted) {
        this.allPlayersCryptogramsCompleted = allPlayersCryptogramsCompleted;
    }

    public void addPlayer(Player p) {
        allPlayers.add(p);
    }

    public void savePlayers(ArrayList<Player> allPlayers) {
        String filename = "stateful/players.txt";

        // Save object to file
        FileService fileService = new FileService(filename);
        System.out.println("Saving to file: " + fileService.savePlayers(allPlayers));
    }

    public boolean findPlayer(Player p) {
        return allPlayers.contains(p);
    }
    public Player isPlayer(String username) {

        if(allPlayers == null){
            return null;
        } else {
            for (Player p : allPlayers) {
                if (p.getUsername().equals(username)) {
                    return p;
                }
            }
            return null;
        }
    }
}