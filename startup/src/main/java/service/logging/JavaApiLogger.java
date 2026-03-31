package service.logging;

import java.util.logging.Level;

/**
 * Denna klass använder Java's inbyggda logger.
 *
 * Fungerar som en adapter så att vi kan använda java.util.logging men ändå
 * följa vårt Logger-interface.
 *
 * @author Desbele Berihu
 */
public class JavaApiLogger implements Logger {

    private final java.util.logging.Logger logger;

    public JavaApiLogger() {
        this.logger = java.util.logging.Logger.getLogger(JavaApiLogger.class.getName());
    }

    @Override
    public void info(String message) {
        logger.log(Level.INFO, message);
    }

    @Override
    public void warn(String message) {
        logger.log(Level.WARNING, message);
    }

    @Override
    public void error(String message) {
        logger.log(Level.SEVERE, message);
    }

    @Override
    public void error(String message, Throwable throwable) {
        logger.log(Level.SEVERE, message, throwable);
    }
}
