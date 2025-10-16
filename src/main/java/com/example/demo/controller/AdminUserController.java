package com.example.demo.controller;

import com.example.demo.dto.input.UserFormRequest;
import com.example.demo.repository.RoleRepository;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {
  private final UserService userService;
  private final RoleRepository roleRepo;

  @GetMapping
  public String list(Model model) {
    model.addAttribute("users", userService.list());
    model.addAttribute("pageTitle", "User Management");
    return "admin/users/list";
  }

  @GetMapping("/new")
  public String createForm(Model model) {
    model.addAttribute("form", new UserFormRequest());
    model.addAttribute("roles", roleRepo.findAll());
    model.addAttribute("pageTitle", "Create User");
    return "admin/users/form";
  }

  @PostMapping
  public String create(@ModelAttribute("form") UserFormRequest f) {
    userService.create(f.getUsername(), f.getPassword(), f.isEnabled(), f.getRoleNames());
    return "redirect:/admin/users";
  }

  @GetMapping("/edit/{id}")
  public String editForm(@PathVariable("id") Long id, Model model) {
    User u = userService.get(id);
    UserFormRequest form = new UserFormRequest();
    form.setId(u.getId());
    form.setUsername(u.getUsername());
    form.setEnabled(u.isEnabled());
    form.setRoleNames(u.getRoles().stream().map(r -> r.getName()).collect(Collectors.toSet()));
    model.addAttribute("form", form);
    model.addAttribute("roles", roleRepo.findAll());
    model.addAttribute("pageTitle", "Edit User");
    return "admin/users/form";
  }

  @PostMapping("/{id}")
  public String update(@PathVariable("id") Long id, @ModelAttribute("form") UserFormRequest f) {
    userService.update(id, f.getUsername(), f.getPassword(), f.isEnabled(), f.getRoleNames());
    return "redirect:/admin/users";
  }

  @PostMapping("/delete/{id}")
  public String delete(@PathVariable("id") Long id) {
    User user = userService.get(id);
    if( user!=null && user.getRoles().size()==1 && user.getRoles().stream().anyMatch(r->r.getName().equals("ROLE_ADMIN")) ) {
      throw new RuntimeException("At least one admin must exist!");
    }
    userService.delete(id);
    return "redirect:/admin/users";
  }
}
