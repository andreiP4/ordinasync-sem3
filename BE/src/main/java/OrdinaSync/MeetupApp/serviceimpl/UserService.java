package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.request.LoginRequest;
import OrdinaSync.MeetupApp.response.LoginResponse;
import OrdinaSync.MeetupApp.service.IUserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserService implements IUserService {

    private final UserRepository userRepository;
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        UserEntity userEntity = userRepository.findByNameAndPassword(loginRequest.getName(), loginRequest.getPassword());
        if(userEntity != null){
            return new LoginResponse(userEntity.getUsername());
        }
        else{
            return null;
        }
    }
}