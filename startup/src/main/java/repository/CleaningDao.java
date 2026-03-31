package repository;

import db.DbConnectionManager;
import domain.Cleaning;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

/**
 * Denna klass hanterar databasen för Cleaning.
 *
 * Här finns SQL för att hämta, spara, uppdatera och ta bort cleaning-objekt.
 *
 * @author Desbele Berihu
 */
public class CleaningDao extends BaseDao<Cleaning> {

    private final String tableName = "lab_cleaning";

    public CleaningDao() {
        super();
    }

    public CleaningDao(DbConnectionManager dbConnectionManager) {
        super(dbConnectionManager);
    }

    @Override
    protected String getFindAllSql() {
        return "SELECT id, employee_id, room_id, cleaning_time FROM " + tableName;
    }

    @Override
    protected String getSelectByIdSql() {
        return "SELECT id, employee_id, room_id, cleaning_time FROM " + tableName + " WHERE id = ?";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO " + tableName + " (employee_id, room_id, cleaning_time) VALUES (?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE " + tableName + " SET employee_id = ?, room_id = ?, cleaning_time = ? WHERE id = ?";
    }

    @Override
    protected String getDeleteSql() {
        return "DELETE FROM " + tableName + " WHERE id = ?";
    }

    @Override
    protected Cleaning mapRow(ResultSet rs) throws SQLException {
        return new Cleaning(
                rs.getInt("id"),
                rs.getInt("employee_id"),
                rs.getInt("room_id"),
                rs.getTimestamp("cleaning_time").toLocalDateTime()
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Cleaning cleaning) throws SQLException {
        ps.setInt(1, cleaning.getEmployeeId());
        ps.setInt(2, cleaning.getRoomId());
        ps.setTimestamp(3, Timestamp.valueOf(cleaning.getCleaningTime()));
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Cleaning cleaning) throws SQLException {
        ps.setInt(1, cleaning.getEmployeeId());
        ps.setInt(2, cleaning.getRoomId());
        ps.setTimestamp(3, Timestamp.valueOf(cleaning.getCleaningTime()));
        ps.setInt(4, cleaning.getId());
    }

    @Override
    protected Cleaning createWithGeneratedId(int id, Cleaning cleaning) {
        return new Cleaning(
                id,
                cleaning.getEmployeeId(),
                cleaning.getRoomId(),
                cleaning.getCleaningTime()
        );
    }

    @Override
    protected int getId(Cleaning cleaning) {
        return cleaning.getId();
    }

    @Override
    protected String getFindAllErrorMessage() {
        return "Kunde inte hämta alla cleanings";
    }

    @Override
    protected String getGetByIdErrorMessage(int id) {
        return "Kunde inte hämta cleaning med id " + id;
    }

    @Override
    protected String getInsertErrorMessage() {
        return "Kunde inte spara cleaning";
    }

    @Override
    protected String getUpdateErrorMessage(int id) {
        return "Kunde inte uppdatera cleaning med id " + id;
    }

    @Override
    protected String getDeleteErrorMessage(int id) {
        return "Kunde inte ta bort cleaning med id " + id;
    }

    @Override
    protected String getUpdateFailMessage(int id) {
        return "Ingen cleaning med id " + id + " kunde uppdateras";
    }
}
