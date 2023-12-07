package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.config.security.auth.token.impl.AccessTokenEncoderDecoderImpl;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.RegisterRequest;
import OrdinaSync.MeetupApp.response.RegisterResponse;
import OrdinaSync.MeetupApp.serviceimpl.exception.ArgumentLengthException;
import jakarta.persistence.EntityExistsException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;


import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private AccessTokenEncoderDecoderImpl accessTokenEncoder;
    @Mock
    private AccessToken requestAccessToken;

    private AutoCloseable autoCloseable;

    private AuthServiceImpl authService;

    AuthServiceImplTest() {
    }

    @BeforeEach
    void setup(){
        autoCloseable = MockitoAnnotations.openMocks(this);
        authService = new AuthServiceImpl(userRepository,passwordEncoder,accessTokenEncoder);
    }
    @AfterEach
    void tearDown() throws Exception{
        autoCloseable.close();
    }

    @Test
    public void registerUserHappyFlow() {
        //given
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setUsername("username");
        registerRequest.setPassword("password");
        //when
        RegisterResponse response = authService.register(registerRequest);
        //then
        verify(userRepository, times(1)).save(any());
        assertEquals("User successfully registered!", response.getMessage());
    }


    @ParameterizedTest
    @ValueSource(strings = {"aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa", "pa"})
    public void registerUserPasswordTooLongOrShort(String password) {
        //given
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setUsername("username");
        registerRequest.setPassword(password);
        //act
        ArgumentLengthException exception = assertThrows(ArgumentLengthException.class, () -> {
            authService.register(registerRequest);
        });
        //assert
        verify(userRepository, never()).save(any(UserEntity.class));
        if (password.length() > 100) {
            assertEquals("Password is too long", exception.getReason());
        } else {
            assertEquals("Password is too short", exception.getReason());
        }
    }





    @ParameterizedTest
    @ValueSource(strings = {"a", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"})
    public void registerUserUsernameTooLongOrShort(String username) {
        //given
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setUsername(username);
        registerRequest.setPassword("password");

        ArgumentLengthException exception = assertThrows(ArgumentLengthException.class, () -> {
            authService.register(registerRequest);
        });
        //assert
        verify(userRepository, never()).save(any(UserEntity.class));
        if (username.length() > 50) {
            assertEquals("Username is too long", exception.getReason());
        } else {
            assertEquals("Username is too short", exception.getReason());
        }
    }

    @Test
    public void registerUserAlreadyExists() {
        //given
        RegisterRequest registerRequest = new RegisterRequest();
        registerRequest.setUsername("username");
        registerRequest.setPassword("password");
        when(userRepository.existsByUsername(any())).thenReturn(true);
        EntityExistsException exception = assertThrows(EntityExistsException.class, () -> {
            //when
            authService.register(registerRequest);
        });
        //then
        assertEquals("Username already exists", exception.getMessage());
        verify(userRepository, never()).save(any());
    }
}