package spike;

import db.DbConnectionManager;
import domain.Employee;
import domain.Room;
import repository.EmployeeDao;
import repository.RoomDao;

import java.util.List;

/**
 *
 * @author Desbele Berihu
 */
public class Spike1 {

    private final EmployeeDao employeeDao = new EmployeeDao();
    private final RoomDao roomDao = new RoomDao();

    public static void main(String[] args) {

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {
            new Spike1().run();
        } finally {

            db.close();
        }
    }

    private void run() {
        System.out.println("TEST AV EMPLOYEE DAO");
        testEmployeeCrud();

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("TEST AV ROOM DAO");
        testRoomCrud();
    }

    private void testEmployeeCrud() {

        Employee e = new Employee("Test", "Person", 1995, 123);

        System.out.println("Skapar employee...");
        Employee created = employeeDao.save(e);
        System.out.println("Skapad: " + created);

        int id = created.getId();

        System.out.println("Hämtar employee med id " + id);
        Employee fromDb = employeeDao.getById(id).get();
        System.out.println("Hämtad: " + fromDb);

        System.out.println("Alla employees:");
        List<Employee> all = employeeDao.findAll();
        for (Employee emp : all) {
            System.out.println(emp);
        }

        System.out.println("Uppdaterar employee...");
        fromDb.setLastName("Uppdaterad");
        Employee updated = employeeDao.save(fromDb);
        System.out.println("Efter uppdatering: " + updated);

        System.out.println("Tar bort employee med id " + id);
        Employee deleted = employeeDao.delete(id).get();
        System.out.println("Borttagen? " + deleted);

        System.out.println("Alla employees:");
        List<Employee> alla = employeeDao.findAll();
        for (Employee emp : alla) {
            System.out.println(emp);
        }

        Employee afterDelete = employeeDao.getById(id).get();
        System.out.println("Efter delete (borde vara null): " + afterDelete);
    }

    private void testRoomCrud() {

        Room r = new Room("TestRum", 18, 23.0, 44);

        System.out.println("Skapar room...");
        Room created = roomDao.save(r);
        System.out.println("Skapat: " + created);

        int id = created.getId();

        System.out.println("Hämtar room med id " + id);
        Room fromDb = roomDao.getById(id).get();
        System.out.println("Hämtad: " + fromDb);

        System.out.println("Alla rooms:");
        List<Room> all = roomDao.findAll();
        for (Room room : all) {
            System.out.println(room);
        }

        System.out.println("Uppdaterar room...");
        fromDb.setArea(30);
        Room updated = roomDao.save(fromDb);
        System.out.println("Efter uppdatering: " + updated);

        System.out.println("Tar bort room med id " + id);
        Room deleted = roomDao.delete(id).get();
        System.out.println("Borttagen? " + deleted);

        Room afterDelete = roomDao.getById(id).get();
        System.out.println("Efter delete (borde vara null): " + afterDelete);
    }
}
