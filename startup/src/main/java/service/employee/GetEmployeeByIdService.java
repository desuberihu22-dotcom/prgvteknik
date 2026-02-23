package service.employee;

import domain.Employee;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 *
 */
public class GetEmployeeByIdService {

    private final EmployeeDao dao;
    private final int id;

    public GetEmployeeByIdService(int id) {
        this(new EmployeeDao(), id);
    }

    public GetEmployeeByIdService(EmployeeDao dao, int id) {
        this.dao = dao;
        this.id = id;
    }

    public Employee execute() {
        return dao.getById(id);
    }
}
