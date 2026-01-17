package org.pet.bookms.controller;

import lombok.RequiredArgsConstructor;
import org.pet.bookms.dto.BookRequestDto;
import org.pet.bookms.dto.BookResponseDto;
import org.pet.bookms.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> searchBooks(
            @RequestParam(required = false) Long authorId,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Boolean available
    ) {
        return ResponseEntity.ok(
                bookService.searchBooks(authorId, genre, available)
        );
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(
            @RequestBody BookRequestDto dto) {
        return new ResponseEntity<>(
                bookService.createBook(dto),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<Set<BookResponseDto>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable Long id,
                                                      @RequestBody BookRequestDto dto) {
        return ResponseEntity.ok(bookService.updateBook(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

}
