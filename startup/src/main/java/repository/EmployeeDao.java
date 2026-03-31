package repository;

import db.DbConnectionManager;
import domain.Employee;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Denna klass hanterar databasen för Employee.
 *
 * Här finns metoder för att hämta, spara, uppdatera och ta bort employees.
 *
 * @author Desbele Berihu
 */
public class EmployeeDao extends BaseDao<Employee> {

    private final String tableName = "lab_people";

    public EmployeeDao() {
        super();
    }

    public EmployeeDao(DbConnectionManager dbConnectionManager) {
        super(dbConnectionManager);
    }

    @Override
    protected String getFindAllSql() {
        return "SELECT id, first_name, last_name, birth_year, card_id FROM " + tableName;
    }

    @Override

    protected String getSelectByIdSql() {
        return "SELECT id, first_name, last_name, birth_year, card_id FROM " + tableName + " WHERE id = ?";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO " + tableName + " (first_name, last_name, birth_year, card_id) VALUES (?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE " + tableName + " SET first_name = ?, last_name = ?, birth_year = ?, card_id = ? WHERE id = ?";
    }

    @Override
    protected String getDeleteSql() {
        return "DELETE FROM " + tableName + " WHERE id = ?";
    }

    @Override
    /**
     * mapRow gör om en databasrad till ett Employee objekt. Det är här
     * kopplingen mellan tabellen och domänobjektet sker.
     */
    protected Employee mapRow(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("id"),
                rs.getString("first_name").trim(),
                rs.getString("last_name").trim(),
                rs.getInt("birth_year"),
                rs.getInt("card_id")
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Employee employee) throws SQLException {
        ps.setString(1, employee.getFirstName());
        ps.setString(2, employee.getLastName());
        ps.setInt(3, employee.getBirthYear());
        ps.setInt(4, employee.getCardId());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Employee employee) throws SQLException {
        ps.setString(1, employee.getFirstName());
        ps.setString(2, employee.getLastName());
        ps.setInt(3, employee.getBirthYear());
        ps.setInt(4, employee.getCardId());
        ps.setInt(5, employee.getId());
    }

    @Override
    protected Employee createWithGeneratedId(int id, Employee employee) {
        return new Employee(
                id,
                employee.getFirstName(),
                employee.getLastName(),
                employee.getBirthYear(),
                employee.getCardId()
        );
    }

    @Override
    protected int getId(Employee employee) {
        return employee.getId();
    }

    @Override
    protected String getFindAllErrorMessage() {
        return "Kunde inte hämta alla employees";
    }

    @Override
    protected String getGetByIdErrorMessage(int id) {
        return "Kunde inte hämta employee med id " + id;
    }

    @Override
    protected String getInsertErrorMessage() {
        return "Kunde inte spara employee";
    }

    @Override
    protected String getUpdateErrorMessage(int id) {
        return "Kunde inte uppdatera employee med id " + id;
    }

    @Override
    protected String getDeleteErrorMessage(int id) {
        return "Kunde inte ta bort employee med id " + id;
    }

    @Override
    protected String getUpdateFailMessage(int id) {
        return "Ingen employee med id " + id + " kunde uppdateras";
    }

    public Employee getByCardId(int cardId) {
        String sql = "SELECT id, first_name, last_name, birth_year, card_id FROM "
                + tableName + " WHERE card_id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, cardId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

            return null;

        } catch (SQLException e) {
            throw new DaoException("Kunde inte hämta employee med cardId " + cardId, e);
        }
    }
}
