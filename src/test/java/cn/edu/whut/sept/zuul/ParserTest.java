package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * {@link Parser} 解析器类的单元测试.
 *
 * <p>通过注入 {@link ByteArrayInputStream} 模拟用户输入，
 * 覆盖各种输入形式的命令解析逻辑.</p>
 *
 * @author jummy12138
 */
class ParserTest {

    /**
     * 构造一个以指定文本为输入源的解析器.
     *
     * @param input 模拟的用户输入文本
     * @return 使用模拟输入构造的解析器
     */
    private Parser parserFor(final String input) {
        return new Parser(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    void testParseGoCommandWithDirection() {
        Command command = parserFor("go north\n").getCommand();

        assertInstanceOf(GoCommand.class, command);
        assertEquals("north", command.getSecondWord());
    }

    @Test
    void testParseGoCommandWithoutDirection() {
        Command command = parserFor("go\n").getCommand();

        assertInstanceOf(GoCommand.class, command);
        assertNull(command.getSecondWord());
    }

    @Test
    void testParseHelpCommand() {
        assertInstanceOf(HelpCommand.class, parserFor("help\n").getCommand());
    }

    @Test
    void testParseLookCommand() {
        assertInstanceOf(LookCommand.class, parserFor("look\n").getCommand());
    }

    @Test
    void testParseQuitCommand() {
        assertInstanceOf(QuitCommand.class, parserFor("quit\n").getCommand());
    }

    @Test
    void testParseUnknownCommand() {
        assertInstanceOf(UnknownCommand.class, parserFor("xyz\n").getCommand());
    }

    @Test
    void testParseEmptyLineAsUnknownCommand() {
        assertInstanceOf(UnknownCommand.class, parserFor("\n").getCommand());
    }

    @Test
    void testParseIgnoresExtraWords() {
        Command command = parserFor("go east and further\n").getCommand();

        assertInstanceOf(GoCommand.class, command);
        assertEquals("east", command.getSecondWord());
    }

    @Test
    void testParseMultipleLinesSequentially() {
        Parser parser = parserFor("go east\nquit now\n");

        assertInstanceOf(GoCommand.class, parser.getCommand());
        Command quit = parser.getCommand();
        assertInstanceOf(QuitCommand.class, quit);
        assertEquals("now", quit.getSecondWord());
    }
}
