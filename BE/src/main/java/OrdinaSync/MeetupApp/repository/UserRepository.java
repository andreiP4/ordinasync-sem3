package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    public UserEntity findByNameAndPassword(String name, String password);

    public boolean existsByUsername(String name);

    UserEntity findByUsername(String username);
}