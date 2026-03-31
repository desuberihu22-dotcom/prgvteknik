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

public class GetRoomByIdCommandTest {

    private RoomDao daoMock;
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getRoomDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenRoomExists_shouldReturnRoom() {
        Room room = new Room(5, "Konferensrum C", 30, 21.5, 123);

        when(daoMock.getById(5)).thenReturn(Optional.of(room));

        GetRoomByIdCommand command = new GetRoomByIdCommand(5);
        command.init(daoFactoryMock);

        Room result = command.execute();

        assertNotNull(result);
        assertEquals(5, result.getId());

        verify(daoMock, times(1)).getById(5);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenRoomMissing_shouldThrowServiceException() {
        when(daoMock.getById(10)).thenReturn(Optional.empty());

        GetRoomByIdCommand command = new GetRoomByIdCommand(10);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).getById(10);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenIdInvalid_shouldThrowIllegalArgumentException() {
        GetRoomByIdCommand command = new GetRoomByIdCommand(0);
        command.init(daoFactoryMock);

        assertThrows(IllegalArgumentException.class, command::execute);
        verifyNoInteractions(daoMock);
    }
}
