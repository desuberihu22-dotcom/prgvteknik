package service.room;

import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.RoomDao;
import service.ServiceException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */
public class GetRoomByIdCommandTest {

    private RoomDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
    }

    @Test
    void execute_whenRoomExists_shouldReturnRoom() {

        Room expected = new Room(5, "Konferensrum C", 30, 21.5, 123);
        when(daoMock.getById(5)).thenReturn(expected);

        GetRoomByIdCommand service = new GetRoomByIdCommand(daoMock, 5);

        Room result = service.execute();

        assertNotNull(result);
        assertEquals(5, result.getId());
        assertEquals("Konferensrum C", result.getRoomName());

        verify(daoMock, times(1)).getById(5);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenRoomNotFound_shouldThrowServiceException() {

        when(daoMock.getById(10)).thenReturn(null);

        GetRoomByIdCommand service = new GetRoomByIdCommand(daoMock, 10);

        assertThrows(ServiceException.class, service::execute);

        verify(daoMock, times(1)).getById(10);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdInvalid_shouldThrowIllegalArgumentException() {

        GetRoomByIdCommand service = new GetRoomByIdCommand(daoMock, 0);

        assertThrows(IllegalArgumentException.class, service::execute);
        verifyNoInteractions(daoMock);
    }
}
