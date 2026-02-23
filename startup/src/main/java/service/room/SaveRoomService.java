package service.room;

import domain.Room;
import repository.RoomDao;

/**
 *
 * @author Desbele Beihu
 */
public class SaveRoomService {

    private final RoomDao dao;
    private final Room room;

    public SaveRoomService(Room room) {
        this(new RoomDao(), room);
    }

    public SaveRoomService(RoomDao dao, Room room) {
        this.dao = dao;
        this.room = room;
    }

    public Room execute() {
        return dao.save(room);
    }
}
