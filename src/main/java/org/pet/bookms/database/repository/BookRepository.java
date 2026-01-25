package org.pet.bookms.database.repository;

import org.pet.bookms.database.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT DISTINCT b " +
           "FROM Book b " +
           "LEFT JOIN b.authors a " +
           "WHERE (:authorId IS NULL OR a.id = :authorId)" +
           "AND (:genre IS NULL OR b.genre = :genre)" +
           "AND (:available IS NULL OR b.availableCopies > 0)")
    List<Book> findByFilters(
            @Param("authorId") Long authorId,
            @Param("genre") String genre,
            @Param("available") Boolean available
    );

    @Query("""
        select distinct b
        from Book b
        left join fetch b.authors
        where b.id = :id
        """)
    Optional<Book> findById(@Param("id") Long id);
}
