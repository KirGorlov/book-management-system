package org.pet.bookms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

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
