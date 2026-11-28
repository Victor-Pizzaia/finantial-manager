package com.finantial.manager.transaction.infrastructure;

import com.finantial.manager.transaction.domain.Installment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface InstallmentRepository extends JpaRepository<Installment, UUID> {
    List<Installment> findByTransactionIdOrderByNumberAsc(final UUID transactionId);
    void deleteAllByTransactionId(final UUID transactionId);
    boolean existsByTransactionId(final UUID transactionId);
}
