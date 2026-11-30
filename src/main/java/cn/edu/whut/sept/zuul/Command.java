package cn.edu.whut.sept.zuul;

/**
 * 命令抽象基类，封装一条游戏命令的公共数据与行为.
 *
 * <p>命令模式（Command Pattern）中的"命令"角色：每一个具体的命令
 * （如 go、help、quit）都是 {@code Command} 的子类，通过重写
 * {@link #execute(Game)} 实现各自的业务逻辑。命令的执行由
 * {@link Game#processCommand(Command)} 统一触发，实现了命令的
 * 创建、执行与游戏主控逻辑的解耦.</p>
 *
 * @author Michael Kölling and David J. Barnes（原著设计）
 * @author jummy12138（重构与标注）
 * @version 2.0
 */
public abstract class Command {
    /** 命令参数（用户输入的第二个词），仅对需要参数的命令（如 go）有意义. */
    private String secondWord;

    /**
     * 构造一条命令.
     *
     * @param secondWord 命令参数，可为 null
     */
    public Command(final String secondWord) {
        this.secondWord = secondWord;
    }

    /**
     * 获取该命令的命令参数.
     *
     * @return 命令参数；用户未输入第二个词时为 null
     */
    public String getSecondWord() {
        return secondWord;
    }

    /**
     * 判断该命令是否携带命令参数.
     *
     * @return 存在命令参数时返回 true，否则返回 false
     */
    public boolean hasSecondWord() {
        return (secondWord != null);
    }

    /**
     * 执行该命令.
     *
     * @param game 当前游戏实例，命令通过调用游戏对象的方法完成业务逻辑
     * @return 若该命令导致游戏结束则返回 true，否则返回 false
     */
    public abstract boolean execute(Game game);
}
