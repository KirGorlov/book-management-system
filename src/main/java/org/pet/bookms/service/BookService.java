package org.pet.bookms.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.database.entity.Book;
import org.pet.bookms.database.entity.BookStatus;
import org.pet.bookms.database.repository.AuthorRepository;
import org.pet.bookms.database.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Transactional(readOnly = true)
    public List<Book> findBooks(Long authorId,
                                           String genre,
                                           Boolean available) {
        return bookRepository.findByFilters(authorId, genre, available);
    }

    public Book createBook(Book book, Set<Long> authorsIds) {
        var authors = new HashSet<>(authorRepository.findAllById(authorsIds));

        book.setAuthors(authors);
        book.setAvailableCopies(book.getTotalCopies());
        book.setStatus(BookStatus.AVAILABLE);

        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
    }

    public Book updateBook(Long id, Book updatedData, Set<Long> authorIds) {
        var book = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));

        book.setTitle(updatedData.getTitle());
        book.setGenre(updatedData.getGenre());
        book.setPublicationYear(updatedData.getPublicationYear());
        book.setTotalCopies(updatedData.getTotalCopies());
        book.setAvailableCopies(updatedData.getAvailableCopies());
        book.setAuthors(new HashSet<>(authorRepository.findAllById(authorIds)));

        return bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw new EntityNotFoundException("Book not found");
        }
        bookRepository.deleteById(id);
    }

}


