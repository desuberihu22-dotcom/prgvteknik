package service.employee;

import db.DbConnectionManager;
import domain.Employee;
import repository.EmployeeDao;
import service.Command;
import service.ServiceException;

public class DeleteEmployeeCommand implements Command<Employee> {

    private final EmployeeDao employeeDao;
    private final int id;

    public DeleteEmployeeCommand(int id) {
        this(new EmployeeDao(), id);
    }

    public DeleteEmployeeCommand(EmployeeDao employeeDao, int id) {
        this.employeeDao = employeeDao;
        this.id = id;
    }

    @Override
    public Employee execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara större än 0");
        }

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {

            Employee deleted = employeeDao.delete(id);

            if (deleted == null) {
                throw new ServiceException("Ingen employee med id " + id + " kunde tas bort");
            }

            return deleted;

        } catch (RuntimeException e) {

            throw new ServiceException(
                    "Kunde inte ta bort employee med id " + id + ": " + e.getMessage()
            );

        } finally {

            db.close();
        }
    }
}
