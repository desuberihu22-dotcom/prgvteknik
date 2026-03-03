package service.cleaning;

import domain.Cleaning;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.CleaningDao;
import service.ServiceException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllCleaningCommandTest {

    private CleaningDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(CleaningDao.class);
    }

    @Test
    void execute_whenDaoReturnsList_shouldReturnSameList() {
        Cleaning c1 = mock(Cleaning.class);
        Cleaning c2 = mock(Cleaning.class);
        List<Cleaning> expected = List.of(c1, c2);

        when(daoMock.findAll()).thenReturn(expected);

        ListAllCleaningCommand command = new ListAllCleaningCommand(daoMock);

        List<Cleaning> result = command.execute();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertSame(expected, result);

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsRuntimeException_shouldWrapInServiceException() {
        when(daoMock.findAll()).thenThrow(new RuntimeException("DB-fel"));

        ListAllCleaningCommand command = new ListAllCleaningCommand(daoMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }
}
