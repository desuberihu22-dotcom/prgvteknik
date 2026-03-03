package domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 *
 * @author Desbele Berihu
 */
class CleaningTest {

    @Test
    @DisplayName("Skapa Cleaning med giltiga värden ska fungera")
    void createCleaningWithValidDataShouldSucceed() {
        LocalDateTime now = LocalDateTime.now();
        Cleaning c = new Cleaning(1, 10, 20, now);

        assertEquals(1, c.getId());
        assertEquals(10, c.getEmployeeId());
        assertEquals(20, c.getRoomId());
        assertEquals(now, c.getCleaningTime());
    }

    @Test
    @DisplayName("Negativt id ska inte vara tillåtet")
    void negativeIdShouldBeRejected() {
        LocalDateTime now = LocalDateTime.now();
        assertThrows(IllegalArgumentException.class,
                () -> new Cleaning(-1, 10, 20, now));
    }

    @Test
    @DisplayName("employeeId <= 0 ska inte vara tillåtet")
    void nonPositiveEmployeeIdShouldBeRejected() {
        LocalDateTime now = LocalDateTime.now();
        assertThrows(IllegalArgumentException.class,
                () -> new Cleaning(0, 0, 20, now));
    }

    @Test
    @DisplayName("roomId <= 0 ska inte vara tillåtet")
    void nonPositiveRoomIdShouldBeRejected() {
        LocalDateTime now = LocalDateTime.now();
        assertThrows(IllegalArgumentException.class,
                () -> new Cleaning(0, 10, 0, now));
    }

    @Test
    @DisplayName("cleaningTime får inte vara null")
    void nullCleaningTimeShouldBeRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Cleaning(0, 10, 20, null));
    }

    @Test
    @DisplayName("equals och hashCode ska fungera för samma värden")
    void equalsAndHashCodeShouldWork() {
        LocalDateTime time = LocalDateTime.of(2024, 1, 1, 12, 0);

        Cleaning c1 = new Cleaning(1, 10, 20, time);
        Cleaning c2 = new Cleaning(1, 10, 20, time);

        assertEquals(c1, c2);
        assertEquals(c1.hashCode(), c2.hashCode());
    }
}
