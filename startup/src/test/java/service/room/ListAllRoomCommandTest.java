package service.room;

import domain.Room;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repository.RoomDao;
import service.ServiceException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 *
 * @author Desbele Berihu
 */

public class ListAllRoomCommandTest {

    private RoomDao daoMock;
    private ListAllRoomCommand service;

    @BeforeEach
    void setUp() {
        daoMock = mock(RoomDao.class);
        service = new ListAllRoomCommand(daoMock);
    }

    @Test
    void execute_whenDaoReturnsRooms_shouldReturnList() {

        List<Room> mockedList = List.of(
                new Room(1, "Konferens A", 25, 21.0, 100),
                new Room(2, "Mötesrum B", 18, 22.0, 101)
        );

        when(daoMock.findAll()).thenReturn(mockedList);

        List<Room> result = service.execute();

        assertNotNull(result);
        assertEquals(2, result.size());

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }

    @Test
    void execute_whenDaoThrowsException_shouldThrowServiceException() {

        when(daoMock.findAll()).thenThrow(new RuntimeException("DB error"));

        assertThrows(ServiceException.class, service::execute);

        verify(daoMock, times(1)).findAll();
        verifyNoMoreInteractions(daoMock);
    }
}
