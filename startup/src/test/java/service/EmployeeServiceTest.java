package service;

import domain.Employee;
import java.util.List;
import org.junit.jupiter.api.Test;
import repository.EmployeeDao;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class EmployeeServiceTest {

    @Test
    public void testFindAllEmployee() {
        EmployeeDao employeeDaoMock = mock(EmployeeDao.class);

        List<Employee> mockedList = List.of(
                new Employee(1, "Kalle", "Karlsson", 2001),
                new Employee(3, "Sofia", "Andersson", 1989)
        );

        when(employeeDaoMock.findAll()).thenReturn(mockedList);

        EmployeeService instance = new EmployeeService(employeeDaoMock);
        List<Employee> result = instance.findAll();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Kalle", result.get(0).getFirstName());
        assertEquals("Sofia", result.get(1).getFirstName());

        verify(employeeDaoMock, times(1)).findAll();
        verifyNoMoreInteractions(employeeDaoMock);
    }
}
