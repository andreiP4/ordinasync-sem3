package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByUsername (String username);

    UserEntity findByUsername(String username);

}