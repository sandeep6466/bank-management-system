
package com.bank.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bank.DTO.CustomerDTO;
import com.bank.Entity.Customer;
import com.bank.Repository.CustomerRepository;

import jakarta.transaction.Transactional;

/**
 * Implementation of CustomerService.
 */
@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Customer register (Customer customer) {
        // basic validation
        if (customer.getEmail() == null || customer.getPassword() == null) {
            throw new IllegalArgumentException("Email and password are required");
        }
        // encode password
        customer.setPassword(passwordEncoder.encode(customer.getPassword()));
        return repo.save(customer);
    }

    @Override
    public CustomerDTO getCustomerDTO(Long id) {

        Customer c = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerDTO dto = new CustomerDTO();

        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setEmail(c.getEmail());

        return dto;
    }
}
