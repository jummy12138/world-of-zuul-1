package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

/**
 * 房间类，表示游戏世界中的一个地点（房间）.
 *
 * <p>每一个 {@code Room} 对象保存该房间的文本描述，并通过
 * "方向 → 相邻房间"的映射关系记录该房间的出口。多个房间对象
 * 相互连接即可构成游戏的可探索迷宫地图.</p>
 *
 * @author Michael Kölling and David J. Barnes
 * @author jummy12138（代码标注与维护）
 * @version 1.0
 */
public class Room {
    /** 该房间的文本描述，例如 "in a computing lab". */
    private String description;
    /** 出口映射表：键为方向（如 "east"），值为该方向通向的相邻房间. */
    private HashMap<String, Room> exits;

    /**
     * 构造一个房间对象并初始化其文本描述.
     * 新创建的房间初始没有任何出口.
     *
     * @param description 该房间的文本描述
     */
    public Room(final String description) {
        this.description = description;
        exits = new HashMap<>();
    }

    /**
     * 设置该房间在指定方向上的出口.
     * 若该方向已有出口，则被新的邻居房间覆盖.
     *
     * @param direction 方向字符串，如 "east"、"south"
     * @param neighbor 该方向通往的相邻房间，为 null 表示没有出口
     */
    public void setExit(final String direction, final Room neighbor) {
        exits.put(direction, neighbor);
    }

    /**
     * 获取该房间的简短描述（不包含出口信息）.
     *
     * @return 该房间的文本描述
     */
    public String getShortDescription() {
        return description;
    }

    /**
     * 获取该房间的完整描述，包含当前位置信息和所有可用出口.
     *
     * @return 形如 "You are xxx.\nExits: north east" 的完整描述字符串
     */
    public String getLongDescription() {
        return "You are " + description + ".\n" + getExitString();
    }

    /**
     * 拼接该房间所有出口方向，生成出口信息字符串.
     *
     * @return 形如 "Exits: north east" 的出口信息字符串
     */
    private String getExitString() {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for (String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 查询指定方向上是否存在出口.
     *
     * @param direction 待查询的方向字符串
     * @return 该方向通往的房间；若该方向没有出口则返回 null
     */
    public Room getExit(final String direction) {
        return exits.get(direction);
    }
}
