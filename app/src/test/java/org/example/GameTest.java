package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class GameTest {
    @Test
    public void testGameStartsWithPlayerX() {
        Game game = new Game();


        assertEquals("X", game.getCurrentPlayerSymbol());
    }


    @Test
    public void testSwitchPlayerChangesToO() {
        Game game = new Game();


        game.switchPlayer();


        assertEquals("O", game.getCurrentPlayerSymbol());
    }


    @Test
    public void testSwitchPlayerChangesBackToX() {
        Game game = new Game();


        game.switchPlayer();
        game.switchPlayer();


        assertEquals("X", game.getCurrentPlayerSymbol());
    }
}
