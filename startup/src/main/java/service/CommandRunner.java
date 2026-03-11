package service;

import db.DbConnectionManager;
import repository.DaoFactory;

/**
 *
 * @author Desbele Berihu
 */
public class CommandRunner {

    private CommandInit<?> lastCommand;

    public <T> T execute(CommandInit<T> command) {
        // Kontrollerar att samma command-objekt inte körs två gånger i rad.
        // Detta står inte i instruktionerna, men Åke nämnde det muntligt under lektionen.
        if (command == lastCommand) {
            throw new IllegalStateException("Detta command-objekt har redan körts");
        }

        command.init(new DaoFactory());

        DbConnectionManager db = DbConnectionManager.getInstance();
        db.open();

        try {
            T result = command.execute();
            lastCommand = command;
            return result;

        } finally {
            db.close();
        }
    }
}
