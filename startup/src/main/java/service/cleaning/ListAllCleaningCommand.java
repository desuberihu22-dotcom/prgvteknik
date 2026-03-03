package service.cleaning;

import db.DbConnectionManager;
import domain.Cleaning;
import java.util.List;
import repository.CleaningDao;
import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllCleaningCommand implements Command<List<Cleaning>> {

    private final CleaningDao cleaningDao;

    public ListAllCleaningCommand() {
        this(new CleaningDao());
    }

    public ListAllCleaningCommand(CleaningDao cleaningDao) {
        this.cleaningDao = cleaningDao;
    }

    @Override
    public List<Cleaning> execute() {

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {
            List<Cleaning> cleanings = cleaningDao.findAll();

            return cleanings;

        } catch (RuntimeException e) {
            throw new ServiceException("Kunde inte hämta alla cleanings: " + e.getMessage());
        } finally {
            db.close();
        }
    }
}
