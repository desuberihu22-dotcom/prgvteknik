package service.room;

import domain.Room;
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
public class SaveRoomCommandTest {

    private RoomDao daoMock;
    private DaoFactory daoFactoryMock;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
        daoFactoryMock = mock(DaoFactory.class);
        when(daoFactoryMock.getRoomDao()).thenReturn(daoMock);
    }

    @Test
    void execute_whenDaoSavesRoom_shouldReturnSavedRoom() {
        Room input = new Room("Nytt rum", 20, 21.0, 200);
        Room saved = new Room(100, "Nytt rum", 20, 21.0, 200);

        when(daoMock.save(input)).thenReturn(saved);

        SaveRoomCommand command = new SaveRoomCommand(input);
        command.init(daoFactoryMock);

        Room result = command.execute();

        assertNotNull(result);
        assertEquals(100, result.getId());

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsDaoException_shouldThrowServiceException() {
        Room input = new Room("FelRum", 20, 21.0, 300);
        when(daoMock.save(input)).thenThrow(new DaoException("DB error"));

        SaveRoomCommand command = new SaveRoomCommand(input);
        command.init(daoFactoryMock);

        assertThrows(ServiceException.class, command::execute);

        verify(daoMock, times(1)).save(input);
        verifyNoMoreInteractions(daoMock);
    }
}
