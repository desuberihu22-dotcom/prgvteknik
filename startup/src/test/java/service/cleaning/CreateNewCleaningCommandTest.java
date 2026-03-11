package service.cleaning;

import domain.Cleaning;
import domain.Employee;
import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.CleaningDao;
import repository.DaoFactory;
import repository.EmployeeDao;
import repository.RoomDao;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */
public class CreateNewCleaningCommandTest {

    private CleaningDao cleaningDaoMock;
    private EmployeeDao employeeDaoMock;
    private RoomDao roomDaoMock;
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        cleaningDaoMock = mock(CleaningDao.class);
        employeeDaoMock = mock(EmployeeDao.class);
        roomDaoMock = mock(RoomDao.class);
        daoFactoryMock = mock(DaoFactory.class);

        when(daoFactoryMock.getCleaningDao()).thenReturn(cleaningDaoMock);
        when(daoFactoryMock.getEmployeeDao()).thenReturn(employeeDaoMock);
        when(daoFactoryMock.getRoomDao()).thenReturn(roomDaoMock);
    }

    @Test
    void execute_withValidCardAndReader_shouldCreateAndSaveCleaning() {
        int cardId = 123;
        int readerId = 456;

        Employee employee = new Employee(1, "Anna", "Andersson", 1990, cardId);
        Room room = new Room(2, "Rum 101", 20, 21.5, readerId);
        Cleaning savedCleaning = mock(Cleaning.class);

        when(employeeDaoMock.getByCardId(cardId)).thenReturn(employee);
        when(roomDaoMock.getByReaderId(readerId)).thenReturn(room);
        when(cleaningDaoMock.save(any(Cleaning.class))).thenReturn(savedCleaning);

        CreateNewCleaningCommand command = new CreateNewCleaningCommand(cardId, readerId);
        command.init(daoFactoryMock);

        Cleaning result = command.execute();

        assertNotNull(result);
        assertSame(savedCleaning, result);

        verify(employeeDaoMock, times(1)).getByCardId(cardId);
        verify(roomDaoMock, times(1)).getByReaderId(readerId);
        verify(cleaningDaoMock, times(1)).save(any(Cleaning.class));
        verifyNoMoreInteractions(employeeDaoMock, roomDaoMock, cleaningDaoMock);
    }

    @Test
    void execute_whenCardIdIsInvalid_shouldThrowIllegalArgumentException() {
        CreateNewCleaningCommand command = new CreateNewCleaningCommand(0, 10);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);

        verifyNoInteractions(employeeDaoMock, roomDaoMock, cleaningDaoMock);
    }

    @Test
    void execute_whenReaderIdIsInvalid_shouldThrowIllegalArgumentException() {
        CreateNewCleaningCommand command = new CreateNewCleaningCommand(10, 0);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);

        verifyNoInteractions(employeeDaoMock, roomDaoMock, cleaningDaoMock);
    }

    @Test
    void execute_whenEmployeeNotFound_shouldThrowServiceException() {
        int cardId = 123;
        int readerId = 456;

        when(employeeDaoMock.getByCardId(cardId)).thenReturn(null);

        CreateNewCleaningCommand command = new CreateNewCleaningCommand(cardId, readerId);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(employeeDaoMock, times(1)).getByCardId(cardId);
        verifyNoMoreInteractions(employeeDaoMock);
        verifyNoInteractions(roomDaoMock, cleaningDaoMock);
    }

    @Test
    void execute_whenRoomNotFound_shouldThrowServiceException() {
        int cardId = 123;
        int readerId = 456;

        Employee employee = new Employee(1, "Anna", "Andersson", 1990, cardId);

        when(employeeDaoMock.getByCardId(cardId)).thenReturn(employee);
        when(roomDaoMock.getByReaderId(readerId)).thenReturn(null);

        CreateNewCleaningCommand command = new CreateNewCleaningCommand(cardId, readerId);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(employeeDaoMock, times(1)).getByCardId(cardId);
        verify(roomDaoMock, times(1)).getByReaderId(readerId);
        verifyNoMoreInteractions(employeeDaoMock, roomDaoMock);
        verifyNoInteractions(cleaningDaoMock);
    }
}
