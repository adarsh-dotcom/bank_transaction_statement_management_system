package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "branches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String branchName;

    @Column(name = "ifsc")
    private String ifscCode;

    @Column(name = "address")
    private String address;

}
