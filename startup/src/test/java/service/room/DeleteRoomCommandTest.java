package service.room;

import domain.Room;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.DaoFactory;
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
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getRoomDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenDaoDeletesRoom_shouldReturnDeletedRoom() {
        Room deleted = new Room(3, "Litet rum", 12, 22.0, 9);

        when(daoMock.delete(3)).thenReturn(Optional.of(deleted));

        DeleteRoomCommand command = new DeleteRoomCommand(3);
        command.init(daoFactoryMock);

        Room result = command.execute();

        assertNotNull(result);
        assertEquals(3, result.getId());

        verify(daoMock, times(1)).delete(3);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenRoomDoesNotExist_shouldThrowServiceException() {
        when(daoMock.delete(10)).thenReturn(Optional.empty());

        DeleteRoomCommand command = new DeleteRoomCommand(10);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).delete(10);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdInvalid_shouldThrowIllegalArgumentException() {
        DeleteRoomCommand command = new DeleteRoomCommand(0);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);
        verifyNoInteractions(daoMock);
    }
}
