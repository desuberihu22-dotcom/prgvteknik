/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service.employee;

import domain.Employee;
import java.util.List;
import repository.EmployeeDao;

/**
 *
 * @author Desbele Berihu
 */
public class ListAllEmployeeService {

    public List<Employee> execute() {
        return new EmployeeDao().findAll();
    }

}
