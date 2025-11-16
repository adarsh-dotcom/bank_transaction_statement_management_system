package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.dto.DTOS;

import Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity.Role;
import jakarta.persistence.Column;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String username;
    private String name;
    private String email;
    private Set<Role> roles;
    private Long branchId;

}
