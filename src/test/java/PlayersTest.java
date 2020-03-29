import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;

public class PlayersTest {

    private Players players;
    private Player player;
    private ArrayList<Player> allPlayers ;


    @BeforeEach
    void setUp() {

         allPlayers = new ArrayList<>();
        players = new Players(allPlayers);
    }



    @Test
    public void setAllPlayers() {
        player = new Player("Test Player", 50, 20, 10, 1, 1);
        allPlayers.add(player);
        players.setAllPlayers(allPlayers);
        assertEquals(allPlayers, players.getAllPlayers());
    }


    @Test
    public void isPlayer() {
        player = new Player("Test Player", 50, 20, 10, 1, 1);
        allPlayers.add(player);
        assertEquals(player, players.isPlayer("Test Player"));
    }


    @Test
    public void addPlayer() {
        player = new Player("Test Player", 50, 20, 10, 1, 1);
        players.addPlayer(player);
        assertEquals(player,players.isPlayer("Test Player") );
    }

}