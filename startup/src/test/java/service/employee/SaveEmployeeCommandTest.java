package service.employee;

import domain.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.EmployeeDao;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */
public class SaveEmployeeCommandTest {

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

        SaveEmployeeCommand service = new SaveEmployeeCommand(daoMock, input);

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

        SaveEmployeeCommand service = new SaveEmployeeCommand(daoMock, input);

        service.execute();

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsRuntimeException_shouldThrowServiceException() {

        Employee input = new Employee(0, "Fel", "User", 1990);
        when(daoMock.save(input)).thenThrow(new RuntimeException("DB-fel vid save"));

        SaveEmployeeCommand service = new SaveEmployeeCommand(daoMock, input);

        ServiceException ex = assertThrows(ServiceException.class, service::execute);
        assertTrue(ex.getMessage().contains("DB-fel"));

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }
}
