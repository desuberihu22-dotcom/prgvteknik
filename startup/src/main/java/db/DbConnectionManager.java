package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DbConnectionManager is a Singleton object that manages the connection to the
 * database. All transactions between DAO and the DB is performed by this
 * object. DAO doesn't know anything about 'Connections', 'Transaction' or other
 * DB specific techniques, this is totally managed by this class. Only SQL
 * strings, by query or PreparedStatements, and returned ResultSet is exposed to
 * DAO
 * <br><strong>Note:</strong> This connects to a database running on localhost
 * or a remote server. You also need to download suitable JDBC driver from
 * suitable organization matching the actual database-flawor. For other DB or
 * different locations of the DB, please change connection String accordingly.
 *
 * @author awi (Åke Wallin)
 * @version 2018-10-18, 2026-01-19
 */
public class DbConnectionManager {

    private static final String DB_NAME = "26desbele"; // Change value to your database
    private static final String USER = "26desbele"; // Change value to your user
    private static final String PASSWORD = "desbelepwd!"; // Change value to your password
    //private static final String CONNECTION_URL = "jdbc:postgresql://localhost/" + DB_NAME;
    private static final String CONNECTION_URL = "jdbc:mysql://node96052-mysql.jls-sto3.elastx.net:11107/" + DB_NAME;

    private Connection connection = null;
    private Statement statement = null;
    private ResultSet resultSet = null;

    private static DbConnectionManager instance = null;

    private DbConnectionManager() {
    }

    public static DbConnectionManager getInstance() {
        if (instance == null) {
            instance = new DbConnectionManager();
        }
        return instance;
    }

    public void open() {
        if (connection == null) {
            getConnection();
        }
    }

    /**
     * This method creates a connection to the database by a connection URL and
     * a user name and password. It is private because all DB specific is
     * contained within this class.
     *
     * @return An instance of type java.sql.Connection
     */
    private Connection getConnection() {
        try {
            connection = DriverManager.getConnection(CONNECTION_URL, USER, PASSWORD);
            System.out.println("Connected to the database-server successfully.");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return connection;
    }

    private Statement getStatement(Connection connection) {
        try {
            statement = connection.createStatement();
        } catch (SQLException e) {
            System.err.println("Could not create Statement");
            System.err.println(e.getMessage());
        }
        return statement;
    }

    /**
     * Wrapper method to the 'statement'.executeQuery(String sqlString) A
     * statement needs a connection and is mandatory to be able to send a query
     * to the DB. This is wrapped to contain all DB specific techniques within
     * this class. This method is one of the few that is exposed as public and
     * it hides the DB-connection mechanism.
     * <strong>Because of the bare sql string this method is susceptible to
     * SQL-injection and should only be used for read only
     * transactions.</strong>
     *
     * @param sqlString The sql string
     * @return A ResultSet with the result from the SQL query
     * @throws SQLException
     */
    public ResultSet excecuteQuery(String sqlString) throws SQLException {

        return this.getStatement(this.connection).executeQuery(sqlString);
    }

    /**
     * Wrapper method to the 'connection'.prepareStatement(String sqlString) It
     * hides the DB-connection mechanism but exposes (by public) the
     * prepareStatement method thus needing only a String (the SQL string) and
     * returning a ResultSet
     * <strong>This method is not susceptible to SQL-injection and is therefore
     * safe to use for write operations on the database.<strong>
     *
     * @param statementString
     * @return
     * @throws SQLException
     */
    public PreparedStatement prepareStatement(String statementString) throws SQLException {

        return this.connection.prepareStatement(statementString);
    }

    public void close() {
        try {
            try {
                if (statement != null) {
                    statement.close();
                    System.out.println("Statement closed successfully!");
                }
            } catch (SQLException e) {
                System.err.println("Could not close the statement:" + e.getMessage());
            }
            try {
                if (connection != null) {
                    connection.close();
                    System.out.println("Connection closed successfully!");
                }
            } catch (SQLException e) {
                System.err.println("Could not close the connection: " + e.getMessage());
            }
        } finally {
            statement = null;
            connection = null;
        }
    }

    /**
     * Den här metoden används när vi vill skapa ett PreparedStatement och
     * samtidigt kunna få tillbaka det id som databasen skapar automatiskt.
     *
     * Den används till exempel vid INSERT, när en ny rad sparas i databasen och
     * vi behöver veta vilket id objektet fick.
     */
    public PreparedStatement prepareStatement(String statementString, int a) throws SQLException {

        return this.connection.prepareStatement(statementString, a);
    }

}
