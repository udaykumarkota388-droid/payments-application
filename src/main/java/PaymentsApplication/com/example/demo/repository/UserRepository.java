package PaymentsApplication.com.example.demo.repository;

import PaymentsApplication.com.example.demo.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    boolean existsByMobileNumber(String mobileNumber);

    Optional<UserEntity> findByMobileNumber(String mobileNumber);
}
