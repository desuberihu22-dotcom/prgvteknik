package service.cleaning;

import domain.Cleaning;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.CleaningDao;
import repository.DaoFactory;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class DeleteCleaningCommandTest {

    private CleaningDao daoMock;
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(CleaningDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getCleaningDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenDaoDeletes_shouldReturnDeletedCleaning() {
        int id = 3;

        Cleaning deleted = mock(Cleaning.class);
        when(daoMock.delete(id)).thenReturn(Optional.of(deleted));

        DeleteCleaningCommand command = new DeleteCleaningCommand(id);
        command.init(daoFactoryMock);

        Cleaning result = command.execute();

        assertNotNull(result);
        assertSame(deleted, result);

        verify(daoMock, times(1)).delete(id);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdIsInvalid_shouldThrowIllegalArgumentException() {
        DeleteCleaningCommand command = new DeleteCleaningCommand(0);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);

        verifyNoInteractions(daoMock);
    }

    @Test
    void execute_whenCleaningDoesNotExist_shouldThrowServiceException() {
        int id = 10;

        when(daoMock.delete(id)).thenReturn(Optional.empty());

        DeleteCleaningCommand command = new DeleteCleaningCommand(id);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).delete(id);
        verifyNoMoreInteractions(daoMock);
    }
}
