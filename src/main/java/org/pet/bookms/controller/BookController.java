package org.pet.bookms.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.dto.BookRequestDto;
import org.pet.bookms.dto.BookResponseDto;
import org.pet.bookms.mapper.BookMapper;
import org.pet.bookms.service.BookService;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Books", description = "Book catalog management")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;
    private final BookMapper bookMapper;

    @Operation(
            summary = "Get all books",
            description = "Return a list of all books by filter"
    )
    @PreAuthorize("hasAnyRole('USER', 'EMPLOYEE', 'ADMIN')")
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<BookResponseDto> getBooks(
            @RequestParam(required = false) Long authorId,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Boolean available
    ) {
        return bookService.findBooks(authorId, genre, available)
                .stream()
                .map(bookMapper::toDto)
                .toList();
    }

    @Operation(
            summary = "Create new book",
            description = "Add a new book (ADMIN only)"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponseDto createBook(@RequestBody BookRequestDto dto) {
        var savedBook = bookService.createBook(
                bookMapper.toEntity(dto),
                dto.getAuthorIds()
        );

        return bookMapper.toDto(savedBook);
    }

    @Operation(
            summary = "Get book by ID",
            description = "Returns a single book by its id"
    )
    @PreAuthorize("hasAnyRole('USER', 'EMPLOYEE', 'ADMIN')")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Cacheable(value = "books", key = "#id")
    public BookResponseDto getBookById(@PathVariable Long id) {
        return bookMapper.toDto(bookService.getBookById(id));
    }

    @Operation(
            summary = "Update book",
            description = "Update book info (ADMIN only)"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @CacheEvict(value = "books", key = "#id")
    public BookResponseDto updateBook(@PathVariable Long id,
                                      @RequestBody BookRequestDto dto) {
        var updatedBook = bookService.updateBook(
                id,
                bookMapper.toEntity(dto),
                dto.getAuthorIds()
        );

        return bookMapper.toDto(updatedBook);
    }

    @Operation(
            summary = "Delete book",
            description = "Delete book (ADMIN only)"
    )
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @CacheEvict(value = "books", allEntries = true)
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }

}
