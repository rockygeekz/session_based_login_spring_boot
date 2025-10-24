package dev.rockygeekz.Spring.Security.basic.login.session.based.controller;

import dev.rockygeekz.Spring.Security.basic.login.session.based.dto.SignupRequest;
import dev.rockygeekz.Spring.Security.basic.login.session.based.model.AppUser;
import dev.rockygeekz.Spring.Security.basic.login.session.based.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        if (repo.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists!");
        }

        AppUser user = AppUser.builder()
                .username(req.getUsername())
                .password(encoder.encode(req.getPassword()))
                .role("ROLE_USER")
                .enabled(true)
                .build();

        repo.save(user);
        return ResponseEntity.ok("Signup successful! Go to /login");
    }

    @GetMapping("/home")
    public String home() {
        return "Hello, you are logged in!";
    }
}
