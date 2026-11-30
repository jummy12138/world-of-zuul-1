package cn.edu.whut.sept.zuul;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link Room} 房间类的单元测试.
 *
 * <p>覆盖房间描述与出口设置的逻辑.</p>
 *
 * @author jummy12138
 */
class RoomTest {

    @Test
    void testGetShortDescriptionReturnsDescription() {
        Room room = new Room("in a computing lab");
        assertEquals("in a computing lab", room.getShortDescription());
    }

    @Test
    void testSetExitAndGetExit() {
        Room room = new Room("test room");
        Room neighbor = new Room("neighbor room");

        room.setExit("north", neighbor);

        assertSame(neighbor, room.getExit("north"));
        assertNull(room.getExit("east"));
    }

    @Test
    void testSetExitOverwritesExistingDirection() {
        Room room = new Room("test room");
        Room first = new Room("first neighbor");
        Room second = new Room("second neighbor");

        room.setExit("east", first);
        room.setExit("east", second);

        assertSame(second, room.getExit("east"));
    }

    @Test
    void testGetLongDescriptionContainsPositionAndExits() {
        Room room = new Room("test room");
        room.setExit("north", new Room("north room"));
        room.setExit("east", new Room("east room"));

        String description = room.getLongDescription();

        assertTrue(description.contains("You are test room."));
        assertTrue(description.contains("Exits:"));
        assertTrue(description.contains("north"));
        assertTrue(description.contains("east"));
    }

    @Test
    void testGetLongDescriptionWithoutExits() {
        Room room = new Room("isolated room");

        String description = room.getLongDescription();

        assertTrue(description.contains("You are isolated room."));
        assertEquals("Exits:", description.split("\n")[1]);
    }
}
