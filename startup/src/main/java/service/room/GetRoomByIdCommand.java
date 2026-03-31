package service.room;

import domain.Room;
import repository.DaoException;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Beihu
 */
public class GetRoomByIdCommand extends BaseCommand<Room> {

    private final int id;

    public GetRoomByIdCommand(int id) {
        this.id = id;
    }

    @Override
    public Room execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara större än 0");
        }

        try {
            return daoFactory.getRoomDao()
                    .getById(id)
                    .orElseThrow(()
                            -> new ServiceException("Inget room med id " + id + " hittades"));

        } catch (ServiceException e) {
            throw e;

        } catch (DaoException e) {
            throw new ServiceException("Fel vid hämtning av room med id " + id, e);
        }
    }
}
