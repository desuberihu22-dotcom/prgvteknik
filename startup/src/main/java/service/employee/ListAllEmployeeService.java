
package service.employee;

import domain.Employee;
import java.util.List;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllEmployeeService {

    public List<Employee> execute() {
        return new EmployeeDao().findAll();
    }

}
