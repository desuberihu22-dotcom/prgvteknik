package service.logging;

/**
 * Enkel logger som skriver ut till konsolen.
 *
 * Används mest för test eller enklare loggning. Skriver ut info, warn och error
 * med text i terminalen.
 *
 * @author Desbele Berihu
 */
public class BasicLogger implements Logger {

    @Override
    public void info(String message) {
        System.out.println("[INFO] " + message);
    }

    @Override
    public void warn(String message) {
        System.out.println("[WARN] " + message);
    }

    @Override
    public void error(String message) {
        System.err.println("[ERROR] " + message);
    }

    @Override
    public void error(String message, Throwable throwable) {
        System.err.println("[ERROR] " + message);

        if (throwable != null) {
            System.err.println("[ERROR] Orsak: " + throwable.getMessage());
        }
    }
}
