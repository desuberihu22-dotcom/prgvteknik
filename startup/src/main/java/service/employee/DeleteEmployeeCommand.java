package service.employee;

import domain.Employee;
import service.BaseCommand;
import service.ServiceException;

/**
 *
 * @author Desbele Berihu
 */

public class DeleteEmployeeCommand extends BaseCommand<Employee> {

    private final int id;

    public DeleteEmployeeCommand(int id) {
        this.id = id;
    }

    @Override
    public Employee execute() {

        if (id <= 0) {
            throw new IllegalArgumentException("Id måste vara större än 0");
        }

        try {

            Employee deleted = daoFactory.getEmployeeDao().delete(id);

            if (deleted == null) {
                throw new ServiceException("Ingen employee med id " + id + " kunde tas bort");
            }

            return deleted;

        } catch (RuntimeException e) {

            throw new ServiceException(
                    "Kunde inte ta bort employee med id " + id + ": " + e.getMessage()
            );
        }
    }
}
