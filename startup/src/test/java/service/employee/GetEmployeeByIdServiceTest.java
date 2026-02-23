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
public class GetEmployeeByIdServiceTest {

    private EmployeeDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
    }

    @Test
    void execute_whenDaoReturnsEmployee_returnsEmployee() {

        Employee expected = new Employee(7, "Ada", "Lovelace", 1972);
        when(daoMock.getById(7)).thenReturn(expected);

        GetEmployeeByIdService service = new GetEmployeeByIdService(daoMock, 7);

        Employee result = service.execute();

        assertNotNull(result);
        assertEquals(7, result.getId());
        assertEquals("Ada", result.getFirstName());
    }

    @Test
    void execute_shouldCallGetByIdOnceWithSameId() {

        when(daoMock.getById(5)).thenReturn(null);

        GetEmployeeByIdService service = new GetEmployeeByIdService(daoMock, 5);

        service.execute();

        verify(daoMock, times(1)).getById(5);
        verifyNoMoreInteractions(daoMock);
    }
}
