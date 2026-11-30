/**
 * 游戏主控类，负责整个游戏流程的组织与调度.
 *
 * <p>《World of Zuul》是一款简单的文本冒险游戏，玩家在由若干房间
 * 组成的迷宫中探险。{@code Game} 类的实例在构造时完成游戏世界的初始化：
 * 创建所有房间对象、连接房间出口形成迷宫，并创建命令解析器；
 * 随后由 {@link #play()} 方法驱动"读取命令 → 执行命令"的主循环，
 * 直到玩家输入 quit 命令结束游戏.</p>
 *
 * <p>要启动游戏，创建 {@code Game} 实例并调用 {@link #play()} 方法，
 * 或直接运行 {@link Main} 类.</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 1.0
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
     * 目前采用多重 if-else 分支将命令分发到对应的处理方法.
     *
     * @param command 待处理的游戏命令，由解析器从用户输入生成
     * @return 若执行的是结束游戏的命令则返回 true，否则返回 false
     */
    private boolean processCommand(final Command command) {
        boolean wantToQuit = false;

        // 无法识别的命令：给出提示并继续游戏
        if (command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        String commandWord = command.getCommandWord();
        if (commandWord.equals("help")) {
            printHelp();
        } else if (commandWord.equals("go")) {
            goRoom(command);
        } else if (commandWord.equals("quit")) {
            wantToQuit = quit(command);
        }
        // 其他未处理的命令：忽略
        return wantToQuit;
    }

    // 以下为用户命令的具体实现：

    /**
     * 执行 help 命令，打印游戏帮助信息和所有可用命令词.
     */
    void printHelp() {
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
    void goRoom(final Command command) {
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
     * 执行 quit 命令，结束游戏.
     * 若 quit 后还带有其他参数，则进一步询问用户是否真的退出.
     *
     * @param command 用户输入的命令
     * @return 确认退出游戏时返回 true，否则返回 false
     */
    boolean quit(final Command command) {
        if (command.hasSecondWord()) {
            // quit 不应携带参数
            System.out.println("Quit what?");
            return false;
        } else {
            return true;  // 确认退出游戏
        }
    }
}
