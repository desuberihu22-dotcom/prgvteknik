package service.room;

import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.RoomDao;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class DeleteRoomServiceTest {

    private RoomDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
    }

    @Test
    void execute_whenDaoDeletesRoom_shouldReturnDeletedRoom() {

        Room deleted = new Room(3, "Litet rum", 12, 22.0);
        when(daoMock.delete(3)).thenReturn(deleted);

        DeleteRoomService service = new DeleteRoomService(daoMock, 3);

        Room result = service.execute();

        assertNotNull(result);
        assertEquals(3, result.getId());
        assertEquals("Litet rum", result.getRoomName());
    }

    @Test
    void execute_whenCalled_shouldCallDeleteExactlyOnceWithSameId() {

        when(daoMock.delete(10)).thenReturn(null);

        DeleteRoomService service = new DeleteRoomService(daoMock, 10);

        service.execute();

        verify(daoMock, times(1)).delete(10);
        verifyNoMoreInteractions(daoMock);
    }
}
