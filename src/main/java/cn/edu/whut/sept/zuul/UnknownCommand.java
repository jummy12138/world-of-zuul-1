package cn.edu.whut.sept.zuul;

/**
 * 未知命令：用户输入了无法识别的命令词.
 *
 * <p>执行时向用户输出提示信息，游戏继续运行.</p>
 *
 * @author jummy12138
 * @version 2.0
 */
public class UnknownCommand extends Command {
    /**
     * 构造未知命令.
     *
     * @param secondWord 命令参数（未知命令不解析参数）
     */
    public UnknownCommand(final String secondWord) {
        super(secondWord);
    }

    /**
     * 执行未知命令：打印无法识别的提示信息.
     *
     * @param game 当前游戏实例
     * @return 始终返回 false（未知命令不会结束游戏）
     */
    @Override
    public boolean execute(final Game game) {
        System.out.println("I don't know what you mean...");
        return false;
    }
}
