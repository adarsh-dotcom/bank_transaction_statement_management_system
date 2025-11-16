package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.repository;

import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {
    List<Transaction> findByAccountIdAndTimestampBetweenOrderByTimestampAsc(Long accountId, LocalDateTime from, LocalDateTime to);

}
