package PaymentsApplication.com.example.demo.model;

import lombok.Data;

@Data
public class UserInfo {

    private String name;
    private Long customerId;
    private String accountNumber;
    private Double amount;
    private String accTyp;
    private String mobileNumber;
}
