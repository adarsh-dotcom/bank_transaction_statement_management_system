package Bank.Transaction.Statement.Management.System.Bank.Transaction.SMS.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "acc_no")
    private String accountNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "acc_balance")
    private BigDecimal balance;

    @Column(name = "rate_of_interest")
    private Double annualInterestRate;

    @Column(name = "status")
    private boolean active = true;
}
