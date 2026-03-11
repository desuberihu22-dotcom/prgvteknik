package service.cleaning;

import domain.Cleaning;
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
            Cleaning cleaning = daoFactory.getCleaningDao().getById(cleaningId);

            if (cleaning == null) {
                throw new ServiceException("Ingen cleaning med id " + cleaningId + " hittades");
            }
            return cleaning;

        } catch (RuntimeException e) {
            throw new ServiceException(
                    "Fel vid hämtning av cleaning med id " + cleaningId + ": " + e.getMessage()
            );
        }
    }
}
