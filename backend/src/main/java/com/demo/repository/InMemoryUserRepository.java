package com.demo.repository;

import com.demo.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUserRepository {
     private final Map<String, User> store = new ConcurrentHashMap<>();

     public Flux<User> findAll() {
          return Flux.fromIterable(store.values());
     }

     public Mono<User> findById(String id) {
          return Mono.justOrEmpty(store.get(id));
     }

     public Mono<User> save(User user) {
          if (user.getId() == null || user.getId().isEmpty()) {
               user.setId(UUID.randomUUID().toString());
          }
          store.put(user.getId(), user);
          return Mono.just(user);
     }

     public Mono<Void> deleteById(String id) {
          store.remove(id);
          return Mono.empty();
     }

     public void initSample(User... users) {
          for (User u : users)
               store.put(u.getId(), u);
     }
}
