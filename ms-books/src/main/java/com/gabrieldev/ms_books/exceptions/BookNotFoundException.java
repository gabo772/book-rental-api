package com.gabrieldev.ms_books.exceptions;

public class BookNotFoundException extends RuntimeException {
	public BookNotFoundException(Integer id) {
        super("No se encontró el libro con el ID: " + id);
    }
}
