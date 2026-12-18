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
        String sql = "INSERT INTO movements (operation_code, source_id, target_id, quantity) " +
                "VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql,
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, code);
            ps.setLong(2, sourceId);
            ps.setLong(3, targetId);
            ps.setInt(4, quantity);

            int rows = ps.executeUpdate();
            if (rows != 1) {
                throw new SQLException("Expected 1 row inserted, got " + rows);
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("No generated key returned");
                }
                long id = keys.getLong(1);
                return new Movement(id, code, sourceId, targetId, quantity);
            }
        }
    }
    /** TODO 6. Все записи по id по возрастанию, через готовый mapRow. */
    @Override public List<Movement> findAll(Connection connection) throws SQLException {
        Checks.connection(connection);
        // TODO 6: реализуйте по методическим указаниям.
        String sql = "SELECT id, operation_code, source_id, target_id, quantity " +
                "FROM movements ORDER BY id";
        List<Movement> result = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }
}
