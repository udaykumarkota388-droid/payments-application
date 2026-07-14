package PaymentsApplication.com.example.demo.model;

import lombok.Data;

@Data
public class TransactionRequest {

    private String mobileNumber;
    private String transactionType;
    private Double amount;
}
