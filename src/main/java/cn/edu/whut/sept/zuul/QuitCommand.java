package cn.edu.whut.sept.zuul;

/**
 * quit 命令：结束游戏.
 *
 * <p>若用户输入 quit 时还携带了命令参数，则由
 * {@link Game#quit(Command)} 进一步询问用户是否真的退出.</p>
 *
 * @author jummy12138
 * @version 2.0
 */
public class QuitCommand extends Command {
    /**
     * 构造 quit 命令.
     *
     * @param secondWord 命令参数（正常情况下为 null）
     */
    public QuitCommand(final String secondWord) {
        super(secondWord);
    }

    /**
     * 执行 quit 命令：调用游戏对象的退出处理方法.
     *
     * @param game 当前游戏实例
     * @return 确认退出游戏时返回 true，否则返回 false
     */
    @Override
    public boolean execute(final Game game) {
        return game.quit(this);
    }
}
