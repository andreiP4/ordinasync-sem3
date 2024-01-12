package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.response.UserResponse;

import java.util.List;

public interface UserService {
    public List<UserResponse> getAll();
    public List<UserResponse> getAllUsers();
}