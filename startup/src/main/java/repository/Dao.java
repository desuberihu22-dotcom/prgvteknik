package repository;

import java.util.List;
import java.util.Optional;

/**
 * Detta är ett interface för DAO-klasser.
 *
 * Det definierar grundläggande metoder som getById, findAll, save och delete.
 *
 * @author Desbele Berihu
 */
public interface Dao<T> {

    Optional<T> getById(int id);

    List<T> findAll();

    T save(T t);

    Optional<T> delete(int id);

}
