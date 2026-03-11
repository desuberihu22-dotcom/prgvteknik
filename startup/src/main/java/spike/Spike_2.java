package spike;

import domain.Employee;
import domain.Room;
import java.util.List;
import service.CommandRunner;
import service.employee.GetEmployeeByIdCommand;
import service.employee.ListAllEmployeeCommand;
import service.room.GetRoomByIdCommand;
import service.room.ListAllRoomCommand;

/**
 *
 * @author Desbele Berihu
 */

public class Spike_2 {

    public static void main(String[] args) {
        CommandRunner runner = new CommandRunner();

        List<Employee> employees = runner.execute(new ListAllEmployeeCommand());
        System.out.println("Alla employees:");
        employees.forEach(System.out::println);

        Employee employee = runner.execute(new GetEmployeeByIdCommand(2));
        System.out.println("Employee med id 2:");
        System.out.println(employee);

        List<Room> rooms = runner.execute(new ListAllRoomCommand());
        System.out.println("Alla rooms:");
        rooms.forEach(System.out::println);

        Room room = runner.execute(new GetRoomByIdCommand(2));
        System.out.println("Room med id 2:");
        System.out.println(room);
    }
}
