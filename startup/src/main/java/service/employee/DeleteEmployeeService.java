/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
