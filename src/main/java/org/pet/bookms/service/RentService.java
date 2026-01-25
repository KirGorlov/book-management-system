package org.pet.bookms.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.pet.bookms.database.entity.Book;
import org.pet.bookms.database.entity.BookStatus;
import org.pet.bookms.database.entity.Rent;
import org.pet.bookms.database.entity.RentStatus;
import org.pet.bookms.database.repository.BookRepository;
import org.pet.bookms.database.repository.RentRepository;
import org.pet.bookms.database.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@RequiredArgsConstructor
@Service
public class RentService {

    private static final int MAX_ACTIVE_RENTS = 5;

    private final RentRepository rentRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    @Transactional
    public Rent rentBook(Long userId, Long bookId, int rentalDays) {

        var user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        if (!user.isEnabled()) {
            throw new IllegalStateException("User is blocked");
        }

        var book = bookRepository.findById(bookId)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
        if (book.getAvailableCopies() <= 0) {
            throw new IllegalStateException("Book is not available");
        }

        long activeRents = rentRepository.countByUserAndStatus(user, RentStatus.ACTIVE);
        if (activeRents >= MAX_ACTIVE_RENTS) {
            throw new IllegalStateException("User reached rent limit");
        }

        boolean alreadyRented = rentRepository.existsByUserAndBookAndStatus(
                user, book, RentStatus.ACTIVE
        );
        if (alreadyRented) {
            throw new IllegalStateException("User already rented this book");
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        if (book.getAvailableCopies() == 0) {
            book.setStatus(BookStatus.UNAVAILABLE);
        }

        bookRepository.save(book);

        var rent = Rent.builder()
                .user(user)
                .book(book)
                .issueDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(rentalDays))
                .status(RentStatus.ACTIVE)
                .build();

        return rentRepository.save(rent);
    }

    @Transactional
    public Rent returnBook(Long rentId) {
        var rent = rentRepository.findById(rentId)
                .orElseThrow(() -> new EntityNotFoundException("Rent not found"));

        if (rent.getStatus() != RentStatus.ACTIVE) {
            throw new IllegalStateException("Rent is not active");
        }

        boolean overdue = rent.getDueDate().isBefore(LocalDate.now());

        rent.setReturnDate(LocalDate.now());

//        if (rent.getReturnDate().isAfter(rent.getDueDate())) {
//            rent.setStatus(RentStatus.OVERDUE);
//        } else {
//            rent.setStatus(RentStatus.RETURNED);
//        }

        rent.setStatus(RentStatus.RETURNED);

        Book book = rent.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        book.setStatus(BookStatus.AVAILABLE);

        bookRepository.save(book);

        return rentRepository.save(rent);
    }

    @Transactional(readOnly = true)
    public List<Rent> getUserRents(Long userId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return rentRepository.findByUser(user);
    }

    @Transactional(readOnly = true)
    public List<Rent> getOverdueRents() {
        return rentRepository.findOverdue(RentStatus.ACTIVE, LocalDate.now());
    }
}
