package service.cleaning;

import domain.Cleaning;
import repository.DaoException;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class GetCleaningByIdCommand extends BaseCommand<Cleaning> {

    private final int cleaningId;

    public GetCleaningByIdCommand(int cleaningId) {
        this.cleaningId = cleaningId;
    }

    @Override
    public Cleaning execute() {

        if (cleaningId <= 0) {
            throw new IllegalArgumentException("Cleaningid måste vara större än 0");
        }

        try {
            return daoFactory.getCleaningDao()
                    .getById(cleaningId)
                    .orElseThrow(()
                            -> new ServiceException("Ingen cleaning med id " + cleaningId + " hittades"));

        } catch (ServiceException e) {
            throw e;

        } catch (DaoException e) {
            throw new ServiceException(
                    "Fel vid hämtning av cleaning med id " + cleaningId, e
            );
        }
    }
}
