package cn.edu.whut.sept.zuul;

import java.io.InputStream;
import java.util.Scanner;

/**
 * 解析器类，负责读取用户在终端输入的文本，并将其解析为游戏命令.
 *
 * <p>解析器每次调用 {@link #getCommand()} 都会从输入源读取一行文本，
 * 从中提取至多两个词（第一个为命令词，第二个为命令参数），然后通过
 * {@link CommandWords} 查询对应的 {@link CommandWord} 枚举常量，
 * 并调用 {@link CommandWord#createCommand(String)} 创建对应的
 * {@link Command} 对象。无法识别的命令词会生成 {@link UnknownCommand}.</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 2.0
 */
public class Parser {
    /** 合法命令词表，用于校验用户输入的命令词. */
    private CommandWords commands;
    /** 命令输入源，默认从标准输入（键盘终端）读取. */
    private Scanner reader;

    /**
     * 构造解析器，命令从标准输入流（System.in）读取.
     */
    public Parser() {
        commands = new CommandWords();
        reader = new Scanner(System.in);
    }

    /**
     * 构造解析器，命令从指定的输入流读取.
     * 该构造方法用于单元测试时注入自定义输入，也支持重定向输入源.
     *
     * @param source 命令输入源
     */
    public Parser(final InputStream source) {
        commands = new CommandWords();
        reader = new Scanner(source);
    }

    /**
     * 从输入源读取一行文本，解析并返回下一条游戏命令.
     *
     * @return 解析得到的命令对象；输入无法识别的命令词时返回未知命令
     */
    public Command getCommand() {
        String inputLine;   // 保存用户输入的整行文本
        String word1 = null;
        String word2 = null;

        System.out.print("> ");     // 打印命令提示符

        inputLine = reader.nextLine();

        // 从输入行中提取至多两个词，多余内容忽略
        Scanner tokenizer = new Scanner(inputLine);
        if (tokenizer.hasNext()) {
            word1 = tokenizer.next();      // 第一个词：命令词
            if (tokenizer.hasNext()) {
                word2 = tokenizer.next();      // 第二个词：命令参数
            }
        }

        // 查询命令词对应的枚举常量，并创建对应的命令对象
        CommandWord commandWord = commands.getCommandWord(word1);
        return commandWord.createCommand(word2);
    }

    /**
     * 打印所有合法命令词（供 help 命令使用）.
     */
    public void showCommands() {
        commands.showAll();
    }
}
