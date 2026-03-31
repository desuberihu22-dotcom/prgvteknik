package service.cleaning;

import domain.Cleaning;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.CleaningDao;
import repository.DaoException;
import repository.DaoFactory;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllCleaningCommandTest {

    private CleaningDao daoMock;
    private DaoFactory daoFactoryMock;
    private ListAllCleaningCommand command;

    @BeforeEach
    void setUp() {
        daoMock = mock(CleaningDao.class);
        daoFactoryMock = mock(DaoFactory.class);

        when(daoFactoryMock.getCleaningDao()).thenReturn(daoMock);

        command = new ListAllCleaningCommand();
        command.init(daoFactoryMock);
    }

    @Test
    void execute_whenDaoReturnsList_shouldReturnSameList() {
        Cleaning c1 = mock(Cleaning.class);
        Cleaning c2 = mock(Cleaning.class);
        List<Cleaning> expected = List.of(c1, c2);

        when(daoMock.findAll()).thenReturn(expected);

        List<Cleaning> result = command.execute();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertSame(expected, result);

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsDaoException_shouldThrowServiceException() {
        when(daoMock.findAll()).thenThrow(new DaoException("DB-fel"));

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }
}
