package service.room;

import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.RoomDao;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class ListAllRoomServiceTest {

    private RoomDao daoMock;
    private ListAllRoomService service;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
        service = new ListAllRoomService(daoMock);
    }

    @Test
    void execute_whenDaoReturnsTwoRooms_shouldReturnListWithTwoRooms() {

        List<Room> mockedList = List.of(
                new Room(1, "Konferens A", 25, 21.0),
                new Room(2, "Mötesrum B", 18, 22.0)
        );

        when(daoMock.findAll()).thenReturn(mockedList);

        List<Room> result = service.execute();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Konferens A", result.get(0).getRoomName());
        assertEquals("Mötesrum B", result.get(1).getRoomName());
    }

    @Test
    void execute_whenCalled_shouldCallFindAllExactlyOnce() {

        when(daoMock.findAll()).thenReturn(List.of());

        service.execute();

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }
}
