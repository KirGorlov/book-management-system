package org.pet.bookms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.pet.bookms.database.entity.Book;
import org.pet.bookms.dto.BookRequestDto;
import org.pet.bookms.dto.BookResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "authors", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "availableCopies", ignore = true)
    Book toEntity(BookRequestDto dto);

    @Mapping(target = "authors",
            expression = "java(book.getAuthors().stream()" +
                         ".map(a -> a.getFullName())" +
                         ".collect(java.util.stream.Collectors.toSet()))")
    @Mapping(target = "status", source = "status")
    BookResponseDto toDto(Book book);

    List<BookResponseDto> toDtoList(List<Book> books);
}
