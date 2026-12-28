package com.example.telcoportal.service.implementations;

import com.example.telcoportal.entity.response.CustomerDto;
import com.example.telcoportal.repository.interfaces.CustomerRepository;
import com.example.telcoportal.service.interfaces.CustomerService;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
    public CustomerServiceImpl(CustomerRepository repository) { this.repository = repository; }
    public List<CustomerDto> getCustomers() { return repository.findAll(); }
    public Optional<CustomerDto> cariCustomer(String msisdn) { return repository.findByMsisdn(msisdn); }
}
