package service.employee;

import db.DbConnectionManager;
import domain.Employee;
import repository.EmployeeDao;
import service.Command;
import service.ServiceException;

/**
 * vi ska öppna deta bassen och stänga
 *
 * @author Desbele Berihu
 */
public class SaveEmployeeCommand implements Command<Employee> {

    private final EmployeeDao dao;
    private final Employee employee;

    public SaveEmployeeCommand(Employee employee) {
        this(new EmployeeDao(), employee);
    }

    public SaveEmployeeCommand(EmployeeDao dao, Employee employee) {
        this.dao = dao;
        this.employee = employee;
    }

    @Override
    public Employee execute() {
        if (employee == null) {
            throw new IllegalArgumentException("Employee får inte vara null");
        }

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();
        try {
            return dao.save(employee);
        } catch (RuntimeException e) {
            throw new ServiceException("Kunde inte spara employee: " + e.getMessage());
        } finally {
            db.close();
        }
    }
}
