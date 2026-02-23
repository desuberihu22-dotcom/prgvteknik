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
public class SaveRoomServiceTest {

    private RoomDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
    }

    @Test
    void execute_whenDaoSavesRoom_shouldReturnSavedRoomWithGeneratedId() {

        Room input = new Room("Nytt rum", 20, 21.0);
        Room saved = new Room(100, "Nytt rum", 20, 21.0);

        when(daoMock.save(input)).thenReturn(saved);

        SaveRoomService service = new SaveRoomService(daoMock, input);

        Room result = service.execute();

        assertNotNull(result);
        assertEquals(100, result.getId());
        assertEquals("Nytt rum", result.getRoomName());
    }

    @Test
    void execute_whenCalled_shouldCallSaveExactlyOnceWithSameRoom() {

        Room input = new Room("TestRum", 18, 23.0);
        when(daoMock.save(input)).thenReturn(input);

        SaveRoomService service = new SaveRoomService(daoMock, input);

        service.execute();

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }
}
