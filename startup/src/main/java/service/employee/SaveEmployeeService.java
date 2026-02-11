
package service.employee;

import domain.Employee;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 */
public class SaveEmployeeService {

    private Employee employee;

    public SaveEmployeeService(Employee employee) {
        this.employee = employee;
    }

    public Employee execute() {
        return new EmployeeDao().save(employee);
    }
}
