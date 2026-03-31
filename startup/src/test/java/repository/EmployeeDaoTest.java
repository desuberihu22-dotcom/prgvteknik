package repository;

import db.DbConnectionManager;
import domain.Employee;
import org.junit.jupiter.api.Test;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.eq;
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

        String sql = "SELECT id, first_name, last_name, birth_year, card_id FROM lab_people";

        when(dbMock.excecuteQuery(sql)).thenReturn(rsMock);

        when(rsMock.next()).thenReturn(true, true, false);
        when(rsMock.getInt("id")).thenReturn(1, 2);
        when(rsMock.getString("first_name")).thenReturn("Kalle", "Ada");
        when(rsMock.getString("last_name")).thenReturn("Karlsson", "Lovelace");
        when(rsMock.getInt("birth_year")).thenReturn(1980, 1995);
        when(rsMock.getInt("card_id")).thenReturn(111, 222);

        EmployeeDao dao = new EmployeeDao(dbMock);

        List<Employee> result = dao.findAll();

        assertEquals(2, result.size());
        assertEquals("Kalle", result.get(0).getFirstName());
        assertEquals("Ada", result.get(1).getFirstName());
        assertEquals(111, result.get(0).getCardId());
        assertEquals(222, result.get(1).getCardId());

        verify(dbMock, times(1)).excecuteQuery(sql);
    }

    @Test
    void getById_whenRowExists_returnsEmployee() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);
        ResultSet rsMock = mock(ResultSet.class);

        String sql = "SELECT id, first_name, last_name, birth_year, card_id FROM lab_people WHERE id = ?";

        when(dbMock.prepareStatement(sql)).thenReturn(psMock);
        when(psMock.executeQuery()).thenReturn(rsMock);

        when(rsMock.next()).thenReturn(true);
        when(rsMock.getInt("id")).thenReturn(7);
        when(rsMock.getString("first_name")).thenReturn("Ada ");
        when(rsMock.getString("last_name")).thenReturn("Lovelace ");
        when(rsMock.getInt("birth_year")).thenReturn(1995);
        when(rsMock.getInt("card_id")).thenReturn(999);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Optional<Employee> result = dao.getById(7);

        assertTrue(result.isPresent());
        assertEquals(7, result.get().getId());
        assertEquals("Ada", result.get().getFirstName());
        assertEquals("Lovelace", result.get().getLastName());
        assertEquals(999, result.get().getCardId());

        verify(psMock, times(1)).setInt(1, 7);
        verify(psMock, times(1)).executeQuery();
    }

    @Test
    void getById_whenNoRow_returnsEmptyOptional() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);
        ResultSet rsMock = mock(ResultSet.class);

        String sql = "SELECT id, first_name, last_name, birth_year, card_id FROM lab_people WHERE id = ?";

        when(dbMock.prepareStatement(sql)).thenReturn(psMock);
        when(psMock.executeQuery()).thenReturn(rsMock);
        when(rsMock.next()).thenReturn(false);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Optional<Employee> result = dao.getById(99);

        assertTrue(result.isEmpty());

        verify(psMock, times(1)).setInt(1, 99);
        verify(psMock, times(1)).executeQuery();
    }

    @Test
    void save_whenIdZero_callsInsert() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);
        ResultSet keysMock = mock(ResultSet.class);

        String sql = "INSERT INTO lab_people (first_name, last_name, birth_year, card_id) VALUES (?, ?, ?, ?)";

        when(dbMock.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)).thenReturn(psMock);
        when(psMock.getGeneratedKeys()).thenReturn(keysMock);

        when(keysMock.next()).thenReturn(true);
        when(keysMock.getInt(1)).thenReturn(100);

        Employee input = new Employee(0, "Kalle", "Karlsson", 1980);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Employee result = dao.save(input);

        assertEquals(100, result.getId());

        verify(psMock, times(1)).setString(1, "Kalle");
        verify(psMock, times(1)).setString(2, "Karlsson");
        verify(psMock, times(1)).setInt(3, 1980);
        verify(psMock, times(1)).setInt(eq(4), anyInt());
        verify(psMock, times(1)).executeUpdate();
        verify(psMock, times(1)).getGeneratedKeys();
    }

    @Test
    void save_whenIdNotZero_callsUpdate() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);
        PreparedStatement psMock = mock(PreparedStatement.class);

        String sql = "UPDATE lab_people SET first_name = ?, last_name = ?, birth_year = ?, card_id = ? WHERE id = ?";

        when(dbMock.prepareStatement(sql)).thenReturn(psMock);
        when(psMock.executeUpdate()).thenReturn(1);

        Employee input = new Employee(10, "A", "B", 2000);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Employee result = dao.save(input);

        assertEquals(10, result.getId());

        verify(psMock, times(1)).setString(1, "A");
        verify(psMock, times(1)).setString(2, "B");
        verify(psMock, times(1)).setInt(3, 2000);
        verify(psMock, times(1)).setInt(eq(4), anyInt());
        verify(psMock, times(1)).setInt(5, 10);
        verify(psMock, times(1)).executeUpdate();
    }

    @Test
    void delete_whenEmployeeExists_returnsDeletedEmployee() throws SQLException {

        DbConnectionManager dbMock = mock(DbConnectionManager.class);

        PreparedStatement psSelectMock = mock(PreparedStatement.class);
        ResultSet rsMock = mock(ResultSet.class);

        String sqlSelect = "SELECT id, first_name, last_name, birth_year, card_id FROM lab_people WHERE id = ?";
        when(dbMock.prepareStatement(sqlSelect)).thenReturn(psSelectMock);
        when(psSelectMock.executeQuery()).thenReturn(rsMock);

        when(rsMock.next()).thenReturn(true);
        when(rsMock.getInt("id")).thenReturn(5);
        when(rsMock.getString("first_name")).thenReturn("Del");
        when(rsMock.getString("last_name")).thenReturn("Me");
        when(rsMock.getInt("birth_year")).thenReturn(1999);
        when(rsMock.getInt("card_id")).thenReturn(777);

        PreparedStatement psDeleteMock = mock(PreparedStatement.class);
        String sqlDelete = "DELETE FROM lab_people WHERE id = ?";
        when(dbMock.prepareStatement(sqlDelete)).thenReturn(psDeleteMock);
        when(psDeleteMock.executeUpdate()).thenReturn(1);

        EmployeeDao dao = new EmployeeDao(dbMock);

        Optional<Employee> deleted = dao.delete(5);

        assertTrue(deleted.isPresent());
        assertEquals(5, deleted.get().getId());
        assertEquals("Del", deleted.get().getFirstName());
        assertEquals(777, deleted.get().getCardId());

        verify(psSelectMock, times(1)).setInt(1, 5);
        verify(psSelectMock, times(1)).executeQuery();
        verify(psDeleteMock, times(1)).setInt(1, 5);
        verify(psDeleteMock, times(1)).executeUpdate();
    }
}
