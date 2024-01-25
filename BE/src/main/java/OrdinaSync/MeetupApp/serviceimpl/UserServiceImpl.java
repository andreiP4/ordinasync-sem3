package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.config.security.auth.token.AccessToken;
import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.UpdateUserDetailsRequest;
import OrdinaSync.MeetupApp.response.UserDetailsResponse;
import OrdinaSync.MeetupApp.response.UserResponse;
import OrdinaSync.MeetupApp.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private AccessToken requestAccessToken;

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream().map(UserConvertor::convert).toList();
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAllUsers().stream().map(UserConvertor::convert).toList();
    }

    @Override
    public UserDetailsResponse getUserDetails(long id) {
        Optional<UserEntity> user = userRepository.findById(id);
        if(user.isPresent()){
            return UserDetailsResponse.builder()
                    .id(id)
                    .bio(user.get().getBio())
                    .email(user.get().getEmail())
                    .avatar(user.get().getAvatar())
                    .username(user.get().getUsername())
                    .build();
        }
        return null;
    }

    @Override
    public boolean UpdateUserDetails(UpdateUserDetailsRequest updateUserDetailsRequest) {
        Optional<UserEntity> userEntity = userRepository.findById(requestAccessToken.getUserId());
        if (userEntity.isEmpty()){
            throw new EntityNotFoundException("USER_NOT_FOUND");
        }
        else {
            if (userEntity.get().getId() == updateUserDetailsRequest.getUserId()){
                if(updateUserDetailsRequest.getBio()!="")
                    userEntity.get().setBio(updateUserDetailsRequest.getBio());

                if (updateUserDetailsRequest.getAvatar() != null)
                    userEntity.get().setAvatar(updateUserDetailsRequest.getAvatar());

                if(passwordEncoder.matches(updateUserDetailsRequest.getOldPassword(), userEntity.get().getPassword()) && updateUserDetailsRequest.getPassword() != "")
                    userEntity.get().setPassword(passwordEncoder.encode(updateUserDetailsRequest.getPassword()));

                userRepository.save(userEntity.get());
                return true;
            }
            else {
                throw new EntityNotFoundException("NOT_OWN_PROFILE");
            }
        }
    }
}