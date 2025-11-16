package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.repository;

import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}