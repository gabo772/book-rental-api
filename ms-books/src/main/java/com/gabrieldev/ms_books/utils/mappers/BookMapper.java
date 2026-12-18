package com.gabrieldev.ms_books.utils.mappers;

import java.util.stream.Collectors;

import com.gabrieldev.ms_books.dtos.BookCopyResponseDTO;
import com.gabrieldev.ms_books.dtos.BookResponseDTO;
import com.gabrieldev.ms_books.entities.Book;
import com.gabrieldev.ms_books.entities.BookCopy;

public class BookMapper {
	
	
	public static BookResponseDTO toBookResponseDTO(Book book) {
		return new BookResponseDTO(
					book.getId(),
					book.getTitle(),
					book.getDescription(),
					book.getIsbn(),
					book.getPublicationYear(),
					book.getAuthor().getFirstName()+" "+book.getAuthor().getLastName(),
					book.getBookType().getName(),
					book.getCopies().stream().map(BookCopy::getInventoryCode).collect(Collectors.toList())
					
				);
	}
	
	public static BookCopyResponseDTO toBookCopyResponseDTO(BookCopy bookCopy) {
		return new BookCopyResponseDTO(
					bookCopy.getId(),
					bookCopy.getInventoryCode(),
					bookCopy.getBook().getId(),
					bookCopy.getBook().getTitle()
				);
	}

}
