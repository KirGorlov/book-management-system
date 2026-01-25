package org.pet.bookms.database.repository;

import org.pet.bookms.database.entity.Book;
import org.pet.bookms.database.entity.Rent;
import org.pet.bookms.database.entity.RentStatus;
import org.pet.bookms.database.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RentRepository extends JpaRepository<Rent, Long> {

    List<Rent> findByUser(User user);

    List<Rent> findByStatus(RentStatus status);

    long countByUserAndStatus(User user, RentStatus status);

    boolean existsByUserAndBookAndStatus(User user,
                                         Book book,
                                         RentStatus status);

    List<Rent> findByUserAndStatus(User user, RentStatus status);

    @Query("select r " +
           "from Rent r " +
           "where r.status = :status " +
           "and r.dueDate < :today")
    List<Rent> findOverdue(
            @Param("status") RentStatus status,
            @Param("today")LocalDate today);
}
