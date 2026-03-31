package service;

import domain.Employee;
import java.util.List;
import repository.EmployeeDao;

/**
 * Denna klass används för att hantera Employee-logik.
 *
 * Den anropar EmployeeDao för att hämta, spara och ta bort employees från
 * databasen.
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
        return employeeDao.getById(id).get();
    }

    public Employee save(Employee employee) {
        return employeeDao.save(employee);
    }

    public Employee delete(int id) {
        return employeeDao.delete(id).get();
    }

}
