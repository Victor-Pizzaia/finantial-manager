package com.finantial.manager.transaction.infrastructure;

import com.finantial.manager.transaction.domain.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
}
