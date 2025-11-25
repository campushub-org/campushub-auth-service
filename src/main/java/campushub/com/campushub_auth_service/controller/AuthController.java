package campushub.com.campushub_auth_service.controller;

import campushub.com.campushub_auth_service.dto.LoginRequest;
import campushub.com.campushub_auth_service.dto.AuthResponse;
import campushub.com.campushub_auth_service.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
