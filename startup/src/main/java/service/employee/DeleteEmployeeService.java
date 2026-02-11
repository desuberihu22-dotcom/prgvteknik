package service.employee;

import domain.Employee;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 */
public class DeleteEmployeeService {

    private int id;
    
    public DeleteEmployeeService(int id) {
        this.id = id;
    }

    public Employee execute() {
        return new EmployeeDao().delete(id);
    }
    
}
