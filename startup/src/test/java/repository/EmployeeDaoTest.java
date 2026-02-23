package repository;

import db.DbConnectionManager;
import domain.Employee;

import org.junit.jupiter.api.Test;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tester för EmployeeDao. Klassen testar CRUD-metoderna genom att använda en
 * mockad DbConnectionManager. Syftet är att verifiera att EmployeeDao fungerar
 * korrekt utan riktig databas.
 *
 * @author Desbele Berihu  
 */
public class EmployeeDaoTest {

    @Test
    void findAll_whenTwoRows_returnsListWithTwoEmployees() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        ResultSet rsMock = mock(ResultSet.class);

        String sql = "SELECT id, first_name, last_name, birth_year FROM lab_people";

        when(dbMock.excecuteQuery(sql)).thenReturn(rsMock);

        when(rsMock.next()).thenReturn(true, true, false);
        when(rsMock.getInt("id")).thenReturn(1, 2);
        when(rsMock.getString("first_name")).thenReturn("Kalle", "Ada");
        when(rsMock.getString("last_name")).thenReturn("Karlsson", "Lovelace");
        when(rsMock.getInt("birth_year")).thenReturn(1980, 1995);

        EmployeeDao dao = new EmployeeDao(dbMock);

        List<Employee> result = dao.findAll();

        assertEquals(2, result.size());
        assertEquals("Kalle", result.get(0).getFirstName());
        assertEquals("Ada", result.get(1).getFirstName());

        verify(dbMock, times(1)).excecuteQuery(sql);
        verify(dbMock, times(1)).close();
    }

    @Test
    void getById_whenRowExists_returnsEmployee() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);
        ResultSet rsMock = mock(ResultSet.class);

        String sql = "SELECT id, first_name, last_name, birth_year FROM lab_people WHERE id = ?";

        when(dbMock.prepareStatement(sql)).thenReturn(psMock);
        when(psMock.executeQuery()).thenReturn(rsMock);

        when(rsMock.next()).thenReturn(true);
        when(rsMock.getInt("id")).thenReturn(7);
        when(rsMock.getString("first_name")).thenReturn("Ada ");
        when(rsMock.getString("last_name")).thenReturn("Lovelace ");
        when(rsMock.getInt("birth_year")).thenReturn(1995);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Employee result = dao.getById(7);

        assertNotNull(result);
        assertEquals(7, result.getId());
        assertEquals("Ada", result.getFirstName());

        verify(psMock, times(1)).setInt(1, 7);
        verify(psMock, times(1)).executeQuery();
        verify(dbMock, times(1)).close();
    }

    @Test
    void getById_whenNoRow_returnsNull() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);
        ResultSet rsMock = mock(ResultSet.class);

        String sql = "SELECT id, first_name, last_name, birth_year FROM lab_people WHERE id = ?";

        when(dbMock.prepareStatement(sql)).thenReturn(psMock);
        when(psMock.executeQuery()).thenReturn(rsMock);
        when(rsMock.next()).thenReturn(false);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Employee result = dao.getById(99);

        assertNull(result);

        verify(psMock, times(1)).setInt(1, 99);
        verify(dbMock, times(1)).close();
    }

    @Test
    void save_whenIdZero_callsInsert() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);
        ResultSet keysMock = mock(ResultSet.class);

        String sql = "INSERT INTO lab_people (first_name, last_name, birth_year) VALUES (?, ?, ?)";

        when(dbMock.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)).thenReturn(psMock);
        when(psMock.getGeneratedKeys()).thenReturn(keysMock);

        when(keysMock.next()).thenReturn(true);
        when(keysMock.getInt(1)).thenReturn(100);

        Employee input = new Employee(0, "Kalle", "Karlsson", 1980);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Employee result = dao.save(input);

        assertEquals(100, result.getId());

        verify(psMock, times(1)).executeUpdate();
    }

    @Test
    void save_whenIdNotZero_callsUpdate() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);

        String sql = "UPDATE lab_people SET first_name = ?, last_name = ?, birth_year = ? WHERE id = ?";

        when(dbMock.prepareStatement(sql)).thenReturn(psMock);
        when(psMock.executeUpdate()).thenReturn(1);

        Employee input = new Employee(10, "A", "B", 2000);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Employee result = dao.save(input);

        assertEquals(10, result.getId());

        verify(psMock, times(1)).executeUpdate();
        verify(dbMock, times(1)).close();
    }

    @Test
    void delete_whenEmployeeExists_returnsDeletedEmployee() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);

        PreparedStatement psSelectMock = mock(PreparedStatement.class);
        ResultSet rsMock = mock(ResultSet.class);

        String sqlSelect = "SELECT id, first_name, last_name, birth_year FROM lab_people WHERE id = ?";
        when(dbMock.prepareStatement(sqlSelect)).thenReturn(psSelectMock);
        when(psSelectMock.executeQuery()).thenReturn(rsMock);

        when(rsMock.next()).thenReturn(true);
        when(rsMock.getInt("id")).thenReturn(5);
        when(rsMock.getString("first_name")).thenReturn("Del");
        when(rsMock.getString("last_name")).thenReturn("Me");
        when(rsMock.getInt("birth_year")).thenReturn(1999);

        PreparedStatement psDeleteMock = mock(PreparedStatement.class);
        String sqlDelete = "DELETE FROM lab_people WHERE id = ?";
        when(dbMock.prepareStatement(sqlDelete)).thenReturn(psDeleteMock);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Employee deleted = dao.delete(5);

        assertNotNull(deleted);
        assertEquals(5, deleted.getId());
    }
}
