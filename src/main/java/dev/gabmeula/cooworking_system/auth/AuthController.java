package dev.gabmeula.cooworking_system.auth;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.gabmeula.cooworking_system.auth.dto.LoginRequestDTO;
import dev.gabmeula.cooworking_system.auth.dto.RegisterRequestDTO;
import dev.gabmeula.cooworking_system.auth.dto.UserResponseDTO;
import dev.gabmeula.cooworking_system.auth.usecase.CreateAccountWithOrganization;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final CreateAccountWithOrganization createAccountWithOrganization;

    public AuthController(CreateAccountWithOrganization createAccountWithOrganization) {
        this.createAccountWithOrganization = createAccountWithOrganization;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequestDTO loginRequest) {
        // Implement login logic here (e.g., authenticate user, generate JWT token)
        return "Login successful! (This is a placeholder response)";
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String, UserResponseDTO>> register(@RequestBody RegisterRequestDTO registerRequest) {

        UserResponseDTO userResponse = createAccountWithOrganization.execute(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("data", userResponse));
    }

}
