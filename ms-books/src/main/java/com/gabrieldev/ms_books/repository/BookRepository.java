package com.gabrieldev.ms_books.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabrieldev.ms_books.entities.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

}
