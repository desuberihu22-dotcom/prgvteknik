package service;

import java.util.Objects;
import repository.DaoFactory;

/**
 *
 * @author Desbele Berihu
 * @param <T>
 */
public abstract class BaseCommand<T> implements CommandInit<T> {

    protected DaoFactory daoFactory;

    @Override
    public void init() {
        this.daoFactory = new DaoFactory();
    }

    @Override
    public void init(DaoFactory daoFactory) {
        this.daoFactory = Objects.requireNonNull(daoFactory, "DaoFactory får inte vara null");
    }

}
