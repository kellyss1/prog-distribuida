package com.programacion.distribuida.customers.services.impl;

import com.programacion.distribuida.customers.clients.BookRestClient;
import com.programacion.distribuida.customers.db.Customer;
import com.programacion.distribuida.customers.dtos.BookDto;
import com.programacion.distribuida.customers.dtos.CustomerDto;
import com.programacion.distribuida.customers.repo.CustomerRepository;
import com.programacion.distribuida.customers.services.interfaces.CustomerService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional
public class CustomerServiceImpl implements CustomerService {

    final CustomerRepository customerRepository;
    final BookRestClient bookRestClient;

    @Inject
    public CustomerServiceImpl(CustomerRepository customerRepository,
                               @RestClient BookRestClient bookRestClient) {
        this.customerRepository = customerRepository;
        this.bookRestClient = bookRestClient;
    }

    private CustomerDto toDto(Customer customer) {
        return CustomerDto.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .version(customer.getVersion())
                .build();
    }

    private Customer toEntity(CustomerDto dto) {
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setVersion(dto.getVersion() != null ? dto.getVersion() : 1);
        return customer;
    }

    @Override
    public List<CustomerDto> findAll() {
        return customerRepository.streamAll()
                .map(this::toDto)
                .toList();
    }

    @Override
    public Optional<CustomerDto> findByIdOptional(Integer id) {
        return customerRepository.findByIdOptional(id)
                .map(this::toDto);
    }

    @Override
    public CustomerDto create(CustomerDto customerDto) {
        Customer customer = toEntity(customerDto);
        customerRepository.persist(customer);
        return toDto(customer);
    }

    @Override
    public Optional<CustomerDto> update(Integer id, CustomerDto customerDto) {
        return customerRepository.findByIdOptional(id)
                .map(customer -> {
                    customer.setName(customerDto.getName());
                    customer.setEmail(customerDto.getEmail());
                    if (customerDto.getVersion() != null) {
                        customer.setVersion(customerDto.getVersion());
                    }
                    customerRepository.persist(customer);
                    return toDto(customer);
                });
    }

    @Override
    public boolean delete(Integer id) {
        return customerRepository.deleteById(id);
    }

    @Override
    public List<BookDto> findAvailableBooks() {
        return bookRestClient.findAll();
    }

    @Override
    public BookDto findBookByIsbn(String isbn) {
        return bookRestClient.findById(isbn);
    }
}
