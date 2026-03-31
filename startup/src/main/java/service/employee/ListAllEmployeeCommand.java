package service.employee;

import domain.Employee;
import java.util.List;
import repository.DaoException;
import service.BaseCommand;
import service.ServiceException;
import service.logging.Logger;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllEmployeeCommand extends BaseCommand<List<Employee>> {

    @Override
    public List<Employee> execute() {

        try {
            return daoFactory.getEmployeeDao().findAll();

        } catch (DaoException e) {
            throw new ServiceException("Kunde inte lista employees", e);
        }
    }
}
