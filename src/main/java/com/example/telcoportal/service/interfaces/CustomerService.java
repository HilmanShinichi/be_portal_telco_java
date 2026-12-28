package com.example.telcoportal.service.interfaces;

import com.example.telcoportal.entity.response.CustomerDto;
import java.util.*;
public interface CustomerService {
    List<CustomerDto> getCustomers();
    Optional<CustomerDto> cariCustomer(String msisdn);
}
