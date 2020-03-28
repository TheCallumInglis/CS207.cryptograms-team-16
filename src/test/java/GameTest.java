import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        Player player = new Player("PLAYER_ID", 0, 0, 0, 0, 0);
        game = new Game(player, "letter", "games/cryptograms-test.txt");
    }

    @Test
    void getHintWin() throws CharacterNotFoundException {
        for(int i = 0;i<7;i++)
        game.getHint();

        assertTrue(game.hasWon());
    }

    @Test
    void getHintWhenWon() throws CharacterNotFoundException {
        for(int i = 0;i<7;i++)
            game.getHint();

        // PLAYER HAS WON AT THIS POINT //

        String shouldBeNull = game.getHint();
        assertEquals(shouldBeNull,null);
    }

    @Test
    void getHintWhenFull() throws CharacterNotFoundException {
        ArrayList<String> encipheredPhrase = game.getEncipheredPhrase();

        int charVal = 65;

        for(String character : encipheredPhrase){
            game.enterLetter(character, (char) 65);
            charVal++;
        }

        // Looks something like
        // ABCCD EDFCG   (filled with wrong answers)
        assertNull(game.getHint());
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