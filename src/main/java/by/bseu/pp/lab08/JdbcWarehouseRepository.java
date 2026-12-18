package by.bseu.pp.lab08;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public final class JdbcWarehouseRepository implements WarehouseRepository {
    private Warehouse mapRow(ResultSet rs) throws SQLException {
        return new Warehouse(rs.getLong("id"),rs.getString("name"),rs.getInt("quantity"));
    }
    /** TODO 1. SELECT id,name,quantity WHERE id = ?; empty при отсутствии. */
    @Override public Optional<Warehouse> findById(Connection connection,long id) throws SQLException {
        Checks.connection(connection);Checks.id(id);
        // TODO 1: реализуйте по методическим указаниям.
        String sql = "SELECT id, name, quantity FROM warehouses WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }
        }
    }
    /** TODO 2. Все склады по id по возрастанию; готовый mapRow. */
    @Override public List<Warehouse> findAll(Connection connection) throws SQLException {
        Checks.connection(connection);
        // TODO 2: реализуйте по методическим указаниям.
        String sql = "SELECT id, name, quantity FROM warehouses ORDER BY id";
        List<Warehouse> result = new ArrayList<>();
        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }
    /** TODO 3. Один UPDATE quantity=quantity-? WHERE id=? AND quantity>=?. */
    @Override public boolean decrease(Connection connection,long id,int quantity) throws SQLException {
        Checks.connection(connection);Checks.id(id);Checks.quantity(quantity);
        // TODO 3: реализуйте по методическим указаниям.
        String sql = "UPDATE warehouses SET quantity = quantity - ? " +
                "WHERE id = ? AND quantity >= ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setLong(2, id);
            ps.setInt(3, quantity);
            return ps.executeUpdate() == 1;
        }
    }
    /** TODO 4. Один UPDATE quantity=quantity+?; защита от переполнения int в WHERE. */
    @Override public boolean increase(Connection connection,long id,int quantity) throws SQLException {
        Checks.connection(connection);Checks.id(id);Checks.quantity(quantity);
        // TODO 4: реализуйте по методическим указаниям.
        String sql = "UPDATE warehouses SET quantity = quantity + ? " +
                "WHERE id = ? AND quantity <= ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, quantity);
            ps.setLong(2, id);
            ps.setInt(3, Integer.MAX_VALUE - quantity);
            return ps.executeUpdate() == 1;
        }
    }
}
