package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.impl.AccessTokenEncoderDecoderImpl;
import OrdinaSync.MeetupApp.config.security.auth.token.impl.AccessTokenImpl;
import OrdinaSync.MeetupApp.entity.RoleEnum;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.entity.UserRoleEntity;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.LoginRequest;
import OrdinaSync.MeetupApp.request.RegisterRequest;
import OrdinaSync.MeetupApp.response.LoginResponse;
import OrdinaSync.MeetupApp.response.RegisterResponse;
import OrdinaSync.MeetupApp.service.AuthService;
import OrdinaSync.MeetupApp.serviceimpl.exception.ArgumentLengthException;
import jakarta.persistence.EntityExistsException;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AccessTokenEncoderDecoderImpl accessTokenEncoder;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        UserEntity user = userRepository.findByUsername(loginRequest.getUsername());

        if (user != null && passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            // Successful login, generate an access token if needed
            String accessToken = generateAccessToken(user);
            return LoginResponse.builder().message("Login successful").accessToken(accessToken).build();
        } else {
            // Failed login
            return LoginResponse.builder().message("Login failed").build();
        }
    }

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {
        if (Boolean.TRUE.equals(userRepository.existsByUsername(registerRequest.getUsername()))) {
            throw new EntityExistsException("Username already exists");
        }
        if (registerRequest.getUsername().length() > 20){
            throw new ArgumentLengthException("Username is too long");
        }
        if (registerRequest.getUsername().length() < 4){
            throw new ArgumentLengthException("Username is too short");
        }
        validatePassword(registerRequest.getPassword());

        String encodedPassword = passwordEncoder.encode(registerRequest.getPassword());

        UserEntity newUser = UserEntity.builder()
                .username(registerRequest.getUsername())
                .password(encodedPassword)
                .build();

        newUser.setUserRoles(Set.of(
                UserRoleEntity.builder()
                        .user(newUser)
                        .role(RoleEnum.valueOf("USER"))
                        .build()));
        userRepository.save(newUser);
        return RegisterResponse.builder().message("User successfully registered!").build();
    }


    private void validatePassword(String password) {
        if (password.length() >120){
            throw new ArgumentLengthException("Password is too long");
        }
        if (password.length() <4){
            throw new ArgumentLengthException("Password is too short");
        }
        //TODO future regex for requirements in password?
    }


    private String generateAccessToken(UserEntity userEntity) {
        Set<String> roles = userEntity.getUserRoles().stream()
                .map(userRole -> userRole.getRole().toString())
                .collect(Collectors.toSet());

        return accessTokenEncoder.encode(
                AccessTokenImpl.builder()
                        .subject(userEntity.getUsername())
                        .roles(roles)
                        .userId(userEntity.getId())
                        .build());
    }

    @Override
    public void handleCallback(String code) {
        // Handle the authentication callback logic
        // Verify the received code and fetch user data as needed.
        // Once the user is authenticated, perform any necessary actions.
        // This method will be called by the /auth/callback endpoint in AuthController.
    }

}