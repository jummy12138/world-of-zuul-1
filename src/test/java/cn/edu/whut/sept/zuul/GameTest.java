package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link Game} 游戏主控类的单元测试.
 *
 * <p>覆盖房间移动、命令处理与退出逻辑.</p>
 *
 * @author jummy12138
 */
class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game();
    }

    @Test
    void testInitialRoomIsOutside() {
        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void testGoRoomMovesPlayerToNeighbor() {
        game.goRoom(new GoCommand("east"));
        assertEquals("in a lecture theater",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void testGoRoomWithoutDirectionStays() {
        game.goRoom(new GoCommand(null));
        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void testGoRoomInvalidDirectionStays() {
        game.goRoom(new GoCommand("north"));
        assertEquals("outside the main entrance of the university",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void testQuitWithSecondWordReturnsFalse() {
        assertFalse(game.quit(new QuitCommand("now")));
    }

    @Test
    void testQuitWithoutSecondWordReturnsTrue() {
        assertTrue(game.quit(new QuitCommand(null)));
    }

    @Test
    void testProcessCommandQuitEndsGame() {
        assertTrue(game.processCommand(new QuitCommand(null)));
    }

    @Test
    void testProcessCommandGoMovesAndContinuesGame() {
        boolean finished = game.processCommand(new GoCommand("east"));

        assertFalse(finished);
        assertEquals("in a lecture theater",
                game.getCurrentRoom().getShortDescription());
    }

    @Test
    void testProcessCommandUnknownContinuesGame() {
        assertFalse(game.processCommand(new UnknownCommand(null)));
    }

    @Test
    void testLookPrintsCurrentRoomDescription() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(buffer));
            game.look();
        } finally {
            System.setOut(originalOut);
        }

        assertTrue(buffer.toString().contains("outside the main entrance"));
    }
}
