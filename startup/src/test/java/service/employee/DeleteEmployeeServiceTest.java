package service.employee;

import domain.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.EmployeeDao;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DeleteEmployeeServiceTest {

    private EmployeeDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);  
    }

    @Test
    void execute_whenDaoDeletes_returnsDeletedEmployee() {

        Employee deleted = new Employee(3, "Sofia", "Andersson", 1989);
        when(daoMock.delete(3)).thenReturn(deleted);

        DeleteEmployeeService service = new DeleteEmployeeService(daoMock, 3);

        Employee result = service.execute();

        assertNotNull(result);
        assertEquals(3, result.getId());
    }

    @Test
    void execute_shouldCallDeleteExactlyOnceWithSameId() {

        when(daoMock.delete(10)).thenReturn(null);

        DeleteEmployeeService service = new DeleteEmployeeService(daoMock, 10);

        service.execute();

        verify(daoMock, times(1)).delete(10);
        verifyNoMoreInteractions(daoMock);
    }
}
