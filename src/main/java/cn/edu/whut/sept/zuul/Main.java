package cn.edu.whut.sept.zuul;

/**
 * 程序入口类，负责创建游戏实例并启动游戏.
 *
 * <p>程序运行时，先创建 {@link Game} 对象完成游戏世界初始化，
 * 再调用 {@link Game#play()} 进入游戏主循环.</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 1.0
 */
public class Main {
    /**
     * 程序主入口：创建游戏实例并启动游戏.
     *
     * @param args 命令行参数（本游戏未使用）
     */
    public static void main(final String[] args) {
        Game game = new Game();
        game.play();
    }
}
