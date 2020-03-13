import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Player player;
    private Game game;

    @BeforeEach
    void setUp() {
        player = new Player("PLAYER_ID", 0, 0, 0, 0);
        game = new Game(player, "letter", "games/cryptograms-test.txt");
    }

    @Test
    void getHint() {
        assertEquals("", game.getHint());
    }

    @Test
    void generateCryptogram() throws IllegalAccessException {
        assertEquals(7, game.generateCryptogram("letter").getNumberEncipheredChars());
    }

    @Test
    void isUndoLetter() {
        game.addPlayerGameMapping("i", 'g');
        assertTrue(game.isUndoLetter("i", 'g')); // Remove it

        assertFalse(game.isUndoLetter("i", 'g'));
    }

    @Test
    void hasGuessBeenUsed() {
        game.addPlayerGameMapping("i", 'g');
        assertTrue(game.hasGuessBeenUsed('g'));
    }

}