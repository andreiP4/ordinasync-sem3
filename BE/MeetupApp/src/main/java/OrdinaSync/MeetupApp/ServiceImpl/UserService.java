package OrdinaSync.MeetupApp.ServiceImpl;

import OrdinaSync.MeetupApp.Entity.User;
import OrdinaSync.MeetupApp.Repository.UserRepository;
import OrdinaSync.MeetupApp.Request.LoginRequest;
import OrdinaSync.MeetupApp.Response.LoginResponse;
import OrdinaSync.MeetupApp.Service.IUserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserService implements IUserService {

    private final UserRepository userRepository;
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByNameAndPassword(loginRequest.name, loginRequest.password);
        if(user != null){
            return new LoginResponse(user.name);
        }
        else{
            return null;
        }
    }
}