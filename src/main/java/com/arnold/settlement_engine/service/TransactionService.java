package com.arnold.settlement_engine.service;

import com.arnold.settlement_engine.dto.CreateTransactionRequest;
import com.arnold.settlement_engine.dto.TransactionResponse;
import com.arnold.settlement_engine.entity.Merchant;
import com.arnold.settlement_engine.entity.Customer;
import com.arnold.settlement_engine.entity.Transaction;
import com.arnold.settlement_engine.entity.TransactionStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.arnold.settlement_engine.repository.CustomerRepository;
import com.arnold.settlement_engine.repository.MerchantRepository;
import com.arnold.settlement_engine.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final MerchantRepository merchantRepository;
    private final CustomerRepository customerRepository;

    public TransactionService(TransactionRepository transactionRepository,
            MerchantRepository merchantRepository,
            CustomerRepository customerRepository) {
        this.transactionRepository = transactionRepository;
        this.merchantRepository = merchantRepository;
        this.customerRepository = customerRepository;
    }

    public TransactionResponse createTransaction(CreateTransactionRequest request) {

        Merchant merchant = merchantRepository.findById(request.getMerchantId())
                .orElseThrow(() -> new RuntimeException("Merchant not found"));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Transaction transaction = new Transaction(
                merchant,
                customer,
                request.getAmount(),
                TransactionStatus.PENDING);

        Transaction saved = transactionRepository.save(transaction);

        return new TransactionResponse(
                saved.getId(),
                saved.getMerchant().getId(),
                saved.getCustomer().getId(),
                saved.getAmount(),
                saved.getStatus().name(),
                saved.getCreatedAt(),
                saved.getUpdatedAt());
    }

    public TransactionResponse getTransactionById(Long id) {

        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Transaction not found"));

        return new TransactionResponse(
                transaction.getId(),
                transaction.getMerchant().getId(),
                transaction.getCustomer().getId(),
                transaction.getAmount(),
                transaction.getStatus().name(),
                transaction.getCreatedAt(),
                transaction.getUpdatedAt());
    }

}
