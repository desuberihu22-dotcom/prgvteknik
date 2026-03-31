package service.employee;

import domain.Employee;
import repository.DaoException;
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
            return daoFactory.getEmployeeDao()
                    .getById(id)
                    .orElseThrow(()
                            -> new ServiceException("Ingen employee med id " + id));

        } catch (ServiceException e) {
            throw e;

        } catch (DaoException e) {
            throw new ServiceException("Fel vid hämtning av employee med id " + id, e);
        }
    }
}
