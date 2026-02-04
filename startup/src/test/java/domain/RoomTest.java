/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Desbele Berihu
 */

class RoomTest {

    @Test
    @DisplayName("Skapa rum med giltiga värden ska fungera")
    void createRoomWithValidDataShouldSucceed() {
        Room room = new Room(1, "Konferensrum A", 25, 10);

        assertEquals(1, room.getId());
        assertEquals("Konferensrum A", room.getRoomName());
        assertEquals(25, room.getArea());
        assertEquals(10, room.getEmployeeId());
    }

    @Test
    @DisplayName("Negativt id ska inte vara tillåtet för rum")
    void negativeIdShouldBeRejectedInRoom() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(-1, "Konferensrum A", 25, 10));
    }

    @Test
    @DisplayName("Rumsnamn får inte vara null")
    void nullRoomNameShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, null, 25, 10));
    }

    @Test
    @DisplayName("Rumsnamn får inte vara tomt eller bara blanksteg")
    void blankRoomNameShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "   ", 25, 10));
    }

    @Test
    @DisplayName("Rumsnamn får inte vara för långt")
    void tooLongRoomNameShouldBeRejected() {
        String longName = "R".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, longName, 25, 10));
    }

    @Test
    @DisplayName("Rumsnamn med mellanslag runt ska trimmas")
    void roomNameWithSpacesShouldBeTrimmed() {
        Room room = new Room(1, "  Konferensrum A  ", 25, 10);

        assertEquals("Konferensrum A", room.getRoomName());
    }

    @Test
    @DisplayName("Yta får inte vara noll")
    void areaZeroShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", 0, 10));
    }

    @Test
    @DisplayName("Yta får inte vara negativ")
    void negativeAreaShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", -5, 10));
    }

    @Test
    @DisplayName("EmployeeId får inte vara noll")
    void employeeIdZeroShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", 25, 0));
    }

    @Test
    @DisplayName("EmployeeId får inte vara negativ")
    void negativeEmployeeIdShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", 25, -3));
    }
}
