package service.room;

import domain.Room;
import java.util.List;
import repository.RoomDao;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllRoomService {

    private final RoomDao dao;

    public ListAllRoomService() {
        this(new RoomDao());
    }

    public ListAllRoomService(RoomDao dao) {
        this.dao = dao;
    }

    public List<Room> execute() {
        return dao.findAll();
    }
}
