package service.room;

import db.DbConnectionManager;
import domain.Room;
import repository.RoomDao;
import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteRoomCommand implements Command<Room> {

    private final RoomDao dao;
    private final int id;

    public DeleteRoomCommand(int id) {
        this(new RoomDao(), id);
    }

    public DeleteRoomCommand(RoomDao dao, int id) {
        this.dao = dao;
        this.id = id;
    }

    @Override
    public Room execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara större än 0");
        }
        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();
        try {
            Room deleted = dao.delete(id);
            if (deleted == null) {
                throw new ServiceException("Inget room med id " + id + " kunde tas bort");
            }

            return deleted;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Kunde inte ta bort room med id " + id + ": " + e.getMessage());
        } finally {

            db.close();
        }
    }
}
