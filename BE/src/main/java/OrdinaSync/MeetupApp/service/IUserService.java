package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.LoginRequest;
import OrdinaSync.MeetupApp.response.LoginResponse;

public interface IUserService{

    public LoginResponse login(LoginRequest loginRequest);
}