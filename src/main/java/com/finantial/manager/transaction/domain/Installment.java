package com.finantial.manager.transaction.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Table(name = "INSTALLMENTS")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Installment {

    @Id
    private UUID id;
    @Setter
    @Column(nullable = false, name = "transaction_id")
    private UUID transactionId;
    @Setter
    @Column(nullable = false, name = "reference_number")
    private short number;
    @Setter
    @Column(nullable = false, name = "reference_date")
    private LocalDateTime referenceDate;
    @Setter
    @Column(nullable = false, name = "due_date")
    private LocalDateTime dueDate;
    @Setter
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;
    @Setter
    @Column(nullable = false, name = "paid_amount", precision = 12, scale = 2)
    private BigDecimal paidAmount;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    @Setter
    @Column(nullable = false, name = "is_paid")
    private Boolean isPaid;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public Installment(final UUID transactionId, final short number, final LocalDateTime referenceDate,
                       final LocalDateTime dueDate, final BigDecimal amount, final BigDecimal paidAmount,
                       final Boolean isPaid) {
        this.id = UUID.randomUUID();
        this.transactionId = transactionId;
        this.number = number;
        this.referenceDate = Optional.ofNullable(referenceDate).orElse(LocalDateTime.now());
        this.dueDate = Optional.ofNullable(dueDate).orElse(this.referenceDate.plusMonths(1));
        this.amount = amount;
        this.paidAmount = Optional.ofNullable(paidAmount).orElse(BigDecimal.ZERO);
        this.isPaid = Optional.ofNullable(isPaid).orElse(Boolean.FALSE);
    }

    // ToDo - Refactor that to a factory method, I build in this way because was faster for me to implement the feature and test the MVP
    public List<Installment> generateInstallmentPlan(final Boolean isFinished) {
        var isFinishedTransaction = Optional.ofNullable(isFinished).orElse(Boolean.FALSE);
        var installments = new ArrayList<Installment>();
        var amountPerInstallment = this.amount.divide(BigDecimal.valueOf(this.number), RoundingMode.HALF_UP);
        for (short i = 0; i < this.number; i++) {
            var installment = new Installment(
                    this.transactionId,
                    (short) (i + 1),
                    this.referenceDate.plusMonths(i),
                    this.dueDate.plusMonths(i),
                    amountPerInstallment,
                    isFinishedTransaction ? amountPerInstallment : this.paidAmount,
                    isFinishedTransaction ? Boolean.TRUE : this.isPaid
            );
            installments.add(installment);
        }
        return installments;
    }
}
