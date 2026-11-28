package com.finantial.manager.transaction.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionRequestDTO(
        @NotBlank String description,
        @NotNull Recurrence recurrence,
        @NotNull BigDecimal amount,
        @NotNull short installments,
        @NotNull UUID categoryId,
        LocalDateTime createdDate,
        LocalDateTime dueDate,
        Boolean isPaid,
        BigDecimal paidAmount,
        Boolean isFinished
) {
}
