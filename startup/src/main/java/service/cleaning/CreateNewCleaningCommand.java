package service.cleaning;

import db.DbConnectionManager;
import domain.*;
import java.time.LocalDateTime;
import repository.*;

import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */
public class CreateNewCleaningCommand implements Command<Cleaning> {

    private final CleaningDao cleaningDao;
    private final EmployeeDao employeeDao;
    private final RoomDao roomDao;
    private final int cardId;
    private final int readerId;

    public CreateNewCleaningCommand(int cardId, int readerId) {
        this(new CleaningDao(), new EmployeeDao(), new RoomDao(), cardId, readerId);
    }

    public CreateNewCleaningCommand(CleaningDao cleaningDao,
            EmployeeDao employeeDao,
            RoomDao roomDao,
            int cardId, int readerId) {
        this.cleaningDao = cleaningDao;
        this.employeeDao = employeeDao;
        this.roomDao = roomDao;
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

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {

            Employee employee = employeeDao.getByCardId(cardId);
            if (employee == null) {
                throw new ServiceException("Ingen employee med cardId " + cardId + " hittades");
            }

            Room room = roomDao.getByReaderId(readerId);
            if (room == null) {
                throw new ServiceException("Inget room med readerId " + readerId + " hittades");
            }

            Cleaning cleaning = new Cleaning(
                    employee.getId(),
                    room.getId(),
                    LocalDateTime.now()
            );

            return cleaningDao.save(cleaning);

        } catch (RuntimeException e) {

            throw new ServiceException("Kunde inte skapa cleaning: " + e.getMessage());
        } finally {

            db.close();
        }
    }
}
