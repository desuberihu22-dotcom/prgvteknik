package service;

import db.DbConnectionManager;
import repository.DaoFactory;
import service.logging.Logger;

/**
 * Denna klass används för att köra command-objekt.
 *
 * Den öppnar databaskoppling, kör command och stänger kopplingen. Den hanterar
 * också fel och ser till att samma command inte körs två gånger.
 *
 * @author Desbele Berihu
 */
public class CommandRunner {

    private CommandInit<?> lastCommand;

    public <T> T execute(CommandInit<T> command) {

        if (command == lastCommand) {
            throw new IllegalStateException("Detta command-objekt har redan körts");
        }

        command.init(new DaoFactory());

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();
        Logger.get().info("Kör command: " + command.getClass().getSimpleName());

        try {
            T result = command.execute();
            lastCommand = command;
            return result;

        } catch (ServiceException e) {
            throw e;

        } catch (RuntimeException e) {
            throw new ServiceException("Fel vid körning av command", e);

        } finally {
            db.close();
        }
    }
}
