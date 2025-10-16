package com.example.demo.api;

import com.example.demo.dto.input.UserCreateRequest;
import com.example.demo.dto.input.UserDetailRequest;
import com.example.demo.dto.input.UserUpdateRequest;
import com.example.demo.dto.output.UserRead;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserApiController {
  private final UserRepository users;
  private final UserService userService;

  @GetMapping("/me")
  public UserDetailRequest me(@AuthenticationPrincipal UserDetails principal) {
    User u = users.findByUsername(principal.getUsername()).orElseThrow(()->new RuntimeException("No data!"));
    return new UserDetailRequest(u.getId(), u.getUsername(), u.isEnabled());
  }

  // ---------- Admin-only CRUD ----------
  @GetMapping
  @PreAuthorize("hasRole('ADMIN')")
  public List<UserRead> list() {
    return users.findAll().stream().map(this::toRead).toList();
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public UserRead get(@PathVariable Long id) {
    return toRead(users.findById(id).orElseThrow());
  }

  @PostMapping
  @PreAuthorize("hasRole('ADMIN')")
  public UserRead create(@RequestBody @Valid UserCreateRequest req) {
    User created = userService.create(req.getUsername(), req.getPassword(), req.isEnabled(), req.getRoles());
    return toRead(created);
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public UserRead update(@PathVariable Long id, @RequestBody @Valid UserUpdateRequest req) {
    var updated = userService.update(id, req.getUsername(), req.getPassword(), req.isEnabled(), req.getRoles());
    return toRead(updated);
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasRole('ADMIN')")
  public void delete(@PathVariable Long id) {
    User user = users.findById(id).orElseThrow();
    if( user.getRoles().size()==1 && user.getRoles().stream().anyMatch(r->r.getName().equals("ROLE_ADMIN")) ) {
      throw new RuntimeException("At least one admin must exist!");
    }
    userService.delete(id);
  }

  // ---------- mapper ----------
  private UserRead toRead(User u) {
    Set<String> r = u.getRoles().stream().map(Role::getName).collect(Collectors.toSet());
    return new UserRead(u.getId(), u.getUsername(), u.isEnabled(), r);
  }
}
