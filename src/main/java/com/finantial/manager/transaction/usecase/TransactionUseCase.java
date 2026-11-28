package com.finantial.manager.transaction.usecase;

import com.finantial.manager.transaction.domain.EntireTransactionDTO;
import com.finantial.manager.transaction.domain.Transaction;
import com.finantial.manager.transaction.domain.TransactionRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TransactionUseCase {
    void registerTransaction(final TransactionRequestDTO transactionRequestDTO);
    Page<Transaction> findAllTransactions(final Pageable pageable);
    EntireTransactionDTO findTransactionById(final UUID transactionId);
    void deleteTransaction(final UUID transactionId);
    void payTransaction(final UUID transactionId);
}
