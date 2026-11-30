package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 解析器类，负责读取用户在终端输入的文本，并将其解析为游戏命令.
 *
 * <p>解析器每次调用 {@link #getCommand()} 都会从输入源读取一行文本，
 * 从中提取至多两个词（第一个为命令词，第二个为命令参数），然后与
 * {@link CommandWords} 中登记的合法命令词比对，生成对应的
 * {@link Command} 对象：合法命令生成携带命令词的命令对象，非法输入
 * 则生成命令词为 null 的"未知命令"对象.</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 1.0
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
     * 从输入源读取一行文本，解析并返回下一条游戏命令.
     *
     * @return 解析得到的命令对象；输入无法识别的命令词时返回"未知命令"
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

        // 校验命令词是否合法：合法则生成命令对象，否则生成未知命令对象
        if (commands.isCommand(word1)) {
            return new Command(word1, word2);
        } else {
            return new Command(null, word2);
        }
    }

    /**
     * 打印所有合法命令词（供 help 命令使用）.
     */
    public void showCommands() {
        commands.showAll();
    }
}
