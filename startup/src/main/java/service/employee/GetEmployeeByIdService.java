package service.employee;

import domain.Employee;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Beihu
 */

public class GetEmployeeByIdService {
    private int id;
    
    public GetEmployeeByIdService( int id){
        this.id= id;
    }
    public Employee execute(){
        return  new EmployeeDao().getById(id);
    }
    
}
