package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto.DTOS;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionDTO {
    private Long id;
    private Long accountId;
    private LocalDateTime timestamp;
    private String type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;
    private String narration;
}
