package cn.edu.whut.sept.zuul;

/**
 * look 命令：查看当前房间的信息.
 *
 * <p>执行时打印玩家当前所在房间的完整描述（位置信息与所有出口），
 * 方便玩家在移动前确认周围环境。该命令不使用命令参数.</p>
 *
 * @author jummy12138
 * @version 2.0
 */
public class LookCommand extends Command {
    /**
     * 构造 look 命令.
     *
     * @param secondWord 命令参数（该命令不使用参数）
     */
    public LookCommand(final String secondWord) {
        super(secondWord);
    }

    /**
     * 执行 look 命令：调用游戏对象打印当前房间信息.
     *
     * @param game 当前游戏实例
     * @return 始终返回 false（look 命令不会结束游戏）
     */
    @Override
    public boolean execute(final Game game) {
        game.look();
        return false;
    }
}
