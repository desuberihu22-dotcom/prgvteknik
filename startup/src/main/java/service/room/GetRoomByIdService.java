package service.room;

import domain.Room;
import repository.RoomDao;

/**
 *
 * @author Desbele Beihu
 */
public class GetRoomByIdService {

    private final RoomDao dao;
    private final int id;

    public GetRoomByIdService(int id) {
        this(new RoomDao(), id);
    }

    public GetRoomByIdService(RoomDao dao, int id) {
        this.dao = dao;
        this.id = id;
    }

    public Room execute() {
        return dao.getById(id);
    }
}
