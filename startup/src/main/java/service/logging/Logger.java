package service.logging;

/**
 *
 * Detta interface används för loggning i systemet.
 *
 * Här definieras metoder för olika typer av loggning som info, warn och error.
 *
 * Tanken är att vi ska kunna byta logger utan att ändra resten av koden.
 *
 * @author Desbele Berihu
 */
public interface Logger {

    void info(String message);

    void warn(String message);

    void error(String message);

    void error(String message, Throwable throwable);

    static Logger get() {
        return new BasicLogger();
    }

    static Logger getJavaApiLogger() {
        return new JavaApiLogger();
    }
}
