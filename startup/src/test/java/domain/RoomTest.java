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
        Room room = new Room(1, "Konferensrum A", 25, 20.0, 123);

        assertEquals(1, room.getId());
        assertEquals("Konferensrum A", room.getRoomName());
        assertEquals(25, room.getArea());
        assertEquals(20.0, room.getRoomTemperature(), 0.0001);
        assertEquals(123, room.getReaderId());
    }

    @Test
    @DisplayName("Negativt id ska inte vara tillåtet för rum")
    void negativeIdShouldBeRejectedInRoom() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(-1, "Konferensrum A", 25, 20.0, 100));
    }

    @Test
    @DisplayName("Rumsnamn får inte vara null")
    void nullRoomNameShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, null, 25, 20.0, 100));
    }

    @Test
    @DisplayName("Rumsnamn får inte vara tomt eller bara mellanslag")
    void blankRoomNameShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "   ", 25, 20.0, 100));
    }

    @Test
    @DisplayName("Rumsnamn får inte vara för långt")
    void tooLongRoomNameShouldBeRejected() {
        String longName = "R".repeat(51);
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, longName, 25, 20.0, 100));
    }

    @Test
    @DisplayName("Rumsnamn med mellanslag runt ska trimmas")
    void roomNameWithSpacesShouldBeTrimmed() {
        Room room = new Room(1, "  Konferensrum A  ", 25, 20.0, 100);

        assertEquals("Konferensrum A", room.getRoomName());
    }

    @Test
    @DisplayName("Yta får inte vara noll")
    void areaZeroShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", 0, 20.0, 100));
    }

    @Test
    @DisplayName("Yta får inte vara negativ")
    void negativeAreaShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", -5, 20.0, 100));
    }

    @Test
    @DisplayName("Temperatur under 18 °C ska inte vara tillåten")
    void temperatureBelow18ShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", 25, 17.9, 100));
    }

    @Test
    @DisplayName("Temperatur över 24 °C ska inte vara tillåten")
    void temperatureAbove24ShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", 25, 24.1, 100));
    }

    @Test
    @DisplayName("Temperatur på 18 °C ska vara tillåten")
    void temperatureAtLowerBoundaryShouldBeAccepted() {
        Room room = new Room(1, "Kallt rum", 10, 18.0, 100);

        assertEquals(18.0, room.getRoomTemperature(), 0.0001);
    }

    @Test
    @DisplayName("Temperatur på 24 °C ska vara tillåten")
    void temperatureAtUpperBoundaryShouldBeAccepted() {
        Room room = new Room(1, "Varmt rum", 10, 24.0, 100);

        assertEquals(24.0, room.getRoomTemperature(), 0.0001);
    }

    @Test
    @DisplayName("readerId får inte vara negativt")
    void negativeReaderIdShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Room(1, "Konferensrum A", 25, 20.0, -1));
    }

    @Test
    @DisplayName("readerId 0 ska vara tillåtet")
    void zeroReaderIdShouldBeAccepted() {
        Room room = new Room(1, "Konferensrum A", 25, 20.0, 0);

        assertEquals(0, room.getReaderId());
    }
}
