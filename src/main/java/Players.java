import java.io.*;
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

    public void addPlayer(Player p) {
        allPlayers.add(p);
    }

    public void savePlayers(ArrayList<Player> allPlayers) throws IOException {
        File fout = new File("../resources/players.txt");
        FileOutputStream fos = new FileOutputStream(fout);

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(fos));

        for (Player p : allPlayers) {
            bw.write(p.getUsername()+","+ p.getAccuracy()+","+p.getCryptogramsCompleted()+","+p.getCryptogramsPlayed()+","+p.getTotalGuesses());
            bw.newLine();
        }

        bw.close();
    }

    public boolean findPlayer(Player p) {

        return ( allPlayers.contains(p) );
    }
}