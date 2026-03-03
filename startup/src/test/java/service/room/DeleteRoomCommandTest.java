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
public class DeleteRoomCommandTest {

    private RoomDao daoMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
    }

    @Test
    void execute_whenDaoDeletesRoom_shouldReturnDeletedRoom() {

        Room deleted = new Room(3, "Litet rum", 12, 22.0, 9);
        when(daoMock.delete(3)).thenReturn(deleted);

        DeleteRoomCommand service = new DeleteRoomCommand(daoMock, 3);

        Room result = service.execute();

        assertNotNull(result);
        assertEquals(3, result.getId());
        assertEquals("Litet rum", result.getRoomName());

        verify(daoMock, times(1)).delete(3);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoReturnsNull_shouldThrowServiceExceptionAndCallDeleteOnce() {

        when(daoMock.delete(10)).thenReturn(null);

        DeleteRoomCommand service = new DeleteRoomCommand(daoMock, 10);

        ServiceException ex = assertThrows(ServiceException.class, service::execute);
        assertTrue(ex.getMessage().contains("10"));

        verify(daoMock, times(1)).delete(10);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdIsZeroOrNegative_shouldThrowIllegalArgumentExceptionWithoutDaoCall() {

        DeleteRoomCommand zero = new DeleteRoomCommand(daoMock, 0);
        assertThrows(IllegalArgumentException.class, zero::execute);

        DeleteRoomCommand negative = new DeleteRoomCommand(daoMock, -1);
        assertThrows(IllegalArgumentException.class, negative::execute);

        verifyNoInteractions(daoMock);
    }
}
