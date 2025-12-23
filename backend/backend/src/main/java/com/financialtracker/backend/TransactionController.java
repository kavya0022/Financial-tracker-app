package com.financialtracker.backend;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "http://localhost:4200")
public class TransactionController {
    public final TransactionRepository repository;
    public TransactionController(TransactionRepository repository) {
        this.repository = repository;
    }
    @GetMapping
    public List<Transaction> getAll() {
        return repository.findAll();
    }
    @PostMapping
    public Transaction create(@RequestBody Transaction t) {
        return repository.save(t);
    }
}
