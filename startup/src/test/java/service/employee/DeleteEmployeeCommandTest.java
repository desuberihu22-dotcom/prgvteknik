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
public class DeleteEmployeeCommandTest {

    private EmployeeDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
    }

    @Test
    void execute_whenDaoDeletes_returnsDeletedEmployee() {

        Employee deleted = new Employee(3, "Sofia", "Andersson", 1989);
        when(daoMock.delete(3)).thenReturn(deleted);

        DeleteEmployeeCommand service = new DeleteEmployeeCommand(daoMock, 3);

        Employee result = service.execute();

        assertNotNull(result);
        assertEquals(3, result.getId());
        assertEquals("Sofia", result.getFirstName());
    }

    @Test
    void execute_whenDaoReturnsNull_shouldThrowServiceExceptionAndCallDeleteOnce() {

        when(daoMock.delete(10)).thenReturn(null);

        DeleteEmployeeCommand service = new DeleteEmployeeCommand(daoMock, 10);

        ServiceException ex = assertThrows(ServiceException.class, service::execute);

        assertTrue(ex.getMessage().contains("id 10"));

        verify(daoMock, times(1)).delete(10);
        verifyNoMoreInteractions(daoMock);
    }
}
