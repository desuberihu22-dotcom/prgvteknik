package service;

import domain.Employee;
import java.util.List;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 */
public class EmployeeService {

    private EmployeeDao employeeDao;

    public EmployeeService(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    public EmployeeService() {
        this.employeeDao = new EmployeeDao();
    }

    public List<Employee> findAll() {
        return employeeDao.findAll();
    }

    public Employee getById(int id) {
        return employeeDao.getById(id);
    }

    public Employee save(Employee employee) {
        return employeeDao.save(employee);
    }

    public Employee delete(int id) {
        return employeeDao.delete(id);
    }

}
