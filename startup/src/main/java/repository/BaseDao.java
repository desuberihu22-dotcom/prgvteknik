package repository;

import db.DbConnectionManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Denna klass är en bas-klass för alla DAO-klasser.
 *
 * Den innehåller gemensam kod för att hämta, spara, uppdatera och ta bort
 * objekt från databasen.
 *
 * Tanken är att slippa duplicera samma kod i alla DAO-klasser.
 *
 * @author Desbele Berihu
 * @param <T>
 */
public abstract class BaseDao<T> implements Dao<T> {

    protected final DbConnectionManager dbConnectionManager;

    public BaseDao() {
        this(DbConnectionManager.getInstance());
    }

    public BaseDao(DbConnectionManager dbConnectionManager) {
        if (dbConnectionManager == null) {
            throw new IllegalArgumentException("DbConnectionManager får inte vara null");
        }
        this.dbConnectionManager = dbConnectionManager;
    }

    @Override
    public Optional<T> getById(int id) {
        String sql = getSelectByIdSql();

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (!rs.next()) {
                return Optional.empty();
            }

            return Optional.of(mapRow(rs));

        } catch (SQLException e) {
            throw new DaoException(getGetByIdErrorMessage(id), e);
        }
    }

    @Override
    public List<T> findAll() {
        List<T> list = new ArrayList<>();
        String sql = getFindAllSql();

        try {
            ResultSet rs = dbConnectionManager.excecuteQuery(sql);

            while (rs.next()) {
                list.add(mapRow(rs));
            }

            return list;

        } catch (SQLException e) {
            throw new DaoException(getFindAllErrorMessage(), e);
        }
    }

    @Override
    public T save(T t) {
        if (getId(t) == 0) {
            return insert(t);
        } else {
            return update(t);
        }
    }

    @Override
    public Optional<T> delete(int id) {
        Optional<T> toDelete = getById(id);

        if (toDelete.isEmpty()) {
            return Optional.empty();
        }

        String sql = getDeleteSql();

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            return toDelete;

        } catch (SQLException e) {
            throw new DaoException(getDeleteErrorMessage(id), e);
        }
    }

    protected T insert(T t) {
        String sql = getInsertSql();

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            setInsertParameters(ps, t);
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                return createWithGeneratedId(keys.getInt(1), t);
            }

            return t;

        } catch (SQLException e) {
            throw new DaoException(getInsertErrorMessage(), e);
        }
    }

    protected T update(T t) {
        String sql = getUpdateSql();

        try {
            PreparedStatement ps = dbConnectionManager.prepareStatement(sql);
            setUpdateParameters(ps, t);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected < 1) {
                throw new IllegalArgumentException(getUpdateFailMessage(getId(t)));
            }

            return t;

        } catch (SQLException e) {
            throw new DaoException(getUpdateErrorMessage(getId(t)), e);
        }
    }

    protected abstract String getFindAllSql();

    protected abstract String getSelectByIdSql();

    protected abstract String getInsertSql();

    protected abstract String getUpdateSql();

    protected abstract String getDeleteSql();

    protected abstract T mapRow(ResultSet rs) throws SQLException;

    protected abstract void setInsertParameters(PreparedStatement ps, T t) throws SQLException;

    protected abstract void setUpdateParameters(PreparedStatement ps, T t) throws SQLException;

    protected abstract T createWithGeneratedId(int id, T t);

    protected abstract int getId(T t);

    protected abstract String getFindAllErrorMessage();

    protected abstract String getGetByIdErrorMessage(int id);

    protected abstract String getInsertErrorMessage();

    protected abstract String getUpdateErrorMessage(int id);

    protected abstract String getDeleteErrorMessage(int id);

    protected abstract String getUpdateFailMessage(int id);
}
