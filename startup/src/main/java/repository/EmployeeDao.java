/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository;

import db.DbConnectionManager;
import domain.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Desbele Berihu
 */
public class EmployeeDao {

    DbConnectionManager dbConnectionManager = null;
    String tableName = "lab_people";

    public EmployeeDao() {
        dbConnectionManager = DbConnectionManager.getInstance();
    }

    /**
     * Hämtar alla employees från tabellen lab_people.
     *
     * Här används excecuteQuery eftersom SQL-frågan är fast och inte innehåller
     * någon indata från användaren.
     */
    public List<Employee> findAll() {

        List<Employee> list = new ArrayList<>();

        try {
            ResultSet resultSet = dbConnectionManager.excecuteQuery(
                    "SELECT id, first_name, last_name, birth_year FROM " + tableName
            );

            while (resultSet.next()) {
                // hellre kolumnnamn än index för tydlighet
                Employee e = new Employee(
                        resultSet.getInt("id"),
                        resultSet.getString("first_name").trim(),
                        resultSet.getString("last_name").trim(),
                        resultSet.getInt("birth_year")
                );
                list.add(e);
            }

            dbConnectionManager.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Hämtar en employee på id.
     *
     * PreparedStatement används här eftersom id sätts in i SQL-frågan. Det
     * skyddar mot SQL Injection och är det sätt läraren pratar om.
     */
    public Employee getById(int id) {

        String sql = "SELECT id, first_name, last_name, birth_year FROM "
                + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee e = new Employee(
                        rs.getInt("id"),
                        rs.getString("first_name").trim(),
                        rs.getString("last_name").trim(),
                        rs.getInt("birth_year")
                );
                dbConnectionManager.close();
                return e;
            }

            dbConnectionManager.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Sparar en employee.
     *
     * Har employee id = 0 INSERT (ny rad) Har employee ett id UPDATE (uppdatera
     * befintlig rad)
     */
    public Employee save(Employee employee) {
        if (employee.getId() == 0) {
            return insert(employee);
        } else {
            return update(employee);
        }
    }

    /**
     * INSERT lägger in en ny employee i databasen.
     *
     * PreparedStatement används eftersom data skickas in i SQL frågan.
     */
    private Employee insert(Employee employee) {

        String sql = "INSERT INTO " + tableName
                + " (first_name, last_name, birth_year) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setInt(3, employee.getBirthYear());

            ps.executeUpdate();

            // hämta auto genererat id från databasen
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                return new Employee(keys.getInt(1), employee.getFirstName(), employee.getLastName(), employee.getBirthYear());

            }

            dbConnectionManager.close();
            return employee;

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * UPDATE uppdaterar en befintlig employee.
     *
     * PreparedStatement används eftersom värden sätts in i SQL frågan.
     */
    private Employee update(Employee employee) {

        String sql = "UPDATE " + tableName
                + " SET first_name = ?, last_name = ?, birth_year = ?"
                + " WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);

            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setInt(3, employee.getBirthYear());
            ps.setInt(4, employee.getId());

            int raderpåverkade = ps.executeUpdate();
            if (raderpåverkade < 1) {
                System.err.println("Det hänt inget");

                return null;
            }

            dbConnectionManager.close();
            return employee;

        } catch (SQLException e) {
            return null;
        }
    }

    /**
     * DELETE tar bort en employee på id.
     *
     * PreparedStatement används eftersom id sätts in som parameter i SQL
     * frågan. Metoden returnerar ett boolean-värde i stället för ett
     * Employee-objekt eftersom objektet inte längre finns kvar efter att det
     * har tagits bort ur databasen. Returnvärdet används därför för att visa om
     * borttagningen lyckades eller inte.
     *
     * @param id
     * @return true om en rad togs bort, annars false.
     */
    public boolean delete(int id) {

        String sql = "DELETE FROM " + tableName + " WHERE id = ?";

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            dbConnectionManager.close();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
