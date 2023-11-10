package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.request.LoginRequest;
import OrdinaSync.MeetupApp.response.LoginResponse;
import OrdinaSync.MeetupApp.response.UserResponse;

import java.util.List;

public interface IUserService{
    public List<UserResponse> getAll();
}