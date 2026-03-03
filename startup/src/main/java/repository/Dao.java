package repository;

import java.util.List;

/**
 *
 * @author Desbele Berihu
 */
public interface Dao<T> {

    T getById(int id);

    List<T> findAll();

    T save(T t);

    T delete(int id);

}
