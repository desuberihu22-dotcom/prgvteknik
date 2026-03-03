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
public class GetCleaningByIdCommand implements Command<Cleaning> {

    private final CleaningDao cleaningDao;
    private final int cleaningId;

    public GetCleaningByIdCommand(int cleaningId) {
        this(new CleaningDao(), cleaningId);
    }

    public GetCleaningByIdCommand(CleaningDao cleaningDao, int cleaningId) {
        this.cleaningDao = cleaningDao;
        this.cleaningId = cleaningId;
    }

    @Override
    public Cleaning execute() {

        if (cleaningId <= 0) {
            throw new IllegalArgumentException("Cleaningid måste vara större än 0");
        }

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {
            Cleaning cleaning = cleaningDao.getById(cleaningId);

            if (cleaning == null) {
                throw new ServiceException("Ingen cleaning med id " + cleaningId + " hittades");
            }
            return cleaning;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Fel vid hämtning av cleaning med id " + cleaningId + ": " + e.getMessage()
            );
        } finally {
            db.close();
        }
    }
}
