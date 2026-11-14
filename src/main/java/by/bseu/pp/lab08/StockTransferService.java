package by.bseu.pp.lab08;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
/** Бизнес-правила и граница транзакции. SQL находится только в JDBC-репозиториях. */
public final class StockTransferService {
    private final ConnectionProvider provider;
    private final WarehouseRepository warehouses;
    private final MovementRepository movements;
    public StockTransferService(ConnectionProvider provider,WarehouseRepository warehouses,MovementRepository movements) {
        if(provider==null||warehouses==null||movements==null)throw new IllegalArgumentException("Зависимости не заданы");
        this.provider=provider;this.warehouses=warehouses;this.movements=movements;
    }
    /** TODO 7. Разные склады; достаточный остаток источника; результат назначения не больше int MAX. */
    void validateTransfer(Warehouse source,Warehouse target,int quantity) {
        // TODO 7: реализуйте по методическим указаниям.
        throw new UnsupportedOperationException("TODO 7");
    }
    /** TODO 8. Одна транзакция: прочитать, проверить, уменьшить, увеличить, записать историю, commit.
     * Любая SQLException/RuntimeException до завершения commit: rollback и повторное выбрасывание.
     * Ошибку rollback добавить через addSuppressed; Connection закрывает Service. */
    public Movement transfer(long sourceId,long targetId,int quantity,String operationCode) throws SQLException {
        Checks.transfer(sourceId,targetId,quantity,operationCode);
        // TODO 8: реализуйте по методическим указаниям.
        throw new UnsupportedOperationException("TODO 8");
    }
    /** Готовые операции просмотра. Они также открывают и закрывают соединение в Service. */
    public List<Warehouse> getWarehouses() throws SQLException {
        try(Connection connection=provider.openConnection()){return warehouses.findAll(connection);}
    }
    public List<Movement> getMovements() throws SQLException {
        try(Connection connection=provider.openConnection()){return movements.findAll(connection);}
    }
}
