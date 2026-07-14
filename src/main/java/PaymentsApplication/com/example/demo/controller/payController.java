package PaymentsApplication.com.example.demo.controller;

import PaymentsApplication.com.example.demo.model.TransactionRequest;
import PaymentsApplication.com.example.demo.model.UserInfo;
import PaymentsApplication.com.example.demo.service.RegisterUserService;
import PaymentsApplication.com.example.demo.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pay")
public class payController {

    private final RegisterUserService registerUserService;

    private final TransactionService  transactionService;


    payController(RegisterUserService registerUserService, TransactionService transactionService) {
        this.registerUserService = registerUserService;
        this.transactionService = transactionService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register new User", description = "Add new user in to the Application")
    HttpStatus update(@RequestBody UserInfo userInfo) throws Exception {

        return registerUserService.updateUser(userInfo);

    }

    @GetMapping("/current-balance/{mobileNumber}")
    @Operation(summary = "Fetch balance", description = "Fetch and display balance amount in the user account")
    Double fetchBalance(@PathVariable String mobileNumber) {

        return registerUserService.fetchBalance(mobileNumber);
    }

    @PostMapping("/credit-debit")
    @Operation(summary = "Update Credit debit details", description = "Perform Debit and Credit operation and update data accordingly")
    String creditandDebitAction(@RequestBody TransactionRequest request) {
    return transactionService.transaction(request);
    }
}
