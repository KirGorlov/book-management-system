package org.pet.bookms.database.repository;

import org.pet.bookms.database.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
