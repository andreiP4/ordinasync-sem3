package OrdinaSync.MeetupApp.controller;

import OrdinaSync.MeetupApp.request.LoginRequest;
import OrdinaSync.MeetupApp.request.RegisterRequest;
import OrdinaSync.MeetupApp.response.LoginResponse;
import OrdinaSync.MeetupApp.response.RegisterResponse;
import OrdinaSync.MeetupApp.service.AuthService;
import jakarta.annotation.security.RolesAllowed;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping(value = "/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @RolesAllowed("ADMIN")
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@RequestBody RegisterRequest registerRequest) {
        return ResponseEntity.ok(authService.register(registerRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
