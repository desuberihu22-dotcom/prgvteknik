package repository;

import db.DbConnectionManager;
import domain.Cleaning;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * här vi behöver ska DaoException.
 * Dao-klass för Cleaning.
 *
 * Hanterar CRUD mot tabellen lab_cleaning. Anslutning öppnas/stängs i
 * service/command-lagret, inte här.
 *
 * @author Desbele Berihu
 */
public class CleaningDao implements Dao<Cleaning> {

    private final DbConnectionManager db = DbConnectionManager.getInstance();
    private final String tableName = "lab_cleaning";

    @Override
    public Cleaning getById(int id) {
        String sql = "SELECT id, employee_id, room_id, cleaning_time FROM "
                + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = db.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Cleaning(
                        rs.getInt("id"),
                        rs.getInt("employee_id"),
                        rs.getInt("room_id"),
                        rs.getTimestamp("cleaning_time").toLocalDateTime()
                );
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Cleaning> findAll() {
        List<Cleaning> list = new ArrayList<>();

        String sql = "SELECT id, employee_id, room_id, cleaning_time FROM " + tableName;

        try {
            PreparedStatement ps = db.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cleaning c = new Cleaning(
                        rs.getInt("id"),
                        rs.getInt("employee_id"),
                        rs.getInt("room_id"),
                        rs.getTimestamp("cleaning_time").toLocalDateTime()
                );
                list.add(c);
            }

            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Cleaning save(Cleaning cleaning) {
        if (cleaning.getId() == 0) {
            return insert(cleaning);
        } else {
            return update(cleaning);
        }
    }

    private Cleaning insert(Cleaning cleaning) {

        String sql = "INSERT INTO " + tableName
                + " (employee_id, room_id, cleaning_time) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = db.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, cleaning.getEmployeeId());
            ps.setInt(2, cleaning.getRoomId());
            ps.setTimestamp(3, Timestamp.valueOf(cleaning.getCleaningTime()));

            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int generatedId = keys.getInt(1);
                return new Cleaning(
                        generatedId,
                        cleaning.getEmployeeId(),
                        cleaning.getRoomId(),
                        cleaning.getCleaningTime()
                );
            }

            return cleaning;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Cleaning update(Cleaning cleaning) {

        String sql = "UPDATE " + tableName
                + " SET employee_id = ?, room_id = ?, cleaning_time = ? WHERE id = ?";

        try {
            PreparedStatement ps = db.prepareStatement(sql);

            ps.setInt(1, cleaning.getEmployeeId());
            ps.setInt(2, cleaning.getRoomId());
            ps.setTimestamp(3, Timestamp.valueOf(cleaning.getCleaningTime()));
            ps.setInt(4, cleaning.getId());

            int rows = ps.executeUpdate();
            if (rows < 1) {

                throw new IllegalArgumentException(
                        "Ingen cleaning med id " + cleaning.getId() + " kunde uppdateras");
            }

            return cleaning;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Tar bort en cleaning-rad och returnerar det borttagna objektet.
     * Returnerar null om inget fanns att ta bort.
     */
    @Override
    public Cleaning delete(int id) {

        Cleaning toDelete = getById(id);
        if (toDelete == null) {
            return null;
        }

        String sql = "DELETE FROM " + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = db.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            return toDelete;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
