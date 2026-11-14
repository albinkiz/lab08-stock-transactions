package by.bseu.pp.lab08;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public final class JdbcMovementRepository implements MovementRepository {
    private Movement mapRow(ResultSet rs) throws SQLException {
        return new Movement(rs.getLong("id"),rs.getString("operation_code"),rs.getLong("source_id"),
                rs.getLong("target_id"),rs.getInt("quantity"));
    }
    /** TODO 5. INSERT через параметры и RETURN_GENERATED_KEYS. Ошибки SQL передавать наружу. */
    @Override public Movement insert(Connection connection,String code,long sourceId,long targetId,int quantity)
            throws SQLException {
        Checks.connection(connection);Checks.transfer(sourceId,targetId,quantity,code);
        // TODO 5: реализуйте по методическим указаниям.
        throw new UnsupportedOperationException("TODO 5");
    }
    /** TODO 6. Все записи по id по возрастанию, через готовый mapRow. */
    @Override public List<Movement> findAll(Connection connection) throws SQLException {
        Checks.connection(connection);
        // TODO 6: реализуйте по методическим указаниям.
        throw new UnsupportedOperationException("TODO 6");
    }
}
