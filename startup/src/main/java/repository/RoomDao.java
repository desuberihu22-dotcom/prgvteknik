/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import db.DbConnectionManager;
import domain.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Desbele Berihu
 */
public class RoomDao implements Dao<Room> {

    DbConnectionManager dbConnectionManager = null;
    String tableName = "lab_room";

    public RoomDao() {
        dbConnectionManager = DbConnectionManager.getInstance();
    }

    /**
     * Hämtar alla rooms från tabellen lab_room.
     *
     * @return
     */
    @Override
    public List<Room> findAll() {

        List<Room> list = new ArrayList<>();

        String sql = "SELECT id, room_name, area, employee_id FROM " + tableName;

        try {
            ResultSet rs = dbConnectionManager.excecuteQuery(sql);

            while (rs.next()) {
                Room room = new Room(
                        rs.getInt("id"),
                        rs.getString("room_name").trim(),
                        rs.getInt("area"),
                        rs.getInt("employee_id")
                );
                list.add(room);
            }

            dbConnectionManager.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Hämtar ett rum baserat på id.
     *
     * @param id
     * @return
     *
     */
    @Override
    public Room getById(int id) {

        String sql = "SELECT id, room_name, area, employee_id FROM "
                + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Room room = new Room(
                        rs.getInt("id"),
                        rs.getString("room_name").trim(),
                        rs.getInt("area"),
                        rs.getInt("employee_id")
                );
                dbConnectionManager.close();
                return room;
            }

            dbConnectionManager.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    /**
     * Sparar ett rum i databasen. Om rummet inte har id (0) skapas en ny rad.
     * Om rummet har id uppdateras befintlig rad.
     *
     * @param Room
     * @return Room
     *
     */
    @Override
    public Room save(Room room) {
        if (room.getId() == 0) {
            return insert(room);
        } else {
            return update(room);
        }
    }

    /**
     * Lägger in ett nytt rum i databasen (INSERT).
     */
    private Room insert(Room room) {

        String sql = "INSERT INTO " + tableName
                + " (room_name, area, employee_id) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps
                    = dbConnectionManager.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, room.getRoomName());
            ps.setInt(2, room.getArea());
            ps.setInt(3, room.getEmployeeId());

            ps.executeUpdate();

            // hämta genererat id
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                return new Room(keys.getInt(1), room.getRoomName(), room.getArea(), room.getEmployeeId());

            }

            dbConnectionManager.close();
            return room;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Uppdaterar ett befintligt rum (UPDATE).
     */
    private Room update(Room room) {

        String sql = "UPDATE " + tableName
                + " SET room_name = ?, area = ?, employee_id = ?"
                + " WHERE id = ?";

        try {
            PreparedStatement ps
                    = dbConnectionManager.prepareStatement(sql);

            ps.setString(1, room.getRoomName());
            ps.setInt(2, room.getArea());
            ps.setInt(3, room.getEmployeeId());
            ps.setInt(4, room.getId());

            int raderpåverkade = ps.executeUpdate();
            if (raderpåverkade < 1) {
                throw new IllegalArgumentException("Det hände inget");
            }
            dbConnectionManager.close();
            return room;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Tar bort ett rum baserat på id.
     *
     * Metoden hämtar först rummet från databasen. Om inget rum finns med det
     * angivna id:t returneras null. Om rummet finns tas det bort ur databasen
     * och det borttagna rummet returneras.
     *
     * På så sätt kan den kod som anropar metoden se vilket rum som togs bort,
     * eller att inget rum togs bort alls.
     *
     * @param id id för det rum som ska tas bort
     * @return det borttagna rummet, eller null om inget rum hittades
     */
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

            dbConnectionManager.close();
            return toDelete;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
