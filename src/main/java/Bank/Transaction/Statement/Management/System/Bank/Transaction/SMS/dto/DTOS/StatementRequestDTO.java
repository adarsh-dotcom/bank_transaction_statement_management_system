package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto.DTOS;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StatementRequestDTO {

    private Long accountId;
    private LocalDate fromDate;
    private LocalDate toDate;
}
