package PaymentsApplication.com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "user_account")
@Data
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto PK
    @Column(name = "customer_id")
    private Long customerId;

    private String name;

    @Column(name = "account_type")
    private String accType;

    @Column(name = "account_number", unique = true)
    private String accountNumber;

    private Double amount;

    private String mobileNumber;// better as Double, not String

    // One user → many transactions
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TransactionEntity> transactions;

    // getters and setters
}

