package service;

import repository.DaoFactory;

/**
 *
 * @author Desbele Berihu
 */
public interface CommandInit<T> extends Command<T> {

    void init();

    void init(DaoFactory daoFactory);

}
