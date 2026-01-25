package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Schema(description = "DTO returned on successful login")
@Data
@AllArgsConstructor
public class LoginResponse {

//    @Schema(example = "1")
//    private Long userId;
//
//    @Schema(example = "user@gmail.com")
//    private String email;

    @Schema(example = "eyJhbGciOiJIUzI1NiJ9...")
    private String token;
}
