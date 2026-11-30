/**
 * 游戏主控类，负责整个游戏流程的组织与调度.
 *
 * <p>《World of Zuul》是一款简单的文本冒险游戏，玩家在由若干房间
 * 组成的迷宫中探险。{@code Game} 类的实例在构造时完成游戏世界的初始化：
 * 创建所有房间对象、连接房间出口形成迷宫，并创建命令解析器；
 * 随后由 {@link #play()} 方法驱动"读取命令 → 执行命令"的主循环，
 * 直到玩家输入 quit 命令结束游戏.</p>
 *
 * <p>游戏主控逻辑采用命令模式（Command Pattern）：用户输入经
 * {@link Parser} 解析为 {@link Command} 子类对象后，由
 * {@link #processCommand(Command)} 统一调用命令的
 * {@link Command#execute(Game)} 方法完成分发。各命令的具体实现
 * 位于 {@code GoCommand}、{@code HelpCommand}、{@code QuitCommand}
 * 与 {@code UnknownCommand} 中，新增命令无需修改本类.</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 2.0
 */
package cn.edu.whut.sept.zuul;

public class Game {
    /** 命令解析器，负责读取并解析用户输入的命令. */
    private Parser parser;
    /** 玩家当前所在的房间，游戏从校园大门外开始. */
    private Room currentRoom;

    /**
     * 构造游戏实例：初始化迷宫地图和命令解析器.
     */
    public Game() {
        createRooms();
        parser = new Parser();
    }

    /**
     * 创建所有房间对象，并通过 {@link Room#setExit(String, Room)}
     * 连接各房间出口，构建游戏迷宫地图.
     * 房间出口均采用"方向"作为键，各房间相互连通以保证玩家可以来回移动.
     */
    private void createRooms() {
        Room outside;
        Room theater;
        Room pub;
        Room lab;
        Room office;

        // 创建游戏中的五个房间
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");

        // 初始化各房间的出口，将房间连接成迷宫
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        currentRoom = outside;  // 游戏从 outside 房间开始
    }

    /**
     * 游戏主控循环：打印欢迎信息后反复读取并执行用户命令，
     * 直到玩家输入退出命令结束游戏.
     */
    public void play() {
        printWelcome();

        // 主命令循环：读取命令、执行命令，直到游戏结束
        boolean finished = false;
        while (!finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 打印游戏欢迎信息以及玩家初始位置描述.
     */
    private void printWelcome() {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a incredibly adventure game");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(currentRoom.getLongDescription());
    }

    /**
     * 执行一条用户输入的游戏命令.
     * 采用命令模式：将命令分派给命令对象自身的 {@link Command#execute(Game)}
     * 方法完成业务逻辑，主控逻辑不再包含命令的分支判断.
     *
     * @param command 待处理的游戏命令，由解析器从用户输入生成
     * @return 若执行的是结束游戏的命令则返回 true，否则返回 false
     */
    public boolean processCommand(final Command command) {
        return command.execute(this);
    }

    // 以下为用户命令的具体实现（由对应的命令对象调用）：

    /**
     * 执行 help 命令，打印游戏帮助信息和所有可用命令词.
     */
    public void printHelp() {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        parser.showCommands();
    }

    /**
     * 执行 go 命令，尝试向指定方向移动.
     * 若当前房间在该方向存在出口则进入相邻房间，否则给出提示.
     *
     * @param command 用户输入的命令，其第二个词为移动方向
     */
    public void goRoom(final Command command) {
        // 未指定方向时给出提示
        if (!command.hasSecondWord()) {
            System.out.println("Go where?");
            return;
        }

        String direction = command.getSecondWord();

        // 查询当前房间在指定方向的出口
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null) {
            // 该方向没有出口
            System.out.println("There is no door!");
        } else {
            // 移动到相邻房间并打印新位置的描述
            currentRoom = nextRoom;
            System.out.println(currentRoom.getLongDescription());
        }
    }

    /**
     * 执行 look 命令，打印玩家当前所在房间的完整描述.
     */
    public void look() {
        System.out.println(currentRoom.getLongDescription());
    }

    /**
     * 获取玩家当前所在的房间.
     *
     * @return 当前房间对象
     */
    public Room getCurrentRoom() {
        return currentRoom;
    }

    /**
     * 执行 quit 命令，结束游戏.
     * 若 quit 后还带有其他参数，则进一步询问用户是否真的退出.
     *
     * @param command 用户输入的命令
     * @return 确认退出游戏时返回 true，否则返回 false
     */
    public boolean quit(final Command command) {
        if (command.hasSecondWord()) {
            // quit 不应携带参数
            System.out.println("Quit what?");
            return false;
        } else {
            return true;  // 确认退出游戏
        }
    }
}
