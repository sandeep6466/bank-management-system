
package com.bank.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.Entity.Account;
import com.bank.Entity.Transaction;
import com.bank.Repository.AccountRepository;
import com.bank.Repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
/**
 * TransactionService handles all transaction-related business logic,
 * such as deposits, withdrawals, transfers, and fetching transaction history.
 */
@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    /**
     * Deposits a given amount into the specified account.
     *
     * @param accountNumber the account number to deposit into
     * @param amount the amount to deposit
     * @return the saved Transaction record
     */
    public Transaction deposit(String accountNumber, Double amount) {
        Optional<Account> optionalAccount = accountRepository.findByAccountnumber(accountNumber);

        if (optionalAccount.isEmpty()) {
            throw new RuntimeException("Account not found");
        }

        Account account = optionalAccount.get();

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setType("Deposit");
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }
    /**
     * Withdraws a given amount from the specified account.
     *
     * @param accountNumber the account number to withdraw from
     * @param amount the amount to withdraw
     * @return the saved Transaction record
     */
    public Transaction withdraw(String accountNumber, Double amount) {
        Optional<Account> optionalAccount = accountRepository.findByAccountnumber(accountNumber);

        if (optionalAccount.isEmpty()) {
            throw new RuntimeException("Account not found");
        }

        if (amount == null || amount <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        Account account = optionalAccount.get();

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setType("Withdraw");
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    /**
     * Transfers funds between two accounts.
     *
     * @param fromAccountNumber sender's account number
     * @param toAccountNumber receiver's account number
     * @param amount amount to transfer
     * @return the saved Transaction record for the sender
     */
    public Transaction transfer(String fromAccountNumber, String toAccountNumber, Double amount) {
        Optional<Account> optionalSender = accountRepository.findByAccountnumber(fromAccountNumber);
        Optional<Account> optionalReceiver = accountRepository.findByAccountnumber(toAccountNumber);

        if (optionalSender.isEmpty() || optionalReceiver.isEmpty()) {
            throw new RuntimeException("Invalid account number(s)");
        }

        if (amount == null || amount <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        Account sender = optionalSender.get();
        Account receiver = optionalReceiver.get();

        if (sender.getId() == receiver.getId()) {
            throw new RuntimeException("Cannot transfer to the same account");
        }

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance in sender account");
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepository.save(sender);
        accountRepository.save(receiver);

        Transaction transaction = new Transaction();
        transaction.setAccount(sender);
        transaction.setType("Transfer");
        transaction.setAmount(amount);
        transaction.setTransactionDate(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    /**
     * Fetches all transactions linked to a specific account number.
     *
     * @param accountNumber the account number
     * @return list of transactions for that account
     */
    public List<Transaction> getTransactionsByAccountNumber(String accountNumber) {
        return transactionRepository.findByAccount_Accountnumber(accountNumber);
    }
}
