package PaymentsApplication.com.example.demo.service;

import PaymentsApplication.com.example.demo.entity.UserEntity;
import PaymentsApplication.com.example.demo.model.UserInfo;
import PaymentsApplication.com.example.demo.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.sql.exec.ExecutionException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class RegisterUserService {

    private final UserRepository userRepository;

    public RegisterUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public HttpStatus updateUser(UserInfo user) throws Exception {
        UserEntity entity = new UserEntity();

        if (user != null) {
            if (!userRepository.existsByMobileNumber(user.getMobileNumber())) {
                entity.setName(user.getName());
                entity.setAccType(user.getAccTyp());
                entity.setAccountNumber(user.getAccountNumber());
                entity.setMobileNumber(user.getMobileNumber());
                if (user.getAmount() > 500) {
                    entity.setAmount(user.getAmount());
                } else {
                    throw new Exception("minimum amount of 500 need to be deposited for opening acc");
                }
            } else {
                throw new Exception("user alreaady exist");
            }
        } else {
            throw new Exception("user detaios cannot be empty");
        }
        userRepository.save(entity);
        return HttpStatus.CREATED;
    }

    public Double fetchBalance(String mobileNumber) {
        UserEntity user = userRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ExecutionException(
                        "No account found for mobile number: " + mobileNumber));
        System.out.println(user);

        return user.getAmount();
    }

}
