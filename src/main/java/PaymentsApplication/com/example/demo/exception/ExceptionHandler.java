package PaymentsApplication.com.example.demo.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
    ResponseEntity<ExceptionPayload> exception(Exception e) {
        return build("500", e.getLocalizedMessage(), e.getMessage());
    }

    ResponseEntity<ExceptionPayload> build(String status, String localMessage, String cause) {

        ExceptionPayload e = new ExceptionPayload(localMessage, status, 2);

        return ResponseEntity.accepted().body(e);
    }
}

