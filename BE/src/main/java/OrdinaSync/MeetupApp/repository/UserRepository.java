package OrdinaSync.MeetupApp.repository;

import OrdinaSync.MeetupApp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    public User findByNameAndPassword(String name, String password);
}