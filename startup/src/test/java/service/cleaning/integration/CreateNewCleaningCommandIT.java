package service.cleaning.integration;

import domain.Cleaning;
import domain.Employee;
import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.CommandRunner;
import service.cleaning.CreateNewCleaningCommand;
import service.employee.SaveEmployeeCommand;
import service.room.SaveRoomCommand;

import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Desbele Berihu
 */

class CreateNewCleaningCommandIT {

    private CommandRunner runner;

    @BeforeEach
    void setUp() {
        runner = new CommandRunner();
    }

    @Test
    void shouldCreateCleaningFromCardIdAndReaderId() {

        int cardId = ThreadLocalRandom.current().nextInt(10000, 99999);
        int readerId = ThreadLocalRandom.current().nextInt(10000, 99999);

        Employee emp = runner.execute(
                new SaveEmployeeCommand(new Employee("Clean", "Tester", 1992, cardId))
        );

        Room room = runner.execute(
                new SaveRoomCommand(new Room("CleaningRum", 20, 21.0, readerId))
        );

        Cleaning created = runner.execute(
                new CreateNewCleaningCommand(cardId, readerId)
        );

        assertNotNull(created);
        assertTrue(created.getId() > 0);
        assertEquals(emp.getId(), created.getEmployeeId());
        assertEquals(room.getId(), created.getRoomId());
    }
}
