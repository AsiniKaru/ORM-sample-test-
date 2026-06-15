package lk.ijse.test.service;

import lk.ijse.test.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {
    void saveCustomer(CustomerDTO customerDTO);
    List<CustomerDTO> getCustomers();
    void updateCustomer(CustomerDTO customerDTO);
}
