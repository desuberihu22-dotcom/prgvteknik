/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spike;

import domain.Employee;
import domain.Room;
import java.util.List;
import service.employee.GetEmployeeByIdService;
import service.employee.ListAllEmployeeService;
import service.room.GetRoomByIdService;
import service.room.ListAllRoomService;

/**
 *
 * @author Desbele Beihu
 */
public class Spike_2 {

    public static void main(String[] args) {
        ListAllEmployeeService employeeService = new ListAllEmployeeService();
//      EmployeeService  employeeService = new  EmployeeService();
        List< Employee> list = employeeService.execute();
        for (Employee employee : list) {
            System.out.println(employee);
        }
        GetEmployeeByIdService getAllEmployeeByIdService = new GetEmployeeByIdService(2);
        Employee employee = getAllEmployeeByIdService.execute();
        System.out.println(employee);

        ListAllRoomService listAllRoomService = new ListAllRoomService();
        List<Room> rooms = listAllRoomService.execute();
        for (Room r : rooms) {
            System.out.println(r);
        }

        GetRoomByIdService getRoomByIdService = new GetRoomByIdService(1);
        Room room = getRoomByIdService.execute();
        System.out.println(room);
    }

}
