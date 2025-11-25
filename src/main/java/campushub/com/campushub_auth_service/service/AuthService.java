package campushub.com.campushub_auth_service.service;

import campushub.com.campushub_auth_service.client.UserClient;
import campushub.com.campushub_auth_service.dto.AuthResponse;
import campushub.com.campushub_auth_service.dto.LoginRequest;
import campushub.com.campushub_auth_service.dto.UserDto;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserClient userClient;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserClient userClient,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userClient = userClient;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse login(LoginRequest request) {

        // 1. Récupérer l'utilisateur depuis le user-service
        UserDto user = userClient.getUserByEmail(request.getEmail());

        if (user == null) {
            throw new RuntimeException("Utilisateur introuvable");
        }

        // 2. Vérifier le mot de passe
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }

        // 3. Générer le token
        String token = jwtService.generateToken(user);

        return new AuthResponse(token, "Connexion réussie");
    }
}
