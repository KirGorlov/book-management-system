package org.pet.bookms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.pet.bookms.database.entity.Author;
import org.pet.bookms.dto.AuthorRequestDto;
import org.pet.bookms.dto.AuthorResponseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {

    @Mapping(target = "books", ignore = true)
    Author toEntity(AuthorRequestDto dto);

    AuthorResponseDto toDto(Author author);

    List<AuthorResponseDto> toDtoList(List<Author> authors);
}
