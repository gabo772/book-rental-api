package com.gabrieldev.ms_books.services;

import java.util.List;
import java.util.Optional;

import com.gabrieldev.ms_books.dtos.BookCopyResponseDTO;
import com.gabrieldev.ms_books.dtos.BookResponseDTO;
import com.gabrieldev.ms_books.entities.Book;
import com.gabrieldev.ms_books.entities.BookCopy;

public interface IBookService {
	
	
	List<BookResponseDTO> listAllBooks();
	
	BookResponseDTO listBookById(Integer id);
	
	BookCopyResponseDTO generateBookCopy(Integer id);

}
