package service.employee;

import domain.Employee;
import java.util.List;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */

public class ListAllEmployeeCommand extends BaseCommand<List<Employee>> {

    @Override
    public List<Employee> execute() {
        try {
            return daoFactory.getEmployeeDao().findAll();
        } catch (RuntimeException e) {
            throw new ServiceException("Kunde inte lista employees: " + e.getMessage());
        }
    }
}
