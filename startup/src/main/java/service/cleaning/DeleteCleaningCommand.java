package service.cleaning;

import db.DbConnectionManager;
import domain.Cleaning;
import repository.CleaningDao;
import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteCleaningCommand implements Command<Cleaning> {

    private final CleaningDao cleaningDao;
    private final int id;

    public DeleteCleaningCommand(int id) {
        this(new CleaningDao(), id);
    }

    public DeleteCleaningCommand(CleaningDao cleaningDao, int id) {
        this.cleaningDao = cleaningDao;
        this.id = id;
    }

    @Override
    public Cleaning execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara större än 0");
        }

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {
            Cleaning deleted = cleaningDao.delete(id);

            if (deleted == null) {
                throw new ServiceException("Ingen cleaning med id " + id + " kunde tas bort");
            }

            return deleted;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Kunde inte ta bort cleaning med id " + id + ": " + e.getMessage()
            );
        } finally {
            db.close();
        }
    }
}
