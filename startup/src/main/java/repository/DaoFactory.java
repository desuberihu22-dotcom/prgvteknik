package repository;

/**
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
