package service.room;

import domain.Room;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteRoomCommand extends BaseCommand<Room> {

    private final int id;

    public DeleteRoomCommand(int id) {
        this.id = id;
    }

    @Override
    public Room execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara större än 0");
        }

        try {
            Room deleted = daoFactory.getRoomDao().delete(id);

            if (deleted == null) {
                throw new ServiceException("Inget room med id " + id + " kunde tas bort");
            }

            return deleted;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Kunde inte ta bort room med id " + id + ": " + e.getMessage());
        }
    }
}
