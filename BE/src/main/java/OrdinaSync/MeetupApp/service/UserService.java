package OrdinaSync.MeetupApp.service;

import OrdinaSync.MeetupApp.request.UpdateUserDetailsRequest;
import OrdinaSync.MeetupApp.response.UserDetailsResponse;
import OrdinaSync.MeetupApp.response.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> getAll();
    List<UserResponse> getAllUsers();
    UserDetailsResponse getUserDetails(long id);
    boolean UpdateUserDetails (UpdateUserDetailsRequest updateUserDetailsRequest);

}