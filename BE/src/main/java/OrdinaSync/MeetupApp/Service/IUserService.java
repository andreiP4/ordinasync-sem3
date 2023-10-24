package OrdinaSync.MeetupApp.Service;

import OrdinaSync.MeetupApp.Request.LoginRequest;
import OrdinaSync.MeetupApp.Response.LoginResponse;

public interface IUserService{

    public LoginResponse login(LoginRequest loginRequest);
}