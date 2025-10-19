package com.example.demo.service;

import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserService {
  private final UserRepository users;
  private final RoleRepository roles;
  private final PasswordEncoder encoder;

  public List<User> list() {
    return users.findAll();
  }

  public User get(Long id) {
    return users.findById(id).orElseThrow(()->new RuntimeException("No data!"));
  }

  @Transactional
  public User create(String username, String rawPassword, boolean enabled, Set<String> roleNames) {
    User u = new User();
    u.setUsername(username);
    u.setPasswordHash(encoder.encode(rawPassword));
    u.setEnabled(enabled);
    u.setRoles(rolesByNames(roleNames));
    return users.save(u);
  }

  @Transactional
  public User update(Long id, String username, String rawPasswordOrNull, boolean enabled, Set<String> roleNames) {
    User u = users.findById(id).orElseThrow(()->new RuntimeException("No data!"));
    u.setUsername(username);
    if (rawPasswordOrNull != null && !rawPasswordOrNull.trim().isEmpty() ) {
      u.setPasswordHash(encoder.encode(rawPasswordOrNull));
    }
    u.setEnabled(enabled);
    u.setRoles(rolesByNames(roleNames));
    return users.save(u);
  }

  @Transactional
  public void delete(Long id) { users.deleteById(id); }

  private Set<Role> rolesByNames(Set<String> names) {
    return names.stream()
        .map(n -> roles.findByName(n).orElseThrow(()->new RuntimeException("No data!")))
        .collect(java.util.stream.Collectors.toSet());
  }
}
