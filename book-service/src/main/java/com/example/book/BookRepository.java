package com.example.book;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Example of pessimistic lock usage, though for simple read it might be
    // overkill,
    // strictly following the 'Implement Repository with Locking' instruction.
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Book> findWithLockingById(Long id);
}
