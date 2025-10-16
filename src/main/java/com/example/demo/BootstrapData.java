package com.example.demo;

import com.example.demo.model.Role;
import com.example.demo.repository.RoleRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class BootstrapData implements CommandLineRunner {
  private final RoleRepository roles;
  private final UserService users;

  @Override
  public void run(String... args) {
    roles.findByName("ROLE_USER").orElseGet(() -> roles.save(Role.builder().name("ROLE_USER").build()));
    roles.findByName("ROLE_ADMIN").orElseGet(() -> roles.save(Role.builder().name("ROLE_ADMIN").build()));

    if (users.list().stream().noneMatch(u -> u.getUsername().equals("admin"))) {

      users.create("admin", "admin123", true, Set.of("ROLE_ADMIN","ROLE_USER"));
    }
  }
}
