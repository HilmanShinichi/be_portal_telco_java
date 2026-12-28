package com.example.telcoportal.repository.interfaces;

import com.example.telcoportal.entity.response.CustomerDto;
import java.util.*;
public interface CustomerRepository {
    List<CustomerDto> findAll();
    Optional<CustomerDto> findByMsisdn(String msisdn);
}
