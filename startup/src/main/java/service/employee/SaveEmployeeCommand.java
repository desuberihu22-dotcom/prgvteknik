package service.employee;

import domain.Employee;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */

public class SaveEmployeeCommand extends BaseCommand<Employee> {

    private final Employee employee;

    public SaveEmployeeCommand(Employee employee) {
        this.employee = employee;
    }

    @Override
    public Employee execute() {
        if (employee == null) {
            throw new IllegalArgumentException("Employee får inte vara null");
        }

        try {
            return daoFactory.getEmployeeDao().save(employee);
        } catch (RuntimeException e) {
            throw new ServiceException("Kunde inte spara employee: " + e.getMessage(), e);
        }
    }
}
