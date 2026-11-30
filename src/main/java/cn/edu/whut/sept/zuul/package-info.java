/**
 * World of Zuul 游戏的核心实现包.
 *
 * <p>本包实现了软件工程实践一的样例工程——一款基于文本交互的冒险游戏
 * 《World of Zuul》。玩家通过输入命令（go、help、quit）在由多个房间
 * 组成的大学校园迷宫中移动与探险.</p>
 *
 * <p>包内主要类及其职责分工如下：</p>
 * <ul>
 *     <li>{@link Game}——游戏主控类：创建房间、连接迷宫、驱动命令循环；</li>
 *     <li>{@link Parser}——解析器：读取并解析用户输入，生成 {@link Command} 对象；</li>
 *     <li>{@link Command}——命令对象：封装用户输入的命令词及其参数；</li>
 *     <li>{@link CommandWords}——命令词表：维护并校验合法的命令词；</li>
 *     <li>{@link Room}——房间类：描述房间及房间之间的出口连接；</li>
 *     <li>{@link Main}——程序入口：创建游戏实例并启动游戏.</li>
 * </ul>
 *
 * @author jummy12138（基于 Michael Kölling 与 David J. Barnes 的样例改编）
 * @version 1.0
 * @see Game
 */
package cn.edu.whut.sept.zuul;
