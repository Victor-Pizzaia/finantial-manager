package com.finantial.manager.transaction.web;

import com.finantial.manager.transaction.domain.EntireTransactionDTO;
import com.finantial.manager.transaction.domain.Transaction;
import com.finantial.manager.transaction.domain.TransactionRequestDTO;
import com.finantial.manager.transaction.usecase.TransactionUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionUseCase transactionUseCase;

    @PostMapping
    public ResponseEntity<Void> registerTransaction(@Validated @RequestBody final TransactionRequestDTO transactionRequestDTO) {
        log.info("[Transaction][Register] request received, {}", transactionRequestDTO);
        transactionUseCase.registerTransaction(transactionRequestDTO);
        log.info("[Transaction][Register] {} was registered with successfully", transactionRequestDTO.description());
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<Transaction>> getTransactions(@PageableDefault(size = 50) final Pageable pageable) {
        log.info("[Transaction][List] request received to list");
        return new ResponseEntity<>(transactionUseCase.findAllTransactions(pageable), HttpStatus.OK);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<EntireTransactionDTO> getEntireTransactionById(@PathVariable final UUID transactionId) {
        log.info("[Transaction][Get] request received, {}", transactionId);
        return new ResponseEntity<>(transactionUseCase.findTransactionById(transactionId), HttpStatus.OK);
    }

    @DeleteMapping("/{transactionId}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable final UUID transactionId) {
        log.info("[Transaction][Delete] request received, {}", transactionId);
        transactionUseCase.deleteTransaction(transactionId);
        log.info("[Transaction][Delete] {} was deleted with successfully", transactionId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{transactionId}/pay")
    public ResponseEntity<Void> payTransaction(@PathVariable final UUID transactionId) {
        log.info("[Transaction][Pay] request received, {}", transactionId);
        transactionUseCase.payTransaction(transactionId);
        log.info("[Transaction][Pay] {} was paid with successfully", transactionId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
