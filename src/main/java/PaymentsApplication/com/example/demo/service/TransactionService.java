package PaymentsApplication.com.example.demo.service;

import PaymentsApplication.com.example.demo.entity.TransactionEntity;
import PaymentsApplication.com.example.demo.entity.UserEntity;
import PaymentsApplication.com.example.demo.model.TransactionRequest;
import PaymentsApplication.com.example.demo.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Slf4j
@Service
public class TransactionService {

    private UserRepository userRepository;

    public TransactionService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String transaction(TransactionRequest request) {

        Optional<UserEntity> user = userRepository.findByMobileNumber(request.getMobileNumber());
        UserEntity userDetails = user.get();
        Double currentAmount = user.get().getAmount();
        TransactionEntity en = new TransactionEntity();
        if (user.isPresent()) {
            log.info("user in Db -->", userDetails);
            if (request.getTransactionType().equals("credit")) {
                log.info("in credit method");
                userDetails.setAmount(currentAmount + request.getAmount());
                en.setAmount(request.getAmount());// update the transaction and amount
                en.setTransactionType(request.getTransactionType());
                en.setDate(LocalDate.now());
                userDetails.getTransactions().add(en);
                en.setUser(userDetails);
                log.info("userDetails after updating", userDetails);
                userRepository.save(userDetails);
            } else if (request.getTransactionType().equals("debit")) {
                if (currentAmount < request.getAmount()) {
                    return "Insufficient balance!";
                }
                en.setDate(LocalDate.now());
                userDetails.setAmount(currentAmount - request.getAmount());
            }
        } else {
            return "User Not found";
        }
        return "Transaction Updated Successfully";
    }
}

