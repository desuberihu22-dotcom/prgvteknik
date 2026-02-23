package service.room;

import domain.Room;
import repository.RoomDao;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteRoomService {

    private final RoomDao dao;
    private final int id;

    public DeleteRoomService(int id) {
        this(new RoomDao(), id);
    }

    public DeleteRoomService(RoomDao dao, int id) {
        this.dao = dao;
        this.id = id;
    }

    public Room execute() {
        return dao.delete(id);
    }
}
