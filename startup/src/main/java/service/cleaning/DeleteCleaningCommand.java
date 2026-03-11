package service.cleaning;

import domain.Cleaning;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteCleaningCommand extends BaseCommand<Cleaning> {

    private final int id;

    public DeleteCleaningCommand(int id) {
        this.id = id;
    }

    @Override
    public Cleaning execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara större än 0");
        }

        try {
            Cleaning deleted = daoFactory.getCleaningDao().delete(id);

            if (deleted == null) {
                throw new ServiceException("Ingen cleaning med id " + id + " kunde tas bort");
            }

            return deleted;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Kunde inte ta bort cleaning med id " + id + ": " + e.getMessage()
            );
        }
    }
}
