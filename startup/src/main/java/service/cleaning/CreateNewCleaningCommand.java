package service.cleaning;

import domain.Cleaning;
import domain.Employee;
import domain.Room;
import java.time.LocalDateTime;
import repository.DaoException;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class CreateNewCleaningCommand extends BaseCommand<Cleaning> {

    private final int cardId;
    private final int readerId;

    public CreateNewCleaningCommand(int cardId, int readerId) {
        this.cardId = cardId;
        this.readerId = readerId;
    }

    @Override
    public Cleaning execute() {

        if (cardId <= 0) {
            throw new IllegalArgumentException("cardId måste vara större än 0");
        }
        if (readerId <= 0) {
            throw new IllegalArgumentException("readerId måste vara större än 0");
        }

        try {
            Employee employee = daoFactory.getEmployeeDao().getByCardId(cardId);
            if (employee == null) {
                throw new ServiceException("Ingen employee med cardId " + cardId + " hittades");
            }

            Room room = daoFactory.getRoomDao().getByReaderId(readerId);
            if (room == null) {
                throw new ServiceException("Inget room med readerId " + readerId + " hittades");
            }

            Cleaning cleaning = new Cleaning(
                    employee.getId(),
                    room.getId(),
                    LocalDateTime.now()
            );

            return daoFactory.getCleaningDao().save(cleaning);

        } catch (ServiceException e) {
            throw e;

        } catch (DaoException e) {
            throw new ServiceException("Kunde inte skapa cleaning", e);
        }
    }
}
