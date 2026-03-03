package service.employee;

import db.DbConnectionManager;
import domain.Employee;
import repository.EmployeeDao;
import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 *
 */
public class GetEmployeeByIdCommand implements Command<Employee> {

    private final EmployeeDao dao;
    private final int id;

    public GetEmployeeByIdCommand(int id) {
        this(new EmployeeDao(), id);
    }

    public GetEmployeeByIdCommand(EmployeeDao dao, int id) {
        this.dao = dao;
        this.id = id;
    }

    @Override
    public Employee execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara > 0");
        }

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();
        try {
            Employee e = dao.getById(id);

            if (e == null) {
                throw new ServiceException("Ingen employee med id " + id);
            }
            return e;
        } catch (RuntimeException e) {
            throw new ServiceException("Fel vid hämtning av employee: " + e.getMessage());
        } finally {
            db.close();
        }
    }
}
