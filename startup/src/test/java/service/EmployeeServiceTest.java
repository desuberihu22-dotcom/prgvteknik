/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package service;

import domain.Employee;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import repository.EmployeeDao;

/**
 *
 * @author 46763
 */
public class EmployeeServiceTest {

    public EmployeeServiceTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
    }

    @BeforeEach
    public void setUp() {
    }

    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of findAll method, of class EmployeeService.
     */
    @Test
    public void testFindAllEmployee() {
        System.out.println("findAllEmployee");
        EmployeeDao EmployeeDaoMock = mock(EmployeeDao.class);
        when(EmployeeDaoMock.findAll()).thenReturn(List.of(
                new Employee(1, "kalle", "karlsson", 2001),
                new Employee(3, "Sofia", "Andersson", 1989)));

        EmployeeService instance = new EmployeeService(EmployeeDaoMock);
        List<Employee> expResult = new EmployeeService().findAll();
        List<Employee> result = instance.findAll();
        assertTrue(result instanceof List<Employee>);
        assertTrue(result.size() == 2);
//        assertTrue(result.equals(this));

//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
    }

    /**
     * Test of getById method, of class EmployeeService.
     */
//    @Test
    public void testGetById() {
        System.out.println("getById");
        int id = 0;
        EmployeeService instance = new EmployeeService();
        Employee expResult = null;
        Employee result = instance.getById(id);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
}
/**
 * Test of save method, of class EmployeeService.
 */
//    @Test
//    public void testSave() {
//        System.out.println("save");
//        Employee employee = null;
//        EmployeeService instance = new EmployeeService();
//        Employee expResult = null;
//        Employee result = instance.save(employee);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//    /**
//     * Test of delete method, of class EmployeeService.
//     */
//    @Test
//    public void testDelete() {
//        System.out.println("delete");
//        int id = 0;
//        EmployeeService instance = new EmployeeService();
//        Employee expResult = null;
//        Employee result = instance.delete(id);
//        assertEquals(expResult, result);
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }
//
//}
