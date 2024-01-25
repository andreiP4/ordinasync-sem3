package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.entity.UserRoleEntity;
import OrdinaSync.MeetupApp.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AccessToken requestAccessToken;
    private AutoCloseable autoCloseable;
    private UserServiceImpl userService;

    @BeforeEach
    void setup(){
        autoCloseable = MockitoAnnotations.openMocks(this);
        userService = new UserServiceImpl(userRepository, passwordEncoder, requestAccessToken );
    }
    @AfterEach
    void tearDown() throws Exception{
        autoCloseable.close();
    }

    @Test
    public void getAll_Happy() {
        UserEntity userEntity1 = new UserEntity();
        UserEntity userEntity2 = new UserEntity();
        UserRoleEntity adminRole = new UserRoleEntity(1L, RoleEnum.ADMIN, userEntity1);
        UserRoleEntity userRole = new UserRoleEntity(2L, RoleEnum.USER, userEntity2);

        userEntity1.setId(1L);
        userEntity1.setUsername("admin");
        userEntity1.setPassword("passwordadmin");
        userEntity1.setUserRoles(Set.of(adminRole));

        userEntity2.setId(2L);
        userEntity2.setUsername("user");
        userEntity2.setPassword("passworduser");
        userEntity2.setUserRoles(Set.of(userRole));

        when(userRepository.findAll()).thenReturn(List.of(userEntity1, userEntity2));

        verify(userRepository, atMostOnce()).findAll();

        assertEquals(2, userService.getAll().size());
    }

    @Test
    public void getAllNoUsers() {
        when(userRepository.findAll()).thenReturn(List.of());

        verify(userRepository, atMostOnce()).findAll();

        assertEquals(0, userService.getAll().size());
    }

}