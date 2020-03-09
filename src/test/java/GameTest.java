import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    Game game;

    @BeforeEach
    void setUp() {
        game = new Game("letter", "cryptograms-test.txt");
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