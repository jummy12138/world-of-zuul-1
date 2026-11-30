package cn.edu.whut.sept.zuul;

/**
 * help 命令：打印游戏帮助信息和所有可用命令词.
 *
 * <p>该命令不使用命令参数.</p>
 *
 * @author jummy12138
 * @version 2.0
 */
public class HelpCommand extends Command {
    /**
     * 构造 help 命令.
     *
     * @param secondWord 命令参数（该命令不使用参数）
     */
    public HelpCommand(final String secondWord) {
        super(secondWord);
    }

    /**
     * 执行 help 命令：调用游戏对象打印帮助信息.
     *
     * @param game 当前游戏实例
     * @return 始终返回 false（help 命令不会结束游戏）
     */
    @Override
    public boolean execute(final Game game) {
        game.printHelp();
        return false;
    }
}
