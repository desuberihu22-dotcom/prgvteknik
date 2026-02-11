package service.room;

import domain.Room;
import repository.RoomDao;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteRoomService {

    private int id;

    public DeleteRoomService(int id) {
        this.id = id;
    }

    public Room execute() {
        return new RoomDao().delete(id);
    }

}
