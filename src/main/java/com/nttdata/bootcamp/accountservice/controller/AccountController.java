package com.nttdata.bootcamp.accountservice.controller;

import com.nttdata.bootcamp.accountservice.model.Account;
import com.nttdata.bootcamp.accountservice.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public Mono<ResponseEntity<Account>> create(@RequestBody Mono<Account> body) {
        return service.create(body)
                .map(a -> ResponseEntity.status(HttpStatus.CREATED).body(a));
    }

    @GetMapping
    public Flux<Account> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Account>> findById(@PathVariable String id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-customer/{customerId}")
    public Flux<Account> findByCustomer(@PathVariable String customerId) {
        return service.findByCustomer(customerId);
    }

    @PutMapping("/{id}")
    public Mono<ResponseEntity<Account>> update(@PathVariable String id,
                                                @RequestBody Mono<Account> body) {
        return service.update(id, body)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> delete(@PathVariable String id) {
        return service.delete(id)
                .thenReturn(ResponseEntity.noContent().<Void>build());
    }
}