package service.employee;

import domain.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.EmployeeDao;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class ListAllEmployeeServiceTest {

    private EmployeeDao daoMock;
    private ListAllEmployeeService service;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
        service = new ListAllEmployeeService(daoMock);
    }

    @Test
    void execute_whenDaoReturnsTwoEmployees_shouldReturnListWithTwoEmployees() {

        List<Employee> mockedList = List.of(
                new Employee(1, "Kalle", "Karlsson", 2001),
                new Employee(3, "Sofia", "Andersson", 1989)
        );

        when(daoMock.findAll()).thenReturn(mockedList);

        List<Employee> result = service.execute();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Kalle", result.get(0).getFirstName());
        assertEquals("Sofia", result.get(1).getFirstName());
    }

    @Test
    void execute_whenCalled_shouldCallFindAllExactlyOnce() {

        when(daoMock.findAll()).thenReturn(List.of());

        service.execute();

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }
}
