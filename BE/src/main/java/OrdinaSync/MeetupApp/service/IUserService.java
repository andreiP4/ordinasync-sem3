package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.response.UserResponse;

import java.util.List;

public interface IUserService{
    public List<UserResponse> getAll();
}