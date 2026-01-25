package org.pet.bookms.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.pet.bookms.database.entity.RentStatus;

import java.time.LocalDate;

@Schema(description = "DTO returned for a rent")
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
