package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthResponse {
    private String token;
    private String tokenType = "Bearer";
}
