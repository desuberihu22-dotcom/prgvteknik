package spike;

import domain.Employee;
import domain.Room;
import java.util.List;

import service.ServiceException;
import service.employee.GetEmployeeByIdCommand;
import service.employee.ListAllEmployeeCommand;
import service.room.GetRoomByIdCommand;
import service.room.ListAllRoomCommand;

/**
 * Enkel demo/spike som använder Command-klasserna för att hämta och skriva ut
 * Employees och Rooms.
 *
 * @author Desbele Berihu
 */
public class Spike_2 {

    public static void main(String[] args) {

        try {

            ListAllEmployeeCommand listAllEmployeeCommand = new ListAllEmployeeCommand();
            List<Employee> employees = listAllEmployeeCommand.execute();

            for (Employee e : employees) {
                System.out.println(e);
            }

            GetEmployeeByIdCommand getEmployeeByIdCommand = new GetEmployeeByIdCommand(2);
            Employee employee = getEmployeeByIdCommand.execute();
            System.out.println(employee);

            ListAllRoomCommand listAllRoomCommand = new ListAllRoomCommand();
            List<Room> rooms = listAllRoomCommand.execute();

            for (Room r : rooms) {
                System.out.println(r);
            }

            GetRoomByIdCommand getRoomByIdCommand = new GetRoomByIdCommand(1);
            Room room = getRoomByIdCommand.execute();
            System.out.println(room);

        } catch (ServiceException e) {

            System.out.println("Service-fel: " + e.getMessage());
        } catch (IllegalArgumentException e) {

            System.out.println("Ogiltig indata: " + e.getMessage());
        }
    }
}
