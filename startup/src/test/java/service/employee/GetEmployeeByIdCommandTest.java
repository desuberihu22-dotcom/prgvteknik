package service.employee;

import domain.Employee;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.DaoFactory;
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
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getEmployeeDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenEmployeeExists_shouldReturnEmployee() {
        Employee employee = new Employee(7, "Ada", "Lovelace", 1972);

        when(daoMock.getById(7)).thenReturn(Optional.of(employee));

        GetEmployeeByIdCommand command = new GetEmployeeByIdCommand(7);
        command.init(daoFactoryMock);

        Employee result = command.execute();

        assertNotNull(result);
        assertEquals(7, result.getId());

        verify(daoMock, times(1)).getById(7);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenEmployeeMissing_shouldThrowServiceException() {
        when(daoMock.getById(5)).thenReturn(Optional.empty());

        GetEmployeeByIdCommand command = new GetEmployeeByIdCommand(5);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).getById(5);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdInvalid_shouldThrowIllegalArgumentException() {
        GetEmployeeByIdCommand command = new GetEmployeeByIdCommand(0);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);
        verifyNoInteractions(daoMock);
    }
}
