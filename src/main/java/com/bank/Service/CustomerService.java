
package com.bank.Service;

import com.bank.DTO.CustomerDTO;
import com.bank.Entity.Customer;

public interface CustomerService {

    Customer register(Customer customer);

//  CustomerDTO getCustomerDTO(Long id);
//  CustomerDTO getCustomerDTO();

    CustomerDTO getCustomerDTO(Long id);
}
