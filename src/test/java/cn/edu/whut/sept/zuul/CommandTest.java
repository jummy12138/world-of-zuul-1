package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link Command} 命令抽象基类及其子类的单元测试.
 *
 * <p>覆盖命令参数存取与命令执行逻辑.</p>
 *
 * @author jummy12138
 */
class CommandTest {

    @Test
    void testGetSecondWordAndHasSecondWord() {
        Command command = new GoCommand("north");
        assertEquals("north", command.getSecondWord());
        assertTrue(command.hasSecondWord());
    }

    @Test
    void testHasSecondWordReturnsFalseWithoutArgument() {
        Command command = new QuitCommand(null);
        assertNull(command.getSecondWord());
        assertFalse(command.hasSecondWord());
    }

    @Test
    void testUnknownCommandExecuteReturnsFalse() {
        Game game = new Game();
        assertFalse(new UnknownCommand(null).execute(game));
    }

    @Test
    void testHelpCommandExecuteReturnsFalse() {
        Game game = new Game();
        assertFalse(new HelpCommand(null).execute(game));
    }

    @Test
    void testQuitCommandExecuteReturnsTrue() {
        Game game = new Game();
        assertTrue(new QuitCommand(null).execute(game));
    }
}
