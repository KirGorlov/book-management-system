package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "DTO returned when fetching an author")
@Data
@AllArgsConstructor
public class AuthorResponseDto {

    Long id;
    String fullName;
    LocalDate birthDate;
}
