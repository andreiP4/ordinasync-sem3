package OrdinaSync.MeetupApp.databaseseeder;

import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.entity.UserRoleEntity;
import OrdinaSync.MeetupApp.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@Component
public class UserSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        // Populate the database with sample data
//        UserEntity userEntity = new UserEntity();
//        userEntity.setUsername("username");
//        userEntity.setPassword(passwordEncoder.encode("password"));
//        userEntity.setId(1L);
//        userEntity.setUserRoles(new HashSet<>());
//        userEntity.getUserRoles().add(new UserRoleEntity(1l,RoleEnum.USER, userEntity));

//        UserEntity userEntity1 = new UserEntity();
//        userEntity1.setUsername("admin");
//        userEntity1.setPassword(passwordEncoder.encode("admin"));
//        userEntity1.setId(2L);
//        userEntity1.setUserRoles(new HashSet<>());
//        userEntity1.getUserRoles().add(new UserRoleEntity(2l,RoleEnum.ADMIN, userEntity1));


        // Save the users to the database
//        userRepository.save(userEntity1);
//        userRepository.save(userEntity);
    }
}