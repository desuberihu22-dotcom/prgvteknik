package repository;

import db.DbConnectionManager;
import domain.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeDao sköter alla databasanrop för Employee-objekt. Den kan hämta,
 * spara, uppdatera och ta bort anställda i tabellen lab_people, samt slå upp en
 * anställd via kort-id.
 *
 * @author Desbele Berihu
 */
public class EmployeeDao implements Dao<Employee> {

    private final DbConnectionManager dbConnectionManager;
    private final String tableName = "lab_people";

    public EmployeeDao() {
        this(DbConnectionManager.getInstance());
    }

    public EmployeeDao(DbConnectionManager dbConnectionManager) {
        this.dbConnectionManager = dbConnectionManager;
    }

    @Override
    public List<Employee> findAll() {
        List<Employee> list = new ArrayList<>();

        String sql = "SELECT id, first_name, last_name, birth_year, card_id FROM " + tableName;

        try {
            ResultSet resultSet = dbConnectionManager.excecuteQuery(sql);

            while (resultSet.next()) {
                Employee e = new Employee(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name").trim(),
                        resultSet.getString("last_name").trim(),
                        resultSet.getInt("birth_year"),
                        resultSet.getInt("card_id")
                );
                list.add(e);
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Employee getById(int id) {

        String sql = "SELECT id, first_name, last_name, birth_year, card_id FROM "
                + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("first_name").trim(),
                        rs.getString("last_name").trim(),
                        rs.getInt("birth_year"),
                        rs.getInt("card_id")
                );
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Employee save(Employee employee) {
        if (employee.getId() == 0) {
            return insert(employee);
        } else {
            return update(employee);
        }
    }

    private Employee insert(Employee employee) {

        String sql = "INSERT INTO " + tableName
                + " (first_name, last_name, birth_year, card_id) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setInt(3, employee.getBirthYear());
            ps.setInt(4, employee.getCardId());

            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                return new Employee(
                        keys.getInt(1),
                        employee.getFirstName(),
                        employee.getLastName(),
                        employee.getBirthYear(),
                        employee.getCardId()
                );
            }

            return employee;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Employee update(Employee employee) {

        String sql = "UPDATE " + tableName
                + " SET first_name = ?, last_name = ?, birth_year = ?, card_id = ? WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setInt(3, employee.getBirthYear());
            ps.setInt(4, employee.getCardId());
            ps.setInt(5, employee.getId());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected < 1) {
                throw new IllegalArgumentException("Ingen employee med id " + employee.getId() + " kunde uppdateras");
            }

            return employee;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Employee delete(int id) {
        Employee toDelete = getById(id);
        if (toDelete == null) {
            return null;
        }

        String sql = "DELETE FROM " + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            return toDelete;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Hämtar en employee baserat på cardId (används i
     * CreateNewCleaningCommand).
     */
    public Employee getByCardId(int cardId) {
        String sql = "SELECT id, first_name, last_name, birth_year, card_id FROM "
                + tableName + " WHERE card_id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, cardId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("first_name").trim(),
                        rs.getString("last_name").trim(),
                        rs.getInt("birth_year"),
                        rs.getInt("card_id")
                );
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
