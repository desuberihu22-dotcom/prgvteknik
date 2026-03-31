package service.room;

import domain.Room;
import repository.DaoException;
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
            return daoFactory.getRoomDao()
                    .delete(id)
                    .orElseThrow(()
                            -> new ServiceException("Inget room med id " + id + " kunde tas bort"));

        } catch (ServiceException e) {
            throw e;

        } catch (DaoException e) {
            throw new ServiceException("Kunde inte ta bort room med id " + id, e);
        }
    }
}
