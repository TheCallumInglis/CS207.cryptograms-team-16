import java.util.ArrayList;
import java.util.Collections;

public class Players {

    private ArrayList<Player> allPlayers;
    private ArrayList<Integer> allPlayersAccuracy;
    private ArrayList<Integer> allPlayersCryptogramsPlayed;
    private ArrayList<Integer> allPlayersCryptogramsCompleted;

    /**
     * Load all players from file
     */
    Players(){
        loadPlayers();
    }

    public Players(ArrayList<Player> allPlayers, ArrayList<Integer> allPlayersAccuracy, ArrayList<Integer> allPlayersCryptogramsPlayed, ArrayList<Integer> allPlayersCryptogramsCompleted) {
        this.allPlayers = allPlayers;
        this.allPlayersAccuracy = allPlayersAccuracy;
        this.allPlayersCryptogramsPlayed = allPlayersCryptogramsPlayed;
        this.allPlayersCryptogramsCompleted = allPlayersCryptogramsCompleted;
    }

    ArrayList<Player> getAllPlayers() {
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

    void addPlayer(Player p) {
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


    /**
     * Provided a username, return the player that matches that username. If player does not exist, create a new player
     * @param username Username to search
     * @return Player object
     */
    Player isPlayer(String username) {

        FileService fileService = new FileService("stateful/players.txt");
        for (Player player : allPlayers) {
            if (player.getUsername().equals(username)) {
                return player;
            }
        }

        // Player doesn't exist
        Player newPlayer = new Player(username, 0, 0 ,0,0, 0);
        allPlayers.add(newPlayer);
        fileService.savePlayers(allPlayers);
        return newPlayer;
    }

    private void loadPlayers() {
            FileService fileService = new FileService("stateful/players.txt");
            ArrayList<String> players = fileService.read();
            allPlayers = new ArrayList<>();

            for (String playerString : players) {
                String[] tokens = playerString.split(Game.ESCAPE_DELIMITER);

                if (tokens.length != 6) {
                    System.out.println("Failed to load: " + playerString + "\n" +
                            "As it could not be correctly parsed. Please Check the players file for errors\n" +
                            "Expected 6 attributes, but found " + tokens.length + "\n");

                    continue;
                }

                this.allPlayers.add(
                        new Player(
                                tokens[0], // Username
                                Integer.parseInt(tokens[1]),
                                Integer.parseInt(tokens[2]),
                                Integer.parseInt(tokens[3]),
                                Integer.parseInt(tokens[4]),
                                Integer.parseInt(tokens[5])
                        )
                );
            }

            Collections.sort(allPlayers);

            fileService.savePlayers(allPlayers);
        }

        void updatePlayer(Player p){
            for(Player player : allPlayers){
                if(p.getUsername().equals(player.getUsername())){
                    allPlayers.remove(player);
                    allPlayers.add(p);
                    break;
                }
            }

            FileService fileService = new FileService("stateful/players.txt");
            fileService.savePlayers(allPlayers);
        }

    String[] getAllUsernames() {
        ArrayList<String> usernames = new ArrayList<>();

        for (Player player:allPlayers) {
            usernames.add(player.getUsername());
        }

        return usernames.toArray(new String[0]);
    }

    ArrayList<Player> top10Scores(){
         ArrayList<Player> top10 = new ArrayList<>();
        ArrayList<Player> highestScoringPlayers = new ArrayList<>();
        int maxScore = 0;
        for (Player player : allPlayers) {
            if (player.getCryptogramsCompleted() >= maxScore) {
                if (player.getCryptogramsCompleted() > maxScore) {
                    maxScore = player.getCryptogramsCompleted();
                    highestScoringPlayers.clear();
                }
                highestScoringPlayers.add(player);
            }
        }
        int topNum=0;
        if(allPlayers.size()>=10){
            topNum=10;
        }
        else{
            topNum= allPlayers.size();
        }
        for(int i=0; i<topNum; i++){
            top10.add(allPlayers.get(i));
        }
        return top10;
    }
}