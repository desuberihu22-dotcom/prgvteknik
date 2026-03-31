package repository;

import db.DbConnectionManager;
import domain.Room;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Denna klass hanterar databasen för Room.
 *
 * Här finns metoder för att hämta, spara, uppdatera och ta bort rooms.
 *
 * @author Desbele Berihu
 */
public class RoomDao extends BaseDao<Room> {

    private final String tableName = "lab_room";

    public RoomDao() {
        super();
    }

    public RoomDao(DbConnectionManager dbConnectionManager) {
        super(dbConnectionManager);
    }

    @Override
    protected String getFindAllSql() {
        return "SELECT id, room_name, area, room_temperature, reader_id FROM " + tableName;
    }

    @Override
    protected String getSelectByIdSql() {
        return "SELECT id, room_name, area, room_temperature, reader_id FROM " + tableName + " WHERE id = ?";
    }

    @Override
    protected String getInsertSql() {
        return "INSERT INTO " + tableName + " (room_name, area, room_temperature, reader_id) VALUES (?, ?, ?, ?)";
    }

    @Override
    protected String getUpdateSql() {
        return "UPDATE " + tableName + " SET room_name = ?, area = ?, room_temperature = ?, reader_id = ? WHERE id = ?";
    }

    @Override
    protected String getDeleteSql() {
        return "DELETE FROM " + tableName + " WHERE id = ?";
    }

    @Override
    protected Room mapRow(ResultSet rs) throws SQLException {
        return new Room(
                rs.getInt("id"),
                rs.getString("room_name").trim(),
                rs.getInt("area"),
                rs.getDouble("room_temperature"),
                rs.getInt("reader_id")
        );
    }

    @Override
    protected void setInsertParameters(PreparedStatement ps, Room room) throws SQLException {
        ps.setString(1, room.getRoomName());
        ps.setInt(2, room.getArea());
        ps.setDouble(3, room.getRoomTemperature());
        ps.setInt(4, room.getReaderId());
    }

    @Override
    protected void setUpdateParameters(PreparedStatement ps, Room room) throws SQLException {
        ps.setString(1, room.getRoomName());
        ps.setInt(2, room.getArea());
        ps.setDouble(3, room.getRoomTemperature());
        ps.setInt(4, room.getReaderId());
        ps.setInt(5, room.getId());
    }

    @Override
    protected Room createWithGeneratedId(int id, Room room) {
        return new Room(
                id,
                room.getRoomName(),
                room.getArea(),
                room.getRoomTemperature(),
                room.getReaderId()
        );
    }

    @Override
    protected int getId(Room room) {
        return room.getId();
    }

    @Override
    protected String getFindAllErrorMessage() {
        return "Kunde inte hämta alla rooms";
    }

    @Override
    protected String getGetByIdErrorMessage(int id) {
        return "Kunde inte hämta room med id " + id;
    }

    @Override
    protected String getInsertErrorMessage() {
        return "Kunde inte spara room";
    }

    @Override
    protected String getUpdateErrorMessage(int id) {
        return "Kunde inte uppdatera room med id " + id;
    }

    @Override
    protected String getDeleteErrorMessage(int id) {
        return "Kunde inte ta bort room med id " + id;
    }

    @Override
    protected String getUpdateFailMessage(int id) {
        return "Inget room med id " + id + " kunde uppdateras";
    }

    public Room getByReaderId(int readerId) {
        String sql = "SELECT id, room_name, area, room_temperature, reader_id FROM "
                + tableName + " WHERE reader_id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, readerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

            return null;

        } catch (SQLException e) {
            throw new DaoException("Kunde inte hämta room med readerId " + readerId, e);
        }
    }
}
