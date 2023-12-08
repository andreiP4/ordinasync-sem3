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
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.HashSet;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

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
    void TestCreateSuccessfulEvent() throws AuthenticationException {
        CreateEventItemRequest request = CreateEventItemRequest.builder()
                .title("title")
                .startTime(Date.from(Instant.now().plus(5, ChronoUnit.MINUTES)))
                .endTime(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)))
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
        verify(eventItemRepository, atMostOnce()).save(any());

    }
}
