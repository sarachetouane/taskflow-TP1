package ma.repository.common;

import ma.conf.DbConnection;

import java.sql.Connection;
import java.sql.SQLException;

public abstract class BaseRepository {
    protected static Connection getConnection() throws SQLException {
        return DbConnection.getConnection();
    }
}
