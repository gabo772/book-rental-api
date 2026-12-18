package com.gabrieldev.ms_books.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabrieldev.ms_books.entities.BookCopy;

public interface BookCopyRepository extends JpaRepository<BookCopy, Integer> {

	Optional<BookCopy> findFirstByBookIdOrderByIdDesc(Integer bookId);
}
