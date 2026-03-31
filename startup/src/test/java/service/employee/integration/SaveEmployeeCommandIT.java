package service.employee.integration;

import domain.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.CommandRunner;
import service.employee.SaveEmployeeCommand;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Desbele Berihu
 */

class SaveEmployeeCommandIT {

    private CommandRunner runner;

    @BeforeEach
    void setUp() {
        runner = new CommandRunner();
    }

    @Test
    void shouldSaveEmployeeInDatabase() {

        Random random = new Random();

        int cardId = random.nextInt(90000) + 10000;

        Employee employee = new Employee("IT", "Employee", 1995, cardId);

        Employee saved = runner.execute(new SaveEmployeeCommand(employee));

        assertNotNull(saved);
        assertTrue(saved.getId() > 0);
        assertEquals(cardId, saved.getCardId());
    }
}
