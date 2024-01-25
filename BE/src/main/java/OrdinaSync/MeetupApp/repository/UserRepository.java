package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByUsername (String username);

    UserEntity findByUsername(String username);
    @Query("SELECT u FROM UserEntity u JOIN u.userRoles r WHERE r.role = 'USER'")
    List<UserEntity> findAllUsers();
    @Query("SELECT u FROM UserEntity u JOIN u.userRoles r WHERE r.role = 'ADMIN'")
    List<UserEntity> findAllAdmins();

}