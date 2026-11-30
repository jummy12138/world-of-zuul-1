package cn.edu.whut.sept.zuul;

import java.util.HashMap;

/**
 * 命令词表类，维护游戏中所有合法的命令词，并提供校验与展示功能.
 *
 * <p>合法命令词由 {@link CommandWord} 枚举统一定义，本类在构造时
 * 自动登记全部合法命令词（{@code UNKNOWN} 除外）。当枚举中新增命令时，
 * 本类无需任何修改即可自动识别，实现命令词配置的单一数据源.</p>
 *
 * @author Michael Kölling and David J. Barnes（原著设计）
 * @author jummy12138（重构与标注）
 * @version 2.0
 */
public class CommandWords {
    /** 合法命令词映射表：键为命令词字符串，值为对应的枚举常量. */
    private HashMap<String, CommandWord> validCommands;

    /**
     * 构造命令词表，自动登记 {@link CommandWord} 中定义的全部合法命令词.
     */
    public CommandWords() {
        validCommands = new HashMap<>();
        for (CommandWord command : CommandWord.values()) {
            if (command != CommandWord.UNKNOWN) {
                validCommands.put(command.toString(), command);
            }
        }
    }

    /**
     * 查询给定词汇对应的命令词枚举.
     *
     * @param word 待查询的词汇
     * @return 对应的命令词枚举常量；无法识别时返回 {@link CommandWord#UNKNOWN}
     */
    public CommandWord getCommandWord(final String word) {
        CommandWord command = validCommands.get(word);
        return (command != null) ? command : CommandWord.UNKNOWN;
    }

    /**
     * 判断给定词汇是否为合法命令词.
     *
     * @param aString 待校验的词汇
     * @return 词汇属于合法命令词时返回 true，否则返回 false
     */
    public boolean isCommand(final String aString) {
        return validCommands.containsKey(aString);
    }

    /**
     * 在标准输出中打印所有合法命令词，按枚举声明顺序输出，
     * 每个命令词之间以空格分隔.
     */
    public void showAll() {
        for (CommandWord command : CommandWord.values()) {
            if (command != CommandWord.UNKNOWN) {
                System.out.print(command + "  ");
            }
        }
        System.out.println();
    }
}
