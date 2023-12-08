package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.entity.UserRoleEntity;
import OrdinaSync.MeetupApp.repository.EventItemRepository;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.CreateEventItemRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import javax.naming.AuthenticationException;
import java.time.LocalDateTime;
import java.util.HashSet;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class EventServiceImplTest {
    @Mock
    private AccessToken requestAccessToken;
    @Mock
    private EventItemRepository eventItemRepository;
    @Mock
    private UserRepository userRepository;
    private EventServiceImpl eventService;
    private AutoCloseable autoCloseable;

    @BeforeEach
    void setup(){
        autoCloseable = MockitoAnnotations.openMocks(this);
        eventService = new EventServiceImpl(requestAccessToken, eventItemRepository,userRepository);
    }

    @AfterEach
    void tearDown() throws Exception{
        autoCloseable.close();
    }

    @Test
    void TestCreateSuccessfullEvent() throws AuthenticationException {
        CreateEventItemRequest request = new CreateEventItemRequest();
        request.builder()
                .title("title")
                .startTime(LocalDateTime.now().plusMinutes(10))
                .endTime(LocalDateTime.now().plusHours(1))
                .location("office")
                .build();

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUsername("username");
        userEntity.setPassword("password");
        HashSet<UserRoleEntity> roles = new HashSet<>();
        roles.add(new UserRoleEntity((long)1, RoleEnum.ADMIN, userEntity));
        userEntity.setUserRoles(roles);

        when(userRepository.findById(any())).thenReturn(java.util.Optional.of(userEntity));
        when(requestAccessToken.getUserId()).thenReturn(1L);

        this.eventService.createEvent(request);
        verify(eventItemRepository.save(any()));

    }
}
