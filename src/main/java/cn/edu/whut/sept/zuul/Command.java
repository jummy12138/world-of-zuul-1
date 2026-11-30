package cn.edu.whut.sept.zuul;

/**
 * 命令类，封装用户输入的一条游戏命令.
 *
 * <p>一条命令由至多两个词构成：第一个词为命令词（如 "go"、"quit"），
 * 第二个词为命令参数（如方向 "north"），用于 {@code go} 等需要附加
 * 信息的命令。当用户输入了无法识别的命令词时，命令词为 null，
 * 此时该命令被标记为"未知命令".</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 1.0
 */
public class Command {
    /** 命令词：用户输入的第一个词，如 "go"；未知命令时为 null. */
    private String commandWord;
    /** 第二个词：命令参数，仅对需要参数的命令（如 go）有意义. */
    private String secondWord;

    /**
     * 构造一条命令.
     *
     * @param firstWord 用户输入的第一个词，即命令词，未知命令时为 null
     * @param secondWord 用户输入的第二个词，即命令参数，可为 null
     */
    public Command(final String firstWord, final String secondWord) {
        commandWord = firstWord;
        this.secondWord = secondWord;
    }

    /**
     * 获取该命令的命令词.
     *
     * @return 命令词；未知命令时为 null
     */
    public String getCommandWord() {
        return commandWord;
    }

    /**
     * 获取该命令的第二个词（命令参数）.
     *
     * @return 命令参数；用户未输入第二个词时为 null
     */
    public String getSecondWord() {
        return secondWord;
    }

    /**
     * 判断该命令是否为未知命令.
     *
     * @return 命令词为 null（无法识别）时返回 true，否则返回 false
     */
    public boolean isUnknown() {
        return (commandWord == null);
    }

    /**
     * 判断该命令是否携带第二个词（命令参数）.
     *
     * @return 存在命令参数时返回 true，否则返回 false
     */
    public boolean hasSecondWord() {
        return (secondWord != null);
    }
}
