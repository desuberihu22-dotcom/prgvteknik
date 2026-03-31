package service.room;

import domain.Room;
import repository.DaoException;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class SaveRoomCommand extends BaseCommand<Room> {

    private final Room room;

    public SaveRoomCommand(Room room) {
        this.room = room;
    }

    @Override
    public Room execute() {

        if (room == null) {
            throw new IllegalArgumentException("Room får inte vara null");
        }

        try {
            return daoFactory.getRoomDao().save(room);

        } catch (DaoException e) {
            throw new ServiceException("Kunde inte spara room", e);
        }
    }
}
