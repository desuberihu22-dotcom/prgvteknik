package service.room;

import domain.Room;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.DaoException;
import repository.DaoFactory;
import repository.RoomDao;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllRoomCommandTest {

    private RoomDao daoMock;
    private DaoFactory daoFactoryMock;
    private ListAllRoomCommand command;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getRoomDao()).thenReturn(daoMock);

        command = new ListAllRoomCommand();
        command.init(daoFactoryMock);
    }

    @Test
    void execute_whenDaoReturnsRooms_shouldReturnList() {
        List<Room> mockedList = List.of(
                new Room(1, "Konferens A", 25, 21.0, 100),
                new Room(2, "Mötesrum B", 18, 22.0, 101)
        );

        when(daoMock.findAll()).thenReturn(mockedList);

        List<Room> result = command.execute();

        assertNotNull(result);
        assertEquals(2, result.size());

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsDaoException_shouldThrowServiceException() {
        when(daoMock.findAll()).thenThrow(new DaoException("DB error"));

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }
}
