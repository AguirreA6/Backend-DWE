package com.epw.activities.controller;

import com.epw.activities.dto.*;
import com.epw.activities.entity.AppUser;
import com.epw.activities.entity.Role;
import com.epw.activities.repository.AppUserRepository;
import com.epw.activities.security.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository userRepo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;

    public AuthController(AppUserRepository userRepo,
            PasswordEncoder encoder,
            AuthenticationManager authManager,
            JwtService jwtService) {
        this.userRepo    = userRepo;
        this.encoder     = encoder;
        this.authManager = authManager;
        this.jwtService  = jwtService;
    }

    // POST /api/auth/register
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
        if (userRepo.findByUsername(req.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username ya existe");
        }
        AppUser user = new AppUser();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));
        userRepo.save(user);

        String token = jwtService.generateToken(user.getUsername());
        return toAuthResponse(token, user);
    }

    // POST /api/auth/login
    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(), req.getPassword()));

        AppUser user = userRepo.findByUsername(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getUsername());
        return toAuthResponse(token, user);
    }

    // ---------------------------------------------------------------
    // Helpers
    // ---------------------------------------------------------------

    /** Convierte Role enum → id numérico que consume /api/menu/{roleId} */
    private static Long roleToId(Role role) {
        return role == Role.ADMIN ? 2L : 1L;
    }

    private static AuthResponse toAuthResponse(String token, AppUser user) {
        return new AuthResponse(
                token,
                user.getUsername(),
                user.getRole().name(),
                roleToId(user.getRole())
        );
    }
}