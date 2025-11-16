package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.mapper;

import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto.DTOS.AccountDTO;
import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto.DTOS.TransactionDTO;
import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto.DTOS.UserDTO;
import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity.Account;
import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity.Transaction;
import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity.User;

public class EntityMapper {

    public static UserDTO toUserDTO(User u) {
        if (u == null) return null;
        return UserDTO.builder()
                .id(u.getId())
                .username(u.getUsername())
                .name(u.getName())
                .email(u.getEmail())
                .roles(u.getRoles())
                .branchId(u.getBranch() != null ? u.getBranch().getId() : null)
                .build();
    }

    public static AccountDTO toAccountDTO(Account a) {
        if (a == null) return null;
        return AccountDTO.builder()
                .id(a.getId())
                .accountNumber(a.getAccountNumber())
                .userId(a.getUser() != null ? a.getUser().getId() : null)
                .balance(a.getBalance())
                .annualInterestRate(a.getAnnualInterestRate())
                .build();
    }

    public static TransactionDTO toTransactionDTO(Transaction t) {
        if (t == null) return null;
        return TransactionDTO.builder()
                .id(t.getId())
                .accountId(t.getAccount() != null ? t.getAccount().getId() : null)
                .timestamp(t.getTimestamp())
                .type(t.getType())
                .amount(t.getAmount())
                .balanceAfter(t.getBalanceAfter())
                .narration(t.getNarration())
                .build();
    }
}
