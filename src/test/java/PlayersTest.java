import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;

public class PlayersTest {

    private Players players;
    private Player player;
    private ArrayList<Player> allPlayers ;


    @BeforeEach
    void setUp() {
         players = new Players();
         allPlayers = new ArrayList<>();
    }


}