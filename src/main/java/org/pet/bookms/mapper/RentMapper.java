package org.pet.bookms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.pet.bookms.database.entity.Rent;
import org.pet.bookms.database.entity.RentStatus;
import org.pet.bookms.dto.RentResponseDto;

import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "spring")
public interface RentMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "bookId", source = "book.id")
    @Mapping(target = "overdue", expression = "java(isOverdue(rent))")
    RentResponseDto toDto(Rent rent);

    List<RentResponseDto> toDtoList(List<Rent> rents);

    default boolean isOverdue(Rent rent) {
        return rent.getStatus() == RentStatus.ACTIVE
                && rent.getDueDate().isBefore(LocalDate.now());
    }
}
