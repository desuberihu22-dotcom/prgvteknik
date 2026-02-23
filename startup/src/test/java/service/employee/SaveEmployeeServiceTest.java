package service.employee;

import domain.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.EmployeeDao;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class SaveEmployeeServiceTest {

    private EmployeeDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
    }

    @Test
    void execute_whenDaoSavesEmployee_shouldReturnSavedEmployeeWithId() {

        Employee input = new Employee(0, "Kalle", "Karlsson", 2001);
        Employee saved = new Employee(100, "Kalle", "Karlsson", 2001);

        when(daoMock.save(input)).thenReturn(saved);

        SaveEmployeeService service = new SaveEmployeeService(daoMock, input);

        Employee result = service.execute();

        assertNotNull(result);
        assertEquals(100, result.getId());
        assertEquals("Kalle", result.getFirstName());
        assertEquals("Karlsson", result.getLastName());
    }

    @Test
    void execute_whenCalled_shouldCallSaveExactlyOnceWithSameEmployee() {

        Employee input = new Employee(0, "Test", "User", 1990);
        when(daoMock.save(input)).thenReturn(input);

        SaveEmployeeService service = new SaveEmployeeService(daoMock, input);

        service.execute();

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }
}
