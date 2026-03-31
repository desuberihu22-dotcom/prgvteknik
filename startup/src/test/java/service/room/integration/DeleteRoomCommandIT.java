package service.room.integration;

import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.CommandRunner;
import service.ServiceException;
import service.room.DeleteRoomCommand;
import service.room.GetRoomByIdCommand;
import service.room.SaveRoomCommand;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Desbele Berihu
 */

class DeleteRoomCommandIT {

    private CommandRunner runner;

    @BeforeEach
    void setUp() {
        runner = new CommandRunner();
    }

    @Test
    void shouldDeleteRoomSuccessfully() {

        Random random = new Random();

        int uniqueReaderId = random.nextInt(90000) + 10000;

        Room createdRoom = runner.execute(
                new SaveRoomCommand(new Room("DeleteRoom", 4, 19.0, uniqueReaderId))
        );

        Room deletedRoom = runner.execute(
                new DeleteRoomCommand(createdRoom.getId())
        );

        assertNotNull(deletedRoom);
        assertEquals(createdRoom.getId(), deletedRoom.getId());

        assertThrows(ServiceException.class, ()
                -> runner.execute(new GetRoomByIdCommand(createdRoom.getId()))
        );
    }

    @Test
    void shouldThrowWhenDeletingRoomThatDoesNotExist() {

        Random random = new Random();

        int randomId = random.nextInt(1000000) + 1000000;

        assertThrows(ServiceException.class, ()
                -> runner.execute(new DeleteRoomCommand(randomId))
        );
    }
}
