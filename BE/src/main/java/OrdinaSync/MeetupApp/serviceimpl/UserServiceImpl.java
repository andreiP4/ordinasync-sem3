package OrdinaSync.MeetupApp.serviceimpl;

import OrdinaSync.MeetupApp.repository.UserRepository;
import OrdinaSync.MeetupApp.response.UserResponse;
import OrdinaSync.MeetupApp.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream().map(UserConvertor::convert).toList();
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAllUsers().stream().map(UserConvertor::convert).toList();
    }
}