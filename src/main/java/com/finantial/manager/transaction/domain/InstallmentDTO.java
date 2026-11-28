package com.finantial.manager.transaction.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record InstallmentDTO(
        UUID id,
        BigDecimal amount,
        short installmentNumber,
        LocalDateTime referenceDate,
        LocalDateTime dueDate,
        BigDecimal paidAmount,
        Boolean isPaid
) {
    public static List<InstallmentDTO> createNewInstallmentDTOList(final List<Installment> installments) {
        return installments.stream()
                .map(installment -> new InstallmentDTO(
                        installment.getId(),
                        installment.getAmount(),
                        installment.getNumber(),
                        installment.getReferenceDate(),
                        installment.getDueDate(),
                        installment.getPaidAmount(),
                        installment.getIsPaid()
                ))
                .toList();
    }
}
