package service.room;

import db.DbConnectionManager;
import domain.Room;
import java.util.List;
import repository.RoomDao;
import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllRoomCommand implements Command<List<Room>> {

    private final RoomDao dao;

    public ListAllRoomCommand() {
        this(new RoomDao());
    }

    public ListAllRoomCommand(RoomDao dao) {
        this.dao = dao;
    }

    @Override
    public List<Room> execute() {
        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {
            List<Room> rooms = dao.findAll();
            return rooms;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Kunde inte hämta alla rooms: " + e.getMessage()
            );
        } finally {
            db.close();
        }
    }
}
