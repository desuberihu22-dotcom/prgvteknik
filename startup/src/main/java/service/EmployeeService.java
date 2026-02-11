package service;

import domain.Employee;
import java.util.List;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 */
public class EmployeeService {

    public List<Employee> getAill() {
        return new EmployeeDao().findAll();
    }

    public Employee getById(int id) {
        return new EmployeeDao().getById(id);
    }

    public Employee save(Employee employee) {
        return new EmployeeDao().save(employee);
    }

    public Employee delete(int id) {
        return new EmployeeDao().delete(id);
    }

}
