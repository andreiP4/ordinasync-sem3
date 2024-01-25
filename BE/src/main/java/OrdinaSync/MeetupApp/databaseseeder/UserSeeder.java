package OrdinaSync.MeetupApp.databaseseeder;

import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.entity.UserRoleEntity;
import OrdinaSync.MeetupApp.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@AllArgsConstructor
@Component
public class UserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        List<String> usernames = List.of("andrei", "iasmina", "oleksandr", "dan", "nick", "iman");

        UserEntity admin = new UserEntity();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin"));
        admin.setUserRoles(new HashSet<>());
        admin.setUserRoles(Set.of(
                UserRoleEntity.builder()
                        .user(admin)
                        .role(RoleEnum.valueOf("ADMIN"))
                        .build()));
        if (userRepository.findByUsername("admin") == null) {
            userRepository.save(admin);
        }

        for (String username : usernames) {
            UserEntity userEntity = new UserEntity();
            userEntity.setUsername(username);
            userEntity.setPassword(passwordEncoder.encode("password"));
            userEntity.setUserRoles(Set.of(
                    UserRoleEntity.builder()
                            .user(userEntity)
                            .role(RoleEnum.valueOf("USER"))
                            .build()
            ));
            if (userRepository.findByUsername(username) == null) {
                userRepository.save(userEntity);
            }
        }
    }
}