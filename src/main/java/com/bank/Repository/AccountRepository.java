
package com.bank.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.Entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

    // finds customer by unique account number
    Optional<Account> findByAccountnumber(String accountnumber);

    // finds by customer id
    List<Account> findByCustomer_Id(long customerId);

}
