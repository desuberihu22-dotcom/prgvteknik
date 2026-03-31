package service.employee;

import domain.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.DaoException;
import repository.DaoFactory;
import repository.EmployeeDao;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SaveEmployeeCommandTest {

    private EmployeeDao daoMock;
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(EmployeeDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getEmployeeDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenDaoSavesEmployee_shouldReturnSavedEmployee() {
        Employee input = new Employee(0, "Kalle", "Karlsson", 2001);
        Employee saved = new Employee(100, "Kalle", "Karlsson", 2001);

        when(daoMock.save(input)).thenReturn(saved);

        SaveEmployeeCommand command = new SaveEmployeeCommand(input);
        command.init(daoFactoryMock);

        Employee result = command.execute();

        assertNotNull(result);
        assertEquals(100, result.getId());

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsDaoException_shouldThrowServiceException() {
        Employee input = new Employee(0, "Fel", "User", 1990);
        when(daoMock.save(input)).thenThrow(new DaoException("DB-fel"));

        SaveEmployeeCommand command = new SaveEmployeeCommand(input);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }
}
