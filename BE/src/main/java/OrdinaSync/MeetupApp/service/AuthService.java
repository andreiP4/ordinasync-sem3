package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.LoginRequest;
import OrdinaSync.MeetupApp.request.RegisterRequest;
import OrdinaSync.MeetupApp.response.LoginResponse;
import OrdinaSync.MeetupApp.response.RegisterResponse;

public interface AuthService {

    //Login
    LoginResponse login(LoginRequest loginRequest);
    //Register
    RegisterResponse register(RegisterRequest registerRequest);
}
