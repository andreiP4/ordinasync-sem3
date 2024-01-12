//package OrdinaSync.MeetupApp.databaseseeder;
//
//import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
//import OrdinaSync.MeetupApp.entity.*;
//import OrdinaSync.MeetupApp.repository.CalenderItemRepository;
//import OrdinaSync.MeetupApp.repository.EventItemRepository;
//import OrdinaSync.MeetupApp.repository.UserRepository;
//import jakarta.persistence.EntityNotFoundException;
//import lombok.AllArgsConstructor;
//import org.apache.catalina.User;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Component;
//
//import java.util.*;
//
//@AllArgsConstructor
//@Component
//public class EventSeeder implements CommandLineRunner {
//
//    private final CalenderItemRepository calendarItemRepository;
//
//    private final UserRepository userRepository;
//    private AccessToken requestAccessToken;
//    @Override
//    public void run(String... args) {
//
//        //get the user
//        UserEntity userEntity = new UserEntity();
//        userEntity.setId(1L);
//        List<UserEntity> listUserEntity = new ArrayList<>();
//        listUserEntity.add(userEntity);
//        CalenderItem calenderItem = new CalenderItem();
//        calenderItem.setId(2L);
//        calenderItem.setTitle("New Christmas Event!");
//        calenderItem.setStartTime(new Date(2024, 12, 25));
//        calenderItem.setEndTime(new Date(2024, 12, 25));
//        calenderItem.setLocation("Eindhoven");
//        calenderItem.setOwnerId(1L);
//        calenderItem.setAttendees(List.of(listUserEntity.get(1)));
//
//        // Save the users to the databas
//        calendarItemRepository.save(calenderItem);
//        //        userRepository.save(userEntity);
//    }
//}
