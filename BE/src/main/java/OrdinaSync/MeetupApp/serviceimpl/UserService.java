package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.entity.User;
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
        User user = userRepository.findByNameAndPassword(loginRequest.getName(), loginRequest.getPassword());
        if(user != null){
            return new LoginResponse(user.getName());
        }
        else{
            return null;
        }
    }
}