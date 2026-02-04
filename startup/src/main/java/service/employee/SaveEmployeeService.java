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
public class SaveEmployeeService {

    private Employee employee;

    public SaveEmployeeService(Employee employee) {
        this.employee = employee;
    }

    public Employee execute() {
        return new EmployeeDao().save(employee);
    }
}
