package OrdinaSync.MeetupApp.controller;

import OrdinaSync.MeetupApp.response.UserResponse;
import OrdinaSync.MeetupApp.service.IUserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@Controller
@RequestMapping("/users")
//@CrossOrigin(origins = "http://localhost:5173/scheduler", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class UserController{
    private final IUserService userService;


    @GetMapping()
    public ResponseEntity<List<UserResponse>> getAll() {
        return ResponseEntity.ok().body(userService.getAll());
    }

}