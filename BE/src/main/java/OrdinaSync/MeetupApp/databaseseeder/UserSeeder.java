package OrdinaSync.MeetupApp.databaseseeder;

import OrdinaSync.MeetupApp.entity.UserEntity;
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
        UserEntity userEntity1 = new UserEntity("John", "123");

        UserEntity userEntity2 = new UserEntity("Alice", "123");

        // Save the users to the database
        userRepository.save(userEntity1);
        userRepository.save(userEntity2);
    }
}