package repository;

/**
 * Denna klass skapar DAO-objekt.
 *
 * Används för att få rätt DAO utan att behöva skapa dem direkt i andra klasser.
 *
 * @author Desbele Berihu
 */
public class DaoFactory {

    public EmployeeDao getEmployeeDao() {
        return new EmployeeDao();
    }

    public RoomDao getRoomDao() {
        return new RoomDao();
    }

    public CleaningDao getCleaningDao() {
        return new CleaningDao();
    }
}
