package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.pet.bookms.database.entity.Role;

@Schema(description = "DTO returned when fetching a user")
@Data
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String email;
    private Role role;
    boolean enabled;
}
