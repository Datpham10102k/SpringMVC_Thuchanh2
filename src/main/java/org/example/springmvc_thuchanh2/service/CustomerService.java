package org.example.springmvc_thuchanh2.service;

import org.example.springmvc_thuchanh2.model.Customer;
import java.util.List;

public interface CustomerService {
    List<Customer> findAll();

    Customer findById(int id);

}
