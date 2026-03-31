package service;

/**
 * Denna exception används i service-lagret.
 *
 * Den kastas när något går fel i service eller command, till exempel om data
 * saknas eller något kraschar.
 *
 * @author Desbele Berihu
 */
public class ServiceException extends RuntimeException {

    public ServiceException(String message) {
        super(message);
    }

    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
