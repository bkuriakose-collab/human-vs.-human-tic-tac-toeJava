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

    @Test
    public void testHumanVsHumanMode() {
        Game game = new Game();

        game.setGameMode(1);

        assertFalse(game.isCurrentPlayerComputer());

        game.switchPlayer();

        assertFalse(game.isCurrentPlayerComputer());
    }

    @Test
    public void testHumanVsComputerMode() {
        Game game = new Game();

        game.setGameMode(2);

        assertFalse(game.isCurrentPlayerComputer());

        game.switchPlayer();

        assertTrue(game.isCurrentPlayerComputer());
    }

    @Test
    public void testComputerVsHumanMode() {
        Game game = new Game();

        game.setGameMode(3);

        assertTrue(game.isCurrentPlayerComputer());

        game.switchPlayer();

        assertFalse(game.isCurrentPlayerComputer());
    }

    @Test
    public void testHumanVsAdjacentComputerMode() {
        Game game = new Game();

        game.setGameMode(4);

        assertFalse(game.isCurrentPlayerComputer());

        game.switchPlayer();

        assertTrue(game.isCurrentPlayerComputer());
        assertTrue(game.isCurrentPlayerAdjacentComputer());
    }

    @Test
    public void testAdjacentComputerVsHumanMode() {
        Game game = new Game();

        game.setGameMode(5);

        assertTrue(game.isCurrentPlayerComputer());
        assertTrue(game.isCurrentPlayerAdjacentComputer());

        game.switchPlayer();

        assertFalse(game.isCurrentPlayerComputer());
    }

    @Test
    public void testOpportunisticComputerIsNotAdjacentComputer() {
        Game game = new Game();

        game.setGameMode(2);
        game.switchPlayer();

        assertTrue(game.isCurrentPlayerComputer());
        assertFalse(game.isCurrentPlayerAdjacentComputer());
    }

}
