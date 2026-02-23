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
 * @author Desbele Berihu
 */
public class EmployeeServiceTest {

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
    }

}
