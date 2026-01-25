package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "DTO for creating or updating an author")
@Data
public class AuthorRequestDto {

    String fullName;
    LocalDate birthDate;
}
