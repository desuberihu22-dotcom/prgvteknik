package service.room;

import domain.Room;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Beihu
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
            Room saved = daoFactory.getRoomDao().save(room);
            return saved;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Kunde inte spara room: " + e.getMessage()
            );
        }
    }
}
