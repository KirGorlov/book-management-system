package org.pet.bookms.mapper;

import org.pet.bookms.dto.RentResponseDto;
import org.pet.bookms.entity.Rent;
import org.pet.bookms.entity.RentStatus;

import java.time.LocalDate;

public class RentMapper {

    public static RentResponseDto toDto(Rent rent) {
        return new RentResponseDto(
                rent.getId(),
                rent.getUser().getId(),
                rent.getBook().getId(),
                rent.getIssueDate(),
                rent.getDueDate(),
                rent.getReturnDate(),
                rent.getStatus(),
                (rent.getStatus() == RentStatus.ACTIVE
                && rent.getDueDate().isBefore(LocalDate.now()))
        );
    }
}
