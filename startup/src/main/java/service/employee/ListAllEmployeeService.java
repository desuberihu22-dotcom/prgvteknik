package service.employee;

import domain.Employee;
import java.util.List;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 *
 */
public class ListAllEmployeeService {

    private final EmployeeDao dao;

    public ListAllEmployeeService() {
        this(new EmployeeDao());
    }

    public ListAllEmployeeService(EmployeeDao dao) {
        this.dao = dao;
    }

    public List<Employee> execute() {
        return dao.findAll();
    }

}
