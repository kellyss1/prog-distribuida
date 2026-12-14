package com.progamacion.distribuida.books.services.interfaces;

import com.progamacion.distribuida.books.dtos.BookDto;

import java.nio.channels.FileChannel;
import java.util.List;
import java.util.Optional;

public interface BookService {

     List<BookDto> findAll();

     BookDto findByOptional(String isbn);

     Optional<BookDto> findByIdOptional(String isbn);
}
