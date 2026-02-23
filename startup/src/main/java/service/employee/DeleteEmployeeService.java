package service.employee;

import domain.Employee;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 *
 *
 */
public class DeleteEmployeeService {

    private final EmployeeDao employeeDao;
    private final int id;

    public DeleteEmployeeService(int id) {
        this(new EmployeeDao(), id);
    }

    public DeleteEmployeeService(EmployeeDao employeeDao, int id) {
        this.employeeDao = employeeDao;
        this.id = id;
    }

    public Employee execute() {
        return employeeDao.delete(id);
    }

}
