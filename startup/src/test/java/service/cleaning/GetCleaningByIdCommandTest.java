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

public class GetCleaningByIdCommandTest {

    private CleaningDao daoMock;
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(CleaningDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getCleaningDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenCleaningExists_shouldReturnCleaning() {
        int id = 5;

        Cleaning expected = mock(Cleaning.class);
        when(daoMock.getById(id)).thenReturn(Optional.of(expected));

        GetCleaningByIdCommand command = new GetCleaningByIdCommand(id);
        command.init(daoFactoryMock);

        Cleaning result = command.execute();

        assertNotNull(result);
        assertSame(expected, result);

        verify(daoMock, times(1)).getById(id);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdIsInvalid_shouldThrowIllegalArgumentException() {
        GetCleaningByIdCommand command = new GetCleaningByIdCommand(0);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);

        verifyNoInteractions(daoMock);
    }

    @Test
    void execute_whenCleaningNotFound_shouldThrowServiceException() {
        int id = 99;

        when(daoMock.getById(id)).thenReturn(Optional.empty());

        GetCleaningByIdCommand command = new GetCleaningByIdCommand(id);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).getById(id);
        verifyNoMoreInteractions(daoMock);
    }
}
