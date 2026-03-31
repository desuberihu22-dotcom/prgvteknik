package service.cleaning.integration;

import domain.Cleaning;
import domain.Employee;
import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.CommandRunner;
import service.cleaning.CreateNewCleaningCommand;
import service.cleaning.DeleteCleaningCommand;
import service.employee.SaveEmployeeCommand;
import service.room.SaveRoomCommand;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Desbele Berihu
 */

class DeleteCleaningCommandIT {

    private CommandRunner runner;

    @BeforeEach
    void setUp() {
        runner = new CommandRunner();
    }

    @Test
    void shouldDeleteCleaning() {

        Random random = new Random();

        int cardId = random.nextInt(90000) + 10000;
        int readerId = random.nextInt(90000) + 10000;

        runner.execute(new SaveEmployeeCommand(
                new Employee("Delete", "Cleaning", 1991, cardId)));

        runner.execute(new SaveRoomCommand(
                new Room("DeleteRoom", 16, 20.0, readerId)));

        Cleaning cleaning = runner.execute(
                new CreateNewCleaningCommand(cardId, readerId)
        );

        Cleaning deleted = runner.execute(
                new DeleteCleaningCommand(cleaning.getId())
        );

        assertNotNull(deleted);
        assertEquals(cleaning.getId(), deleted.getId());
    }
}
