
package com.bank.Repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.Entity.Customer;


/**
 * CustomerRepository provides database access methods for Customer entities.
 * Spring Data JPA automatically generates the implementation at runtime.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    
//     Finds a customer by their email address. 
     
    Optional<Customer> findByEmail(String email);
}
