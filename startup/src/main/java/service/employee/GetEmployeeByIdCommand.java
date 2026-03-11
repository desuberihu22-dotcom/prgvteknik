package service.employee;

import domain.Employee;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */

public class GetEmployeeByIdCommand extends BaseCommand<Employee> {

    private final int id;

    public GetEmployeeByIdCommand(int id) {
        this.id = id;
    }

    @Override
    public Employee execute() {
        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara > 0");
        }

        try {
            Employee employee = daoFactory.getEmployeeDao().getById(id);

            if (employee == null) {
                throw new ServiceException("Ingen employee med id " + id);
            }

            return employee;
        } catch (ServiceException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new ServiceException("Fel vid hämtning av employee: " + e.getMessage(), e);
        }
    }
}
