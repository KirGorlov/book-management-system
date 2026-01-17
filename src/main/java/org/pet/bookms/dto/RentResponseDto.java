package org.pet.bookms.dto;

import org.pet.bookms.entity.RentStatus;

import java.time.LocalDate;

public record RentResponseDto(
        Long id,
        Long userId,
        Long bookId,
        LocalDate issueDate,
        LocalDate dueDate,
        LocalDate returnDate,
        RentStatus status,
        boolean overdue
) {
}
