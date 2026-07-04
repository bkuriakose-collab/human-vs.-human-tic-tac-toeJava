package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PlayerTest {
    @Test
    public void testPlayerSymbolX() {
        Player player = new Player("X");


        assertEquals("X", player.getSymbol());
    }


    @Test
    public void testPlayerSymbolO() {
        Player player = new Player("O");


        assertEquals("O", player.getSymbol());
    }
}
