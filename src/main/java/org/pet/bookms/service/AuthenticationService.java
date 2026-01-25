package org.pet.bookms.service;

import lombok.RequiredArgsConstructor;
import org.pet.bookms.dto.LoginRequest;
import org.pet.bookms.dto.LoginResponse;
import org.pet.bookms.dto.RegisterRequest;
import org.pet.bookms.database.entity.Role;
import org.pet.bookms.database.entity.User;
import org.pet.bookms.database.repository.UserRepository;
import org.pet.bookms.security.jwt.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public User register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalStateException("User with this email already exists");
        }

        var user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .enabled(true)
                .build();

        return userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {
        var user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalStateException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalStateException("Invalid credentials");
        }

        String token = jwtService.generateToken(user);
//        return new LoginResponse(user.getId(), user.getEmail(), token);
        return new LoginResponse(token);
    }
}
