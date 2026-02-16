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



//public class DeleteEmployeeService {
//
//    private EmployeeDao employeeDao;
//    private int id;
//
//    public DeleteEmployeeService(EmployeeDao employeeDao, int id) {
//        this.employeeDao = employeeDao;
//        this.id = id;
//    }
//
//    public DeleteEmployeeService(int id) {
//        this.employeeDao = new EmployeeDao();
//        this.id = id;
//    }
//
//    public Employee execute() {
//        return employeeDao.delete(id);
//    }
//
//}