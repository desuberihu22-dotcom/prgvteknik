package service.room.integration;

import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.CommandRunner;
import service.room.SaveRoomCommand;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Desbele Berihu
 */
class SaveRoomCommandIT {

    private CommandRunner runner;

    @BeforeEach
    void setUp() {
        runner = new CommandRunner();
    }

    @Test
    void shouldSaveRoomInDatabase() {

        Random random = new Random();

        int readerId = random.nextInt(90000) + 10000;

        Room room = new Room("IT-Rum", 18, 21.5, readerId);

        Room saved = runner.execute(new SaveRoomCommand(room));

        assertNotNull(saved);
        assertTrue(saved.getId() > 0);
        assertEquals(readerId, saved.getReaderId());
    }
}
