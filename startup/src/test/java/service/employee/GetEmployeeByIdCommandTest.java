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
public class GetEmployeeByIdCommandTest {

    private EmployeeDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
    }

    @Test
    void execute_whenDaoReturnsEmployee_returnsEmployee() {

        Employee expected = new Employee(7, "Ada", "Lovelace", 1972);
        when(daoMock.getById(7)).thenReturn(expected);

        GetEmployeeByIdCommand service = new GetEmployeeByIdCommand(daoMock, 7);

        Employee result = service.execute();

        assertNotNull(result);
        assertEquals(7, result.getId());
        assertEquals("Ada", result.getFirstName());
        assertEquals("Lovelace", result.getLastName());
    }

    @Test
    void execute_whenDaoReturnsNull_shouldThrowServiceException() {

        when(daoMock.getById(5)).thenReturn(null);

        GetEmployeeByIdCommand service = new GetEmployeeByIdCommand(daoMock, 5);

        ServiceException ex = assertThrows(ServiceException.class, service::execute);
        assertTrue(ex.getMessage().contains("5"));

        verify(daoMock, times(1)).getById(5);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdIsZeroOrNegative_shouldThrowIllegalArgumentExceptionWithoutDaoCall() {

        GetEmployeeByIdCommand serviceZero = new GetEmployeeByIdCommand(daoMock, 0);
        assertThrows(IllegalArgumentException.class, serviceZero::execute);

        GetEmployeeByIdCommand serviceNegative = new GetEmployeeByIdCommand(daoMock, -1);
        assertThrows(IllegalArgumentException.class, serviceNegative::execute);

        verifyNoInteractions(daoMock);
    }
}
