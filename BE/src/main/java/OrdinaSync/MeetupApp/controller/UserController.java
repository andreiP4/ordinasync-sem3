package OrdinaSync.MeetupApp.controller;

import OrdinaSync.MeetupApp.request.UpdateUserDetailsRequest;
import OrdinaSync.MeetupApp.response.UserDetailsResponse;
import OrdinaSync.MeetupApp.response.UserResponse;
import OrdinaSync.MeetupApp.service.UserService;
import jakarta.persistence.EntityNotFoundException;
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
    private final UserService userService;


    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAll() {
        return ResponseEntity.ok().body(userService.getAll());
    }

    @GetMapping()
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok().body(userService.getAllUsers());
    }

    @PutMapping
    public ResponseEntity<String> updateUserDetails(@RequestBody UpdateUserDetailsRequest request){
        try{
            if(userService.UpdateUserDetails(request))
                return ResponseEntity.ok("success");
            else
                return ResponseEntity.badRequest().build();
        }
        catch (EntityNotFoundException exception){
            return ResponseEntity.badRequest().body(exception.getMessage());
        }
    }

    @GetMapping("/userDetails/{id}")
    public ResponseEntity<UserDetailsResponse> getUserDetails(@PathVariable("id") long id){
        try{
            return ResponseEntity.ok(userService.getUserDetails(id));
        }
        catch (EntityNotFoundException exception){
            return ResponseEntity.badRequest().build();
        }
    }

}