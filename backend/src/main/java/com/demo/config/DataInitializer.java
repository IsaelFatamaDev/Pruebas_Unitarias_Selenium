package com.demo.config;

import com.demo.model.User;
import com.demo.repository.InMemoryUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

     @Bean
     CommandLineRunner init(InMemoryUserRepository repo) {
          return args -> {
               User u1 = new User("1", "Alice", "Gomez", "alice@example.com", User.Role.CLIENT, User.Status.A);
               User u2 = new User("2", "Luis", "Perez", "luis@example.com", User.Role.ADMIN, User.Status.A);
               repo.initSample(u1, u2);
          };
     }
}
