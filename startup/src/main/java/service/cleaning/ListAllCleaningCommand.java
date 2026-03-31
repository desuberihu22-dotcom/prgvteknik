package service.cleaning;

import domain.Cleaning;
import java.util.List;
import repository.DaoException;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllCleaningCommand extends BaseCommand<List<Cleaning>> {

    @Override
    public List<Cleaning> execute() {
        try {
            return daoFactory.getCleaningDao().findAll();

        } catch (DaoException e) {
            throw new ServiceException("Kunde inte lista cleanings", e);
        }
    }
}
