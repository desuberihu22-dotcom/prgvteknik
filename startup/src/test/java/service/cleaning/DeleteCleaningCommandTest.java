package service.cleaning;

import domain.Cleaning;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.CleaningDao;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteCleaningCommandTest {

    private CleaningDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(CleaningDao.class);
    }

    @Test
    void execute_whenDaoDeletes_shouldReturnDeletedCleaning() {
        int id = 3;

        Cleaning deleted = mock(Cleaning.class);
        when(daoMock.delete(id)).thenReturn(deleted);

        DeleteCleaningCommand command = new DeleteCleaningCommand(daoMock, id);

        Cleaning result = command.execute();

        assertNotNull(result);
        assertSame(deleted, result);

        verify(daoMock, times(1)).delete(id);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdIsInvalid_shouldThrowIllegalArgumentException() {
        DeleteCleaningCommand command = new DeleteCleaningCommand(daoMock, 0);

        assertThrows(IllegalArgumentException.class, command::execute);

        verifyNoInteractions(daoMock);
    }

    @Test
    void execute_whenDaoReturnsNull_shouldThrowServiceException() {
        int id = 10;

        when(daoMock.delete(id)).thenReturn(null);

        DeleteCleaningCommand command = new DeleteCleaningCommand(daoMock, id);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).delete(id);
        verifyNoMoreInteractions(daoMock);
    }
}
