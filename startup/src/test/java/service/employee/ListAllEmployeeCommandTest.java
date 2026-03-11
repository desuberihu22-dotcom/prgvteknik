package service.employee;

import domain.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.DaoFactory;
import repository.EmployeeDao;
import service.ServiceException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class ListAllEmployeeCommandTest {

    private EmployeeDao daoMock;
    private DaoFactory daoFactoryMock;
    private ListAllEmployeeCommand service;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getEmployeeDao()).thenReturn(daoMock);

        service = new ListAllEmployeeCommand();
        service.init(daoFactoryMock);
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

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsRuntimeException_shouldThrowServiceException() {
        when(daoMock.findAll()).thenThrow(new RuntimeException("DB-fel"));

        ServiceException ex = assertThrows(ServiceException.class, () -> service.execute());
        assertTrue(ex.getMessage().contains("DB-fel"));

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }
}
