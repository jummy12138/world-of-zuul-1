package cn.edu.whut.sept.zuul;

/**
 * go 命令：使玩家向指定方向移动.
 *
 * <p>命令参数（第二个词）为移动方向，如 "east"。若未携带方向或该方向
 * 没有出口，则由 {@link Game#goRoom(Command)} 给出相应提示.</p>
 *
 * @author jummy12138
 * @version 2.0
 */
public class GoCommand extends Command {
    /**
     * 构造 go 命令.
     *
     * @param secondWord 移动方向，如 "east"
     */
    public GoCommand(final String secondWord) {
        super(secondWord);
    }

    /**
     * 执行 go 命令：调用游戏对象的移动处理方法.
     *
     * @param game 当前游戏实例
     * @return 始终返回 false（go 命令不会结束游戏）
     */
    @Override
    public boolean execute(final Game game) {
        game.goRoom(this);
        return false;
    }
}
