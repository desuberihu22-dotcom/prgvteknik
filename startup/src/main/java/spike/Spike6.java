package spike;

import domain.Cleaning;
import domain.Employee;
import domain.Room;
import java.util.List;
import java.util.Random;
import service.CommandRunner;
import service.cleaning.CreateNewCleaningCommand;
import service.employee.ListAllEmployeeCommand;
import service.employee.SaveEmployeeCommand;
import service.room.ListAllRoomCommand;
import service.room.SaveRoomCommand;

/**
 *
 * @author Desbele Berihu
 */
public class Spike6 {

    public static void main(String[] args) {
        Random random = new Random();

        int uniqueCardId = random.nextInt(1000) + 1;
        CommandRunner runner = new CommandRunner();

        Employee savedEmployee = runner.execute(
                new SaveEmployeeCommand(
                        new Employee(0, "Desbele", "Berihu", 1995, uniqueCardId)
                )
        );
        System.out.println("Sparad employee: " + savedEmployee);
        int uniqueRederId = random.nextInt(1000) + 1;
        Room savedRoom = runner.execute(
                new SaveRoomCommand(
                        new Room("DesusRoom", 600, 21.5, uniqueRederId)
                )
        );
        System.out.println("Sparat room: " + savedRoom);

        List<Employee> employees = runner.execute(new ListAllEmployeeCommand());
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        List<Room> rooms = runner.execute(new ListAllRoomCommand());
        for (Room room : rooms) {
            System.out.println(room);
        }

        Cleaning cleaning = runner.execute(new CreateNewCleaningCommand(uniqueCardId, 2001));
        System.out.println("Skapad cleaning: " + cleaning);
    }
}
