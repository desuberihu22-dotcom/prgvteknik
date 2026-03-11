package service.room;

import domain.Room;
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
            Room room = daoFactory.getRoomDao().getById(id);

            if (room == null) {
                throw new ServiceException("Inget room med id " + id + " hittades");
            }
            return room;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Fel vid hämtning av room med id " + id + ": " + e.getMessage());
        }
    }
}
