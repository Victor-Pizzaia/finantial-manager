package com.finantial.manager.transaction.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record EntireTransactionDTO(
        String description,
        Recurrence recurrence,
        BigDecimal amount,
        short installments,
        UUID categoryId,
        List<InstallmentDTO> installmentPlan,
        LocalDateTime createdAt,
        Boolean isFinished
) {
    public static EntireTransactionDTO createNewEntireTransactionDTO(final Transaction transaction, final List<Installment> installments) {
        return new EntireTransactionDTO(
                transaction.getDescription(),
                transaction.getRecurrence(),
                transaction.getAmount(),
                transaction.getInstallments(),
                transaction.getCategoryId(),
                InstallmentDTO.createNewInstallmentDTOList(installments),
                transaction.getCreatedAt(),
                transaction.getIsFinished()
        );
    }
}
