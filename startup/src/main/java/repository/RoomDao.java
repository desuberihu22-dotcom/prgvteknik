package repository;

import db.DbConnectionManager;
import domain.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Dao-klass för Room.
 *
 * @author Desbele Berihu
 */
public class RoomDao implements Dao<Room> {

    private final DbConnectionManager dbConnectionManager;
    private final String tableName = "lab_room";

    public RoomDao() {
        this(DbConnectionManager.getInstance());
    }

    public RoomDao(DbConnectionManager dbConnectionManager) {
        this.dbConnectionManager = dbConnectionManager;
    }

    @Override
    public List<Room> findAll() {
        List<Room> list = new ArrayList<>();

        String sql = "SELECT id, room_name, area, room_temperature, reader_id FROM " + tableName;

        try {
            ResultSet rs = dbConnectionManager.excecuteQuery(sql);

            while (rs.next()) {
                Room room = new Room(
                        rs.getInt("id"),
                        rs.getString("room_name").trim(),
                        rs.getInt("area"),
                        rs.getDouble("room_temperature"),
                        rs.getInt("reader_id")
                );
                list.add(room);
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Room getById(int id) {

        String sql = "SELECT id, room_name, area, room_temperature, reader_id FROM "
                + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Room(
                        rs.getInt("id"),
                        rs.getString("room_name").trim(),
                        rs.getInt("area"),
                        rs.getDouble("room_temperature"),
                        rs.getInt("reader_id")
                );
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Room save(Room room) {
        if (room.getId() == 0) {
            return insert(room);
        } else {
            return update(room);
        }
    }

    private Room insert(Room room) {

        String sql = "INSERT INTO " + tableName
                + " (room_name, area, room_temperature, reader_id) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, room.getRoomName());
            ps.setInt(2, room.getArea());
            ps.setDouble(3, room.getRoomTemperature());
            ps.setInt(4, room.getReaderId());

            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                return new Room(
                        keys.getInt(1),
                        room.getRoomName(),
                        room.getArea(),
                        room.getRoomTemperature(),
                        room.getReaderId()
                );
            }

            return room;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Room update(Room room) {

        String sql = "UPDATE " + tableName
                + " SET room_name = ?, area = ?, room_temperature = ?, reader_id = ? WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);

            ps.setString(1, room.getRoomName());
            ps.setInt(2, room.getArea());
            ps.setDouble(3, room.getRoomTemperature());
            ps.setInt(4, room.getReaderId());
            ps.setInt(5, room.getId());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected < 1) {
                throw new IllegalArgumentException("Inget room med id " + room.getId() + " kunde uppdateras");
            }

            return room;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Room delete(int id) {
        Room toDelete = getById(id);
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
     * Hämta room baserat på readerId (används när man "blippar" i CreateNewCleaningCommand).
     */
    public Room getByReaderId(int readerId) {

        String sql = "SELECT id, room_name, area, room_temperature, reader_id FROM "
                + tableName + " WHERE reader_id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, readerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Room(
                        rs.getInt("id"),
                        rs.getString("room_name").trim(),
                        rs.getInt("area"),
                        rs.getDouble("room_temperature"),
                        rs.getInt("reader_id")
                );
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}