package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "DTO for renting a book")
public record RentRequestDto(
        Long bookId,
        int rentalDays
) {
}
