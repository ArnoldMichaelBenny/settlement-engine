package com.arnold.settlement_engine.controller;

import com.arnold.settlement_engine.dto.CreateTransactionRequest;
import com.arnold.settlement_engine.dto.TransactionResponse;
import com.arnold.settlement_engine.service.TransactionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public TransactionResponse createTransaction(
            @RequestBody CreateTransactionRequest request) {

        return transactionService.createTransaction(request);
    }

    @GetMapping("/{id}")
    public TransactionResponse getTransaction(@PathVariable("id") Long id) {
        return transactionService.getTransactionById(id);
    }

}
