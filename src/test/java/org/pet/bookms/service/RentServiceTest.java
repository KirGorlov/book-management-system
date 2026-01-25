package org.pet.bookms.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pet.bookms.database.entity.Book;
import org.pet.bookms.database.entity.Rent;
import org.pet.bookms.database.entity.RentStatus;
import org.pet.bookms.database.entity.User;
import org.pet.bookms.database.repository.BookRepository;
import org.pet.bookms.database.repository.RentRepository;
import org.pet.bookms.database.repository.UserRepository;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RentServiceTest {

    @Mock
    private RentRepository rentRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private RentService rentService;

    private User user;
    private Book book;

    private void mockUserAndBook(User user, Book book) {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
    }

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .build();
        book = Book.builder()
                .id(1L)
                .build();
    }

    @Test
    void isRentBookSuccessful() {
        book.setAvailableCopies(3);
        book.setTotalCopies(3);

        mockUserAndBook(user, book);

        when(rentRepository.countByUserAndStatus(user, RentStatus.ACTIVE))
                .thenReturn(0L);
        when(rentRepository.existsByUserAndBookAndStatus(
                user,
                book,
                RentStatus.ACTIVE)).thenReturn(false);
        when(rentRepository.save(any(Rent.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Rent rent = rentService.rentBook(1L, 1L, 7);

        assertNotNull(rent);
        assertEquals(RentStatus.ACTIVE, rent.getStatus());
        assertEquals(2, book.getAvailableCopies());

        verify(rentRepository).save(any(Rent.class));
    }

    @Test
    void throwExceptionWhenRentLimitExceeded() {
        book.setAvailableCopies(1);

        mockUserAndBook(user, book);

        when(rentRepository.countByUserAndStatus(user, RentStatus.ACTIVE))
                .thenReturn(5L);

        assertThrows(IllegalStateException.class, () ->
                rentService.rentBook(1L, 1L, 7));

        verify(rentRepository, never()).save(any());
    }

    @Test
    void throwExceptionWhenBookUnavailable() {
        book.setAvailableCopies(0);

        mockUserAndBook(user, book);

        assertThrows(IllegalStateException.class, () ->
                rentService.rentBook(1L, 1L, 7));
    }

    @Test
    void notAllowDuplicateActiveRent() {
        book.setAvailableCopies(1);

        mockUserAndBook(user, book);

        when(rentRepository.countByUserAndStatus(user, RentStatus.ACTIVE))
                .thenReturn(0L);
        when(rentRepository.existsByUserAndBookAndStatus(user, book, RentStatus.ACTIVE))
                .thenReturn(true);

        assertThrows(IllegalStateException.class, () ->
                rentService.rentBook(1L, 1L, 7));
    }

    @Test
    void returnBookSuccessful() {
        book.setAvailableCopies(1);
        book.setTotalCopies(3);

        Rent rent = Rent.builder()
                .status(RentStatus.ACTIVE)
                .book(book)
                .dueDate(LocalDate.now().minusDays(1))
                .build();

        when(rentRepository.findById(1L)).thenReturn(Optional.of(rent));
        when(rentRepository.save(any(Rent.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Rent result = rentService.returnBook(1L);

        assertEquals(RentStatus.RETURNED, result.getStatus());
        assertNotNull(result.getReturnDate());
        assertEquals(2, book.getAvailableCopies());
        assertEquals(3, book.getTotalCopies());
    }

    @Test
    void throwExceptionWhenRentNotActive() {
        Rent rent = new Rent();
        rent.setStatus(RentStatus.RETURNED);

        when(rentRepository.findById(1L)).thenReturn(Optional.of(rent));

        assertThrows(IllegalStateException.class, () ->
                rentService.returnBook(1L));
    }

}