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
public class GetRoomByIdCommand implements Command<Room> {

    private final RoomDao dao;
    private final int id;

    public GetRoomByIdCommand(int id) {
        this(new RoomDao(), id);
    }

    public GetRoomByIdCommand(RoomDao dao, int id) {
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
            Room room = dao.getById(id);

            if (room == null) {
                throw new ServiceException("Inget room med id " + id + " hittades");
            }
            return room;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Fel vid hämtning av room med id " + id + ": " + e.getMessage());
        } finally {
            db.close();
        }
    }
}
