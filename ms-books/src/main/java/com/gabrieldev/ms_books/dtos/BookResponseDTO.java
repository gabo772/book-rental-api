package com.gabrieldev.ms_books.dtos;

import java.util.List;

public record BookResponseDTO(
			Integer id,
			String title,
			String description,
			String isbn,
			Integer publicationYear,
			String authorFullname,
			String bookType,
			List<String> copies
		) {

}
