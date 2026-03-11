package service;

/**
 *
 * @author Desbele Berihu
 * @param <T>
 */

public interface Command<T> {

    T execute();
}
