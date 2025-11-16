package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto.DTOS;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountDTO {
    private Long id;
    private String accountNumber;
    private Long userId;
    private BigDecimal balance;
    private Double annualInterestRate;
}
