package OrdinaSync.MeetupApp.databaseseeder;

import OrdinaSync.MeetupApp.entity.User;
import OrdinaSync.MeetupApp.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class UserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {
        // Populate the database with sample data
        User user1 = new User("John", "123");

        User user2 = new User("Alice", "123");

        // Save the users to the database
        userRepository.save(user1);
        userRepository.save(user2);
    }
}