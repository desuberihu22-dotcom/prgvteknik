package service.employee;

import domain.Employee;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 */
public class SaveEmployeeService {

    private final EmployeeDao dao;
    private final Employee employee;

    public SaveEmployeeService(Employee employee) {
        this(new EmployeeDao(), employee);
    }

    public SaveEmployeeService(EmployeeDao dao, Employee employee) {
        this.dao = dao;
        this.employee = employee;
    }

    public Employee execute() {
        return dao.save(employee);
    }
}
