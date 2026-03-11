package spike;

import domain.Employee;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import service.CommandRunner;
import service.ServiceException;
import service.employee.DeleteEmployeeCommand;
import service.employee.GetEmployeeByIdCommand;
import service.employee.ListAllEmployeeCommand;
import service.employee.SaveEmployeeCommand;

/**
 *
 *
 * @author Desbele Berihu
 */
public class Spike5 {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        try {
            printAllEmployees();
            Employee savedEmployee = printNewSavedEmployee();
            printEmployeeBasedOnId(savedEmployee.getId());
            printDeletedEmployee(savedEmployee.getId());
        } catch (ServiceException e) {
            System.out.println("Service-fel: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Oväntat fel: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void printAllEmployees() {
        CommandRunner commandRunner = new CommandRunner();
        List<Employee> employees = commandRunner.execute(new ListAllEmployeeCommand());

        System.out.println("Alla anställda:");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        System.out.println();
    }

    private static Employee printNewSavedEmployee() {
        CommandRunner commandRunner = new CommandRunner();

        Employee savedEmployee = commandRunner.execute(
                new SaveEmployeeCommand(
                        new Employee("Albert", "Einstein", 1987, 19424)
                )
        );

        System.out.println("Ny sparad employee:");
        System.out.println(savedEmployee);
        System.out.println();

        return savedEmployee;
    }

    private static void printEmployeeBasedOnId(int empId) {
        CommandRunner commandRunner = new CommandRunner();
        Employee employee = commandRunner.execute(new GetEmployeeByIdCommand(empId));

        System.out.println("Employee hämtad med id " + empId + ":");
        System.out.println(employee);
        System.out.println();
    }

    private static void printDeletedEmployee(int empId) {
        CommandRunner commandRunner = new CommandRunner();
        Employee employee = commandRunner.execute(new DeleteEmployeeCommand(empId));

        System.out.println("Borttagen employee:");
        System.out.println(employee);
        System.out.println();
    }
}
