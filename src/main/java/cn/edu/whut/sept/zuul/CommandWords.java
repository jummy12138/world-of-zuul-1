package cn.edu.whut.sept.zuul;

/**
 * 命令词表类，维护游戏中所有合法的命令词，并提供校验与展示功能.
 *
 * <p>当需要为游戏新增命令时，只需将新的命令词加入
 * {@link #validCommands} 数组，即可被解析器识别.</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 1.0
 */
public class CommandWords {
    /** 所有合法命令词的列表，当前支持 go、quit、help 三个命令. */
    private static final String[] validCommands = {
            "go", "quit", "help"
    };

    /**
     * 构造命令词表.
     * 合法命令词已由 {@link #validCommands} 静态初始化，无需额外处理.
     */
    public CommandWords() {
        // nothing to do at the moment...
    }

    /**
     * 判断给定词汇是否为合法命令词.
     *
     * @param aString 待校验的词汇
     * @return 词汇属于合法命令词时返回 true，否则返回 false
     */
    public boolean isCommand(final String aString) {
        for (int i = 0; i < validCommands.length; i++) {
            if (validCommands[i].equals(aString)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 在标准输出中打印所有合法命令词，每个命令词之间以空格分隔.
     */
    public void showAll() {
        for (String command: validCommands) {
            System.out.print(command + "  ");
        }
        System.out.println();
    }
}
