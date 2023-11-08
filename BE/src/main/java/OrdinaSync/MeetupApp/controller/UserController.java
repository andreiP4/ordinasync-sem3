package OrdinaSync.MeetupApp.controller;

import OrdinaSync.MeetupApp.entity.UserEntity;
import OrdinaSync.MeetupApp.request.LoginRequest;
import OrdinaSync.MeetupApp.request.RegisterRequest;
import OrdinaSync.MeetupApp.response.LoginResponse;
import OrdinaSync.MeetupApp.response.RegisterResponse;
import OrdinaSync.MeetupApp.response.UserResponse;
import OrdinaSync.MeetupApp.service.IUserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Collections;
import java.util.List;

@AllArgsConstructor
@Controller
@RequestMapping("/users")
public class UserController{
    private final IUserService userService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
        LoginResponse response = userService.login(request);
        if(response != null){
            return ResponseEntity.ok(response);
        }
        else {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping()
    public ResponseEntity<List<UserResponse>> getAll() {
        return ResponseEntity.ok().body(Collections.unmodifiableList(userService.getAll()));
    }

}