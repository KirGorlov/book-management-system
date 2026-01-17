package org.pet.bookms.dto;

public record RentRequestDto(
        Long userId,
        Long bookId,
        int rentalDays
) {
}
