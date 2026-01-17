package org.pet.bookms.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.dto.BookRequestDto;
import org.pet.bookms.dto.BookResponseDto;
import org.pet.bookms.entity.Author;
import org.pet.bookms.entity.Book;
import org.pet.bookms.entity.BookStatus;
import org.pet.bookms.repository.AuthorRepository;
import org.pet.bookms.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Transactional(readOnly = true)
    public List<BookResponseDto> searchBooks(Long authorId,
                                             String genre,
                                             Boolean available) {
        return bookRepository.findByFilters(authorId, genre, available)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    public BookResponseDto createBook(BookRequestDto dto) {
        var authors = new HashSet<>(authorRepository.findAllById(dto.getAuthorIds()));

        var book = Book.builder()
                .title(dto.getTitle())
                .genre(dto.getGenre())
                .publicationYear(dto.getPublicationYear())
                .totalCopies(dto.getTotalCopies())
                .availableCopies(dto.getTotalCopies())
                .status(BookStatus.AVAILABLE)
                .authors(authors)
                .build();

        Book saved = bookRepository.save(book);
        return mapToDto(saved);
    }

    public Set<BookResponseDto> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toSet());
    }

    public BookResponseDto getBookById(Long id) {
        var book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        return mapToDto(book);
    }

    public BookResponseDto updateBook(Long id, BookRequestDto dto) {
        var book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));

        book.setTitle(dto.getTitle());
        book.setGenre(dto.getGenre());
        book.setPublicationYear(dto.getPublicationYear());
        book.setTotalCopies(dto.getTotalCopies());
        book.setAvailableCopies(dto.getTotalCopies());
        book.setAuthors(new HashSet<>(
                authorRepository.findAllById(dto.getAuthorIds())));

        Book updated = bookRepository.save(book);
        return mapToDto(updated);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    private BookResponseDto mapToDto(Book book) {
        return BookResponseDto.builder()
                .id(book.getId())
                .title(book.getTitle())
                .genre(book.getGenre())
                .publicationYear(book.getPublicationYear())
                .totalCopies(book.getTotalCopies())
                .availableCopies(book.getAvailableCopies())
                .status(book.getStatus().name())
                .authors(book.getAuthors().stream()
                        .map(Author::getFullName)
                        .collect(Collectors.toSet()))
                .build();
    }

}


