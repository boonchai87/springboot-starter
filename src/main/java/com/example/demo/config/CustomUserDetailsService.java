package com.example.demo.config;

import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
  private final UserRepository users;

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    com.example.demo.model.User u = users.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    Set<SimpleGrantedAuthority> authorities = u.getRoles().stream()
        .map(r -> new SimpleGrantedAuthority(r.getName()))
        .collect(Collectors.toSet());
    return new org.springframework.security.core.userdetails.User(
        u.getUsername(), u.getPasswordHash(), u.isEnabled(),
        true, true, true, authorities);
  }
}
