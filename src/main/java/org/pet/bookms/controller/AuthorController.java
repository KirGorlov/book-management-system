package org.pet.bookms.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.database.entity.Author;
import org.pet.bookms.dto.AuthorRequestDto;
import org.pet.bookms.dto.AuthorResponseDto;
import org.pet.bookms.mapper.AuthorMapper;
import org.pet.bookms.service.AuthorService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Authors", description = "Author catalog management")
@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;
    private final AuthorMapper authorMapper;

    @Operation(
            summary = "Create author",
            description = "Add a new author (ADMIN only)"
    )
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthorResponseDto createAuthor(@RequestBody AuthorRequestDto dto) {
        Author author = authorMapper.toEntity(dto);

        return authorMapper.toDto(authorService.createAuthor(author));
    }

    @Operation(
            summary = "Get all authors",
            description = "Retrieve all authors (ADMIN only)"
    )
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.OK)
    public List<AuthorResponseDto> getAllAuthors() {
        return authorService.getAllAuthors()
                .stream()
                .map(authorMapper::toDto)
                .toList();
    }

    @Operation(
            summary = "Get author by ID",
            description = "Return author by its id (ADMIN only)"
    )
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.OK)
    public AuthorResponseDto getAuthorById(@PathVariable Long id) {
        return authorMapper.toDto(authorService.getAuthorById(id));
    }

    @Operation(
            summary = "Update author",
            description = "Update author info (ADMIN only)"
    )
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.OK)
    public AuthorResponseDto updateAuthor(@PathVariable Long id,
                                          @RequestBody AuthorRequestDto dto) {
        return authorMapper.toDto(
                authorService.updateAuthor(
                        id,
                        authorMapper.toEntity(dto)
                ));
    }

    @Operation(
            summary = "Delete author",
            description = "Delete author (ADMIN only)"
    )
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
    }

}
