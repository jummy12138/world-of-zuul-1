package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link CommandWords} 命令词表的单元测试.
 *
 * <p>覆盖合法命令词的校验、枚举映射与展示逻辑.</p>
 *
 * @author jummy12138
 */
class CommandWordsTest {

    @Test
    void testIsCommandRecognisesValidWords() {
        CommandWords words = new CommandWords();
        assertTrue(words.isCommand("go"));
        assertTrue(words.isCommand("help"));
        assertTrue(words.isCommand("look"));
        assertTrue(words.isCommand("quit"));
    }

    @Test
    void testIsCommandRejectsInvalidWords() {
        CommandWords words = new CommandWords();
        assertFalse(words.isCommand("xyz"));
        assertFalse(words.isCommand(""));
        assertFalse(words.isCommand(null));
    }

    @Test
    void testGetCommandWordMapsToEnum() {
        CommandWords words = new CommandWords();
        assertEquals(CommandWord.GO, words.getCommandWord("go"));
        assertEquals(CommandWord.LOOK, words.getCommandWord("look"));
    }

    @Test
    void testGetCommandWordReturnsUnknownForInvalidWord() {
        CommandWords words = new CommandWords();
        assertEquals(CommandWord.UNKNOWN, words.getCommandWord("xyz"));
        assertEquals(CommandWord.UNKNOWN, words.getCommandWord(null));
    }

    @Test
    void testShowAllListsAllValidCommands() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(buffer));
            new CommandWords().showAll();
        } finally {
            System.setOut(originalOut);
        }

        String output = buffer.toString();
        assertTrue(output.contains("go"));
        assertTrue(output.contains("help"));
        assertTrue(output.contains("look"));
        assertTrue(output.contains("quit"));
    }
}
