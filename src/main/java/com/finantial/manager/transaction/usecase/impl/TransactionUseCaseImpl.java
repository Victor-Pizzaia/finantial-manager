package com.finantial.manager.transaction.usecase.impl;

import com.finantial.manager.transaction.domain.Installment;
import com.finantial.manager.transaction.domain.Transaction;
import com.finantial.manager.transaction.domain.TransactionRequestDTO;
import com.finantial.manager.transaction.infrastructure.InstallmentRepository;
import com.finantial.manager.transaction.infrastructure.TransactionRepository;
import com.finantial.manager.transaction.usecase.TransactionUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
                transactionRequestDTO.createdDate()
        );

        var savedTransaction = transactionRepository.save(newTransaction);

        var installmentPlan = new Installment(
                savedTransaction.getId(),
                transactionRequestDTO.installments(),
                transactionRequestDTO.createdDate(),
                transactionRequestDTO.dueDate(),
                transactionRequestDTO.amount(),
                transactionRequestDTO.paidAmount(),
                transactionRequestDTO.isPaid()
        ).generateInstallmentPlan();

        installmentRepository.saveAll(installmentPlan);
    }

    @Override
    public Page<Transaction> findAllTransactions(final Pageable pageable) {
        return transactionRepository.findAll(pageable);
    }
}
