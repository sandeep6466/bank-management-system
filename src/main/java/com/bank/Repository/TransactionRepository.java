
package com.bank.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.Entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // finds transactions by account number
    List<Transaction> findByAccount_Accountnumber(String accountnumber);

}
