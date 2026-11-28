package com.finantial.manager.transaction.usecase.impl;

import com.finantial.manager.transaction.domain.EntireTransactionDTO;
import com.finantial.manager.transaction.domain.Installment;
import com.finantial.manager.transaction.domain.Transaction;
import com.finantial.manager.transaction.domain.TransactionRequestDTO;
import com.finantial.manager.transaction.exception.TransactionAlreadyPaidException;
import com.finantial.manager.transaction.exception.TransactionNotReadyForPaymentException;
import com.finantial.manager.transaction.infrastructure.InstallmentRepository;
import com.finantial.manager.transaction.infrastructure.TransactionRepository;
import com.finantial.manager.transaction.usecase.TransactionUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionUseCaseImpl implements TransactionUseCase {

    private final TransactionRepository transactionRepository;
    private final InstallmentRepository installmentRepository;

    @Override
    @Transactional
    public void registerTransaction(final TransactionRequestDTO transactionRequestDTO) {
        Transaction newTransaction = new Transaction(
                transactionRequestDTO.description(),
                transactionRequestDTO.recurrence(),
                transactionRequestDTO.amount(),
                transactionRequestDTO.installments(),
                transactionRequestDTO.categoryId(),
                transactionRequestDTO.createdDate(),
                transactionRequestDTO.isFinished()
        );

        var savedTransaction = transactionRepository.save(newTransaction);

        if (transactionRequestDTO.installments() > 1) {
            var installmentPlan = new Installment(
                    savedTransaction.getId(),
                    transactionRequestDTO.installments(),
                    transactionRequestDTO.createdDate(),
                    transactionRequestDTO.dueDate(),
                    transactionRequestDTO.amount(),
                    transactionRequestDTO.paidAmount(),
                    transactionRequestDTO.isPaid()
            ).generateInstallmentPlan(transactionRequestDTO.isFinished());

            installmentRepository.saveAll(installmentPlan);
        }
    }

    @Override
    @Transactional(readOnly = true)
    // ToDo - change this to a DTO instead the entity
    public Page<Transaction> findAllTransactions(final Pageable pageable) {
        return transactionRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public EntireTransactionDTO findTransactionById(final UUID transactionId) {
        var transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + transactionId));
        var installments = installmentRepository.findByTransactionIdOrderByNumberAsc(transactionId);
        return EntireTransactionDTO.createNewEntireTransactionDTO(transaction, installments);
    }

    @Override
    @Transactional
    public void deleteTransaction(final UUID transactionId) {
        installmentRepository.deleteAllByTransactionId(transactionId);
        transactionRepository.deleteById(transactionId);
    }

    @Override
    @Transactional
    public void payTransaction(final UUID transactionId) {
        var hasAtLeastOneInstallment = installmentRepository.existsByTransactionId(transactionId);
        if (hasAtLeastOneInstallment) {
            throw new TransactionNotReadyForPaymentException(transactionId);
        }
        var transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + transactionId));

        if (transaction.getIsFinished()) {
            throw new TransactionAlreadyPaidException(transactionId);
        }
        transaction.setIsFinished(Boolean.TRUE);

        transactionRepository.save(transaction);
    }
}
