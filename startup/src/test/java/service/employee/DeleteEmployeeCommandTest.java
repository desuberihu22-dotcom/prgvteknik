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

public class DeleteEmployeeCommandTest {

    private EmployeeDao daoMock;
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getEmployeeDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenDaoDeletes_returnsDeletedEmployee() {
        Employee deleted = new Employee(3, "Sofia", "Andersson", 1989);

        when(daoMock.delete(3)).thenReturn(Optional.of(deleted));

        DeleteEmployeeCommand command = new DeleteEmployeeCommand(3);
        command.init(daoFactoryMock);

        Employee result = command.execute();

        assertNotNull(result);
        assertEquals(3, result.getId());

        verify(daoMock, times(1)).delete(3);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenEmployeeDoesNotExist_shouldThrowServiceException() {
        when(daoMock.delete(10)).thenReturn(Optional.empty());

        DeleteEmployeeCommand command = new DeleteEmployeeCommand(10);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).delete(10);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdInvalid_shouldThrowIllegalArgumentException() {
        DeleteEmployeeCommand command = new DeleteEmployeeCommand(0);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);
        verifyNoInteractions(daoMock);
    }
}
