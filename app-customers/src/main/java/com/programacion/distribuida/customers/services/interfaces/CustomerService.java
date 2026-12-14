package com.programacion.distribuida.customers.services.interfaces;

import com.programacion.distribuida.customers.dtos.BookDto;
import com.programacion.distribuida.customers.dtos.CustomerDto;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    List<CustomerDto> findAll();

    Optional<CustomerDto> findByIdOptional(Integer id);

    CustomerDto create(CustomerDto customerDto);

    Optional<CustomerDto> update(Integer id, CustomerDto customerDto);

    boolean delete(Integer id);

    List<BookDto> findAvailableBooks();

    BookDto findBookByIsbn(String isbn);
}
