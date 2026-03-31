package service.room;

import domain.Room;
import java.util.List;
import repository.DaoException;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllRoomCommand extends BaseCommand<List<Room>> {

    @Override
    public List<Room> execute() {
        try {
            return daoFactory.getRoomDao().findAll();

        } catch (DaoException e) {
            throw new ServiceException("Kunde inte lista rooms", e);
        }
    }
}
