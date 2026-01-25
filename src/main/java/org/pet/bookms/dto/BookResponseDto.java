package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Schema(description = "DTO returned when fetching a book")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponseDto {
    private Long id;
    private String title;
    private String genre;
    private Integer publicationYear;
    private Integer totalCopies;
    private Integer availableCopies;
    private String status;
    private Set<String> authors;
}
