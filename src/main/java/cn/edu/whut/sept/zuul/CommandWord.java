package cn.edu.whut.sept.zuul;

/**
 * 命令词枚举，定义游戏中所有合法的命令词，并负责创建对应的命令对象.
 *
 * <p>设计说明：本枚举实现了"工厂 + 策略"的职责组合。每个枚举常量
 * 既代表一个合法的命令词（如 "go"），又持有一个 {@link CommandFactory}
 * 工厂引用，可以将用户输入的命令参数（第二个词）封装为对应的
 * {@link Command} 子类实例。</p>
 *
 * <p>当需要为游戏新增命令时，只需两步：</p>
 * <ol>
 *     <li>编写新的 {@link Command} 子类实现命令逻辑；</li>
 *     <li>在本枚举中增加一个常量（命令词 + 工厂方法引用）。</li>
 * </ol>
 * <p>{@link CommandWords} 会自动识别并展示新命令，游戏主控逻辑
 * 无需任何修改.</p>
 *
 * @author jummy12138
 * @version 2.0
 */
public enum CommandWord {
    /** go 命令：向指定方向移动. */
    GO("go", GoCommand::new),
    /** help 命令：打印游戏帮助信息. */
    HELP("help", HelpCommand::new),
    /** look 命令：查看当前房间信息. */
    LOOK("look", LookCommand::new),
    /** quit 命令：结束游戏. */
    QUIT("quit", QuitCommand::new),
    /** 未知命令：用户输入了无法识别的命令词. */
    UNKNOWN("?", UnknownCommand::new);

    /** 该命令词对应的用户输入字符串，如 "go". */
    private final String commandString;
    /** 用于创建对应命令对象的工厂. */
    private final CommandFactory factory;

    /**
     * 构造一个命令词常量.
     *
     * @param commandString 用户输入的命令词字符串
     * @param factory 创建对应命令对象的工厂
     */
    CommandWord(final String commandString, final CommandFactory factory) {
        this.commandString = commandString;
        this.factory = factory;
    }

    /**
     * 获取该命令词的用户输入字符串.
     *
     * @return 该命令词的用户输入形式，如 "go"
     */
    @Override
    public String toString() {
        return commandString;
    }

    /**
     * 根据命令参数创建对应的命令对象.
     *
     * @param secondWord 用户输入的命令参数（第二个词），可为 null
     * @return 该命令词对应的命令对象
     */
    public Command createCommand(final String secondWord) {
        return factory.create(secondWord);
    }

    /**
     * 命令工厂函数式接口：接收命令参数，创建对应的命令对象.
     */
    @FunctionalInterface
    interface CommandFactory {
        /**
         * 创建命令对象.
         *
         * @param secondWord 命令参数，可为 null
         * @return 新建的命令对象
         */
        Command create(String secondWord);
    }
}
