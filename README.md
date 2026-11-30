# World of Zuul — 软件工程实践一

> 基于文本交互的冒险游戏《World of Zuul》，为软件工程实训任务一（代码规范与标注）的样例工程。
> 游戏以命令模式重构设计，包含完整的 Javadoc 代码标注与 JUnit 5 单元测试。

## 项目简介

玩家在由若干房间组成的大学校园迷宫中移动与探险。游戏支持以下命令：

| 命令 | 说明 |
|---|---|
| `go <direction>` | 向指定方向移动（如 `go east`） |
| `help` | 查看帮助信息与可用命令列表 |
| `look` | 查看当前房间信息与所有出口 |
| `quit` | 退出游戏 |

## 环境要求

- JDK 17 及以上
- Maven 3.6 及以上

## 编译与运行

```bash
# 编译
mvn compile

# 运行游戏
mvn exec:java
# 或
java -cp target/classes cn.edu.whut.sept.zuul.Main
```

## 运行测试

```bash
mvn test
```

测试共 37 个用例，覆盖命令解析、命令执行、房间管理、命令词表等核心逻辑。

## 工程结构

```
world-of-zuul
├── pom.xml                        # Maven 构建配置
├── README.md                      # 项目说明
├── REPORT.md                      # 实训报告（代码结构分析、改进说明、测试结论）
└── src
    ├── main/java/cn/edu/whut/sept/zuul
    │   ├── Main.java              # 程序入口
    │   ├── Game.java              # 游戏主控类
    │   ├── Parser.java            # 命令解析器
    │   ├── Command.java           # 命令抽象基类（命令模式）
    │   ├── CommandWord.java       # 命令词枚举（兼作命令工厂）
    │   ├── CommandWords.java      # 命令词表
    │   ├── GoCommand.java         # go 命令
    │   ├── HelpCommand.java       # help 命令
    │   ├── LookCommand.java       # look 命令
    │   ├── QuitCommand.java       # quit 命令
    │   ├── UnknownCommand.java    # 未知命令
    │   ├── Room.java              # 房间类
    │   └── package-info.java      # 包级文档
    └── test/java/cn/edu/whut/sept/zuul
        ├── CommandTest.java       # 命令基类与子类测试
        ├── CommandWordTest.java   # 命令词枚举测试
        ├── CommandWordsTest.java  # 命令词表测试
        ├── GameTest.java          # 游戏主控测试
        ├── ParserTest.java        # 解析器测试
        └── RoomTest.java          # 房间测试
```

## 设计说明

游戏主控逻辑采用**命令模式（Command Pattern）**设计：

- 用户输入由 `Parser` 解析，经 `CommandWord` 枚举工厂创建为具体的 `Command` 子类对象；
- `Game.processCommand()` 通过多态调用 `command.execute(game)` 完成命令分派，不再包含 if-else 分支；
- 新增命令只需编写新的 `Command` 子类并在 `CommandWord` 枚举中注册，主控逻辑零修改。

详细的代码结构分析、设计缺陷分析与改进说明见 [REPORT.md](REPORT.md)。

## 任务完成情况

- [x] 阅读、运行并分析样例工程代码结构（UML 类图见 REPORT.md）
- [x] 基于 Javadoc 规范标注全部源代码（包/类/方法/参数/语句层次）
- [x] 分析并修正设计缺陷：以命令模式重构 `processCommand()` 多重 if-else 分派
- [x] 功能扩充：新增 `look` 命令验证扩展性
- [x] 编写 JUnit 5 单元测试（37 个用例全部通过）
- [x] 基于 Maven 的工程化管理与 git 版本过程管理（小步提交、及时同步远程仓库）
- [x] 编写实训报告 REPORT.md（含 UML 类图、改进说明、测试结论）
