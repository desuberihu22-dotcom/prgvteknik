package service.room;

import db.DbConnectionManager;
import domain.Room;
import repository.RoomDao;
import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Beihu
 */
public class SaveRoomCommand implements Command<Room> {

    private final RoomDao dao;
    private final Room room;

    public SaveRoomCommand(Room room) {
        this(new RoomDao(), room);
    }

    public SaveRoomCommand(RoomDao dao, Room room) {
        this.dao = dao;
        this.room = room;
    }

    @Override
    public Room execute() {

        if (room == null) {
            throw new IllegalArgumentException("Room får inte vara null");
        }

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {
            Room saved = dao.save(room);
            return saved;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Kunde inte spara room: " + e.getMessage()
            );
        } finally {
            db.close();
        }
    }
}
