package service.cleaning;

import domain.Cleaning;
import java.util.List;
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
        } catch (RuntimeException e) {
            throw new ServiceException("Kunde inte lista cleanings: " + e.getMessage());
        }
    }
}
