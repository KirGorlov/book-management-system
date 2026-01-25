package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Schema(description = "DTO representing a book")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRequestDto {

    private String title;
    private String genre;
    private Integer publicationYear;
    private Integer totalCopies;
    private Set<Long> authorIds;
}
