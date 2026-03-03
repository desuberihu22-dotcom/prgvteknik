package service.employee;

import db.DbConnectionManager;
import domain.Employee;
//import java.sql.SQLException;
import java.util.List;
import repository.EmployeeDao;
import service.Command;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 *
 */
public class ListAllEmployeeCommand implements Command<List<Employee>> {

    private final EmployeeDao dao;

    public ListAllEmployeeCommand() {
        this(new EmployeeDao());
    }

    public ListAllEmployeeCommand(EmployeeDao dao) {
        this.dao = dao;
    }

    @Override
    public List<Employee> execute() {
        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();
        try {
            return dao.findAll();

        } catch (RuntimeException e) {
            throw new ServiceException("Kunde inte hämta alla anställda: " + e.getLocalizedMessage());
        } finally {
            db.close();
        }

    }

}
