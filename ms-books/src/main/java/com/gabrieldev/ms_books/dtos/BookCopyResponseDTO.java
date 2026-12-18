package com.gabrieldev.ms_books.dtos;

public record BookCopyResponseDTO(
			Integer id,
			String inventoryCode,
			Integer bookId,
			String bookName
		) {

}
