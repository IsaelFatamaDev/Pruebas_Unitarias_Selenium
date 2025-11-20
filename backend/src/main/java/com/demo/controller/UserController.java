package com.demo.controller;

import com.demo.model.User;
import com.demo.repository.InMemoryUserRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/users")
public class UserController {
     private final InMemoryUserRepository repo;

     public UserController(InMemoryUserRepository repo) {
          this.repo = repo;
     }

     @GetMapping
     public Flux<User> list() {
          return repo.findAll();
     }

     @GetMapping("/{id}")
     public Mono<ResponseEntity<User>> getById(@PathVariable String id) {
          return repo.findById(id)
                    .map(u -> ResponseEntity.ok(u))
                    .defaultIfEmpty(ResponseEntity.notFound().build());
     }

     @PostMapping
     public Mono<ResponseEntity<User>> create(@RequestBody User user) {
          return repo.save(user).map(u -> ResponseEntity.created(URI.create("/api/users/" + u.getId())).body(u));
     }

     @PutMapping("/{id}")
     public Mono<ResponseEntity<User>> update(@PathVariable String id, @RequestBody User user) {
          return repo.findById(id).flatMap(existing -> {
               existing.setFirstName(user.getFirstName());
               existing.setLastName(user.getLastName());
               existing.setEmail(user.getEmail());
               existing.setRole(user.getRole());
               existing.setStatus(user.getStatus());
               return repo.save(existing);
          }).map(u -> ResponseEntity.ok(u))
                    .defaultIfEmpty(ResponseEntity.notFound().build());
     }

     @DeleteMapping("/{id}")
     public Mono<ResponseEntity<Void>> delete(@PathVariable String id) {
          return repo.findById(id)
                    .flatMap(u -> repo.deleteById(id).then(Mono.just(ResponseEntity.noContent().<Void>build())))
                    .defaultIfEmpty(ResponseEntity.notFound().build());
     }
}
