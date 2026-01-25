package org.pet.bookms.security.jwt;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pet.bookms.database.entity.Role;
import org.pet.bookms.database.entity.User;
import org.pet.bookms.security.UserDetailsImpl;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    private JwtService jwtService;
    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .email("test@example.com")
                .role(Role.USER)
                .build();
        JwtProperties properties = new JwtProperties();
        properties.setSecret("very-very-very-very-long-secret-key-12345678");
        properties.setExpirationMs(3600000);
        jwtService = new JwtService(properties);
    }

    @Test
    void isGenerateTokenAndExtractUsernameSuccessful() {
        String token = jwtService.generateToken(user);
        Long userIdFromToken = jwtService.extractUserId(token);

        assertThat(token).isNotBlank();
        assertThat(userIdFromToken).isEqualTo(1L);
        assertThat(jwtService.isTokenValid(token)).isTrue();
    }

    @Test
    void isTokenValidate() {
        UserDetailsImpl userDetails = new UserDetailsImpl(user);
        String token = jwtService.generateToken(user);

        boolean valid = jwtService.isTokenValid(token, userDetails);

        assertThat(valid).isTrue();
    }

}