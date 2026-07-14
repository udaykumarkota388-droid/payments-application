package PaymentsApplication.com.example.demo.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ExceptionPayload {

    private String message;
    private  String errorCode;
    private Integer severity;

}
