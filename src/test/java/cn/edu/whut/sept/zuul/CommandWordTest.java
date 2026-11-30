package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

/**
 * {@link CommandWord} 枚举的单元测试.
 *
 * <p>覆盖命令词字符串映射与命令工厂创建逻辑.</p>
 *
 * @author jummy12138
 */
class CommandWordTest {

    @Test
    void testToStringReturnsCommandString() {
        assertEquals("go", CommandWord.GO.toString());
        assertEquals("help", CommandWord.HELP.toString());
        assertEquals("look", CommandWord.LOOK.toString());
        assertEquals("quit", CommandWord.QUIT.toString());
    }

    @Test
    void testCreateCommandReturnsConcreteCommandType() {
        assertInstanceOf(GoCommand.class, CommandWord.GO.createCommand("north"));
        assertInstanceOf(HelpCommand.class, CommandWord.HELP.createCommand(null));
        assertInstanceOf(LookCommand.class, CommandWord.LOOK.createCommand(null));
        assertInstanceOf(QuitCommand.class, CommandWord.QUIT.createCommand(null));
        assertInstanceOf(UnknownCommand.class, CommandWord.UNKNOWN.createCommand(null));
    }

    @Test
    void testCreateCommandPassesSecondWord() {
        Command command = CommandWord.GO.createCommand("south");
        assertEquals("south", command.getSecondWord());
    }
}
