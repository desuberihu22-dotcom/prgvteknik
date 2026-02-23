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
public class GetRoomByIdServiceTest {

    private RoomDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
    }

    @Test
    void execute_whenRoomExists_shouldReturnRoom() {

        Room expected = new Room(5, "Konferensrum C", 30, 21.5);
        when(daoMock.getById(5)).thenReturn(expected);

        GetRoomByIdService service = new GetRoomByIdService(daoMock, 5);

        Room result = service.execute();

        assertNotNull(result);
        assertEquals(5, result.getId());
        assertEquals("Konferensrum C", result.getRoomName());
        assertEquals(30, result.getArea());
    }

    @Test
    void execute_whenCalled_shouldCallGetByIdOnceWithSameId() {

        when(daoMock.getById(10)).thenReturn(null);

        GetRoomByIdService service = new GetRoomByIdService(daoMock, 10);

        service.execute();

        verify(daoMock, times(1)).getById(10);
        verifyNoMoreInteractions(daoMock);
    }
}
