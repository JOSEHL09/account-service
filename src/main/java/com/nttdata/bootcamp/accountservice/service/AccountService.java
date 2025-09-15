package com.nttdata.bootcamp.accountservice.service;

import com.nttdata.bootcamp.accountservice.model.Account;
import com.nttdata.bootcamp.accountservice.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository repo;

    public Flux<Account> findAll() { return repo.findAll(); }

    public Mono<Account> findById(String id) { return repo.findById(id); }

    public Flux<Account> findByCustomer(String customerId) {
        return repo.findByCustomerId(customerId);
    }

    public Mono<Account> create(Mono<Account> body) {
        return body
                .map(a -> { a.setCreatedAt(Instant.now()); a.setUpdatedAt(Instant.now()); return a; })
                .flatMap(repo::save);
    }

    public Mono<Account> update(String id, Mono<Account> body) {
        return repo.findById(id)
                .zipWith(body, (stored, incoming) -> {
                    incoming.setId(stored.getId());
                    incoming.setCreatedAt(stored.getCreatedAt());
                    incoming.setUpdatedAt(Instant.now());
                    return incoming;
                })
                .flatMap(repo::save);
    }

    public Mono<Void> delete(String id) { return repo.deleteById(id); }
}