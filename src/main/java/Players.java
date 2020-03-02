import java.io.File;
import java.util.ArrayList;

public class Players {

    private ArrayList<Player> allPlayers;
    private ArrayList<Integer> allPlayersAccuracy;
    private ArrayList<Integer> allPlayersCryptogramsPlayed;
    private ArrayList<Integer> allPlayersCryptogramsCompleted;

    File playersFile;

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

    public void addPlayer(Player p){
        allPlayers.add(p);
    }

    public void savePlayers(ArrayList<Player> allPlayers, File playersFile){

    }

    public void findPlayer(Player p){

        for(Player c : allPlayers){
            if(c.equals(p)){
                System.out.println("Player Found!!");
            }
        }
    }
}
