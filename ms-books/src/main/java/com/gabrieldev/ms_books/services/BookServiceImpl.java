package com.gabrieldev.ms_books.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gabrieldev.ms_books.dtos.BookCopyResponseDTO;
import com.gabrieldev.ms_books.dtos.BookResponseDTO;
import com.gabrieldev.ms_books.entities.Book;
import com.gabrieldev.ms_books.entities.BookCopy;
import com.gabrieldev.ms_books.exceptions.BookNotFoundException;
import com.gabrieldev.ms_books.repository.BookCopyRepository;
import com.gabrieldev.ms_books.repository.BookRepository;
import com.gabrieldev.ms_books.utils.mappers.BookMapper;

@Service
public class BookServiceImpl implements IBookService {

	private final BookRepository bookRepository;
	private final BookCopyRepository bookCopyRepository;
	
	public BookServiceImpl(BookRepository bookRepository,BookCopyRepository bookCopyRepository) {
		this.bookRepository=bookRepository;
		this.bookCopyRepository=bookCopyRepository;
	}
	
	@Override
	public List<BookResponseDTO> listAllBooks() {
		// TODO Auto-generated method stub
		return bookRepository.findAll().stream().map(BookMapper::toBookResponseDTO).collect(Collectors.toList());
	}

	@Override
	public BookCopyResponseDTO generateBookCopy(Integer id) {
		// TODO Auto-generated method stub
		// generar nueva copia del libro usando como
		// código de inventario [2 primeras letras del titulo + 
		// primera letra del nombre del autor + primera letra 
		// del primer apellido del autor +año de publicacion + _ +
		// dos digitos que indican el numero de copia ej ( 01)]
		// ej ( cod: CGG1967_01)
		Book book=bookRepository.findById(id).orElseThrow(()->new BookNotFoundException(id));
		Optional<BookCopy> optBookCopy=bookCopyRepository.findFirstByBookIdOrderByIdDesc(id);
		Integer numeroUltimaCopia=0;
		if(optBookCopy.isPresent()) {
			String lastInventoryCode=optBookCopy
	                .map(BookCopy::getInventoryCode)
	                .orElseThrow(()->new BookNotFoundException(id));
			// crear excepcion para cuando no encuentre una copia de un libro
			numeroUltimaCopia=Integer.parseInt(lastInventoryCode.substring(lastInventoryCode.length()-2));
		}
		
		String cod1=book.getTitle().substring(0, 2).toUpperCase();
		String cod2=book.getAuthor().getFirstName().substring(0, 1).toUpperCase();
		String cod3=book.getAuthor().getLastName().substring(0,1).toUpperCase();
		String pubYear=book.getPublicationYear()+"_";
		String numCopia = String.format("%02d", numeroUltimaCopia+1);
		BookCopy bookCopy=new BookCopy();
		bookCopy.setInventoryCode(cod1+cod2+cod3+pubYear+numCopia);
		bookCopy.setBook(book);
		
	
		return BookMapper.toBookCopyResponseDTO(bookCopyRepository.save(bookCopy));
	}

	@Override
	public BookResponseDTO listBookById(Integer id) {
		BookResponseDTO bookResp=BookMapper.toBookResponseDTO(bookRepository.findById(id).orElseThrow(()->new BookNotFoundException(id)));
		return bookResp;
		
	}

}
