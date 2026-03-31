package service.cleaning;

import domain.Cleaning;
import repository.DaoException;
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
            return daoFactory.getCleaningDao()
                    .delete(id)
                    .orElseThrow(()
                            -> new ServiceException("Ingen cleaning med id " + id + " kunde tas bort"));

        } catch (ServiceException e) {
            throw e;

        } catch (DaoException e) {
            throw new ServiceException(
                    "Kunde inte ta bort cleaning med id " + id, e
            );
        }
    }
}
