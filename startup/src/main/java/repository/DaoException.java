package repository;

/**
 * Denna exception används i DAO-lagret.
 *
 * Den kastas när något går fel med databasen, till exempel vid SQL-fel.
 *
 * @author Desbele Berihu
 */
public class DaoException extends RuntimeException {

    public DaoException() {
        super();
    }

    public DaoException(String message) {
        super(message);
    }

    public DaoException(String message, Throwable cause) {
        super(message, cause);
    }
}
