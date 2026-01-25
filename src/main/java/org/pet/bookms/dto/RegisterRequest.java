package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(description = "DTO for user registration")
@Data
@AllArgsConstructor
public class RegisterRequest {

    @Schema(example = "user@gmail.com", description = "User email")
    @Email
    @NotBlank
    private String email;

    @Schema(example = "password123", description = "User password")
    @NotBlank
    @Size(min = 6)
    private String password;
}
