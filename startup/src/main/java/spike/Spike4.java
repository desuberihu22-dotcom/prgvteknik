package spike;

import service.CommandRunner;
import db.DbConnectionManager;
import domain.Cleaning;
import domain.Employee;
import domain.Room;
import repository.EmployeeDao;
import repository.RoomDao;
import service.ServiceException;
import service.cleaning.CreateNewCleaningCommand;
import service.cleaning.GetCleaningByIdCommand;
import service.cleaning.ListAllCleaningCommand;

import java.util.List;

/**
 *
 * @author Desbele Berihu
 */

public class Spike4 {

    private final EmployeeDao employeeDao = new EmployeeDao();
    private final RoomDao roomDao = new RoomDao();

    public static void main(String[] args) {
        try {
            new Spike4().run();
        } catch (ServiceException e) {
            System.out.println("Service-fel: " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.out.println("Fel indata: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Oväntat fel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void run() {
        System.out.println("SpikeCleaningDemo startar...\n");

        Employee createdEmployee = null;
        Room createdRoom = null;

        int testCardId = 900000 + (int) (Math.random() * 10000);
        int testReaderId = 800000 + (int) (Math.random() * 10000);

        DbConnectionManager db = DbConnectionManager.getInstance();

        try {

            db.open();

            createdEmployee = employeeDao.save(
                    new Employee("Spike", "Employee", 1995, testCardId)
            );
            createdEmployee = employeeDao.save(
                    new Employee("Desbele", "Employee", 1995, testCardId)
            );

            createdRoom = roomDao.save(
                    new Room("SpikeRoom", 25, 21.5, testReaderId)
            );
            createdRoom = roomDao.save(
                    new Room("DesbelesRoom", 26, 22.5, testReaderId));

            System.out.println("Employee skapad:");
            System.out.println(createdEmployee);
            System.out.println();

            System.out.println("Room skapat:");
            System.out.println(createdRoom);
            System.out.println();

        } finally {
            db.close();
        }

        CommandRunner runner = new CommandRunner();

        System.out.println("Simulerar att kort registreras i läsare...");
        System.out.println("cardId = " + testCardId);
        System.out.println("readerId = " + testReaderId);
        System.out.println();

        Cleaning createdCleaning = runner.execute(
                new CreateNewCleaningCommand(testCardId, testReaderId)
        );

        System.out.println("Cleaning skapad i databasen:");
        System.out.println(createdCleaning);
        System.out.println();

        Cleaning fetchedCleaning = new CommandRunner().execute(
                new GetCleaningByIdCommand(createdCleaning.getId())
        );

        System.out.println("Hämtad cleaning:");
        System.out.println(fetchedCleaning);
        System.out.println();

        List<Cleaning> allCleanings = new CommandRunner().execute(
                new ListAllCleaningCommand()
        );

        System.out.println("Alla cleanings:");
        for (Cleaning cleaning : allCleanings) {
            System.out.println(cleaning);
        }

    }
}
