package com.example.telcoportal.repository.implementations;

import com.example.telcoportal.entity.response.CustomerDto;
import com.example.telcoportal.repository.interfaces.CustomerRepository;
import com.example.telcoportal.repository.PortalRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public class CustomerRepositoryImpl implements CustomerRepository {
    private final PortalRepository store;
    public CustomerRepositoryImpl(PortalRepository store) { this.store = store; }
    public List<CustomerDto> findAll() { return store.customers(); }
    public Optional<CustomerDto> findByMsisdn(String msisdn) {
        return findAll().stream().filter(c -> c.msisdn().equals(msisdn)).findFirst();
    }
}
