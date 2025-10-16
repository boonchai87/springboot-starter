package com.example.demo.controller;

import com.example.demo.dto.input.RoleRequest;
import com.example.demo.model.Role;
import com.example.demo.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/roles")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminRoleController {
    private final RoleService roleService;

    @GetMapping
    public String list(
            Model model,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size",defaultValue = "10") int size,
            @RequestParam(name = "sort",defaultValue = "name") String sort,
            @RequestParam(name ="direction", defaultValue = "asc") String direction
    ) {
        Sort.Direction dir = Sort.Direction.fromString(direction);
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(dir, sort));
        Page<Role> roles = roleService.findAll(pageRequest);
        
        model.addAttribute("roles", roles);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", roles.getTotalPages());
        model.addAttribute("sort", sort);
        model.addAttribute("direction", direction);
        model.addAttribute("pageTitle", "Role Management");
        return "admin/roles/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("role", new RoleRequest());
        model.addAttribute("pageTitle", "Create Role");
        return "admin/roles/form";
    }

    @PostMapping
    public String create(@ModelAttribute("role") RoleRequest request) {
        roleService.create(request.getName());
        return "redirect:/admin/roles";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Long id, Model model) {
        Role role = roleService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid role Id:" + id));
        RoleRequest request = new RoleRequest(role.getName());
        model.addAttribute("role", request);
        model.addAttribute("roleId", id);
        model.addAttribute("pageTitle", "Edit Role");
        return "admin/roles/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable("id") Long id, @ModelAttribute("role") RoleRequest request) {
        roleService.update(id, request.getName());
        return "redirect:/admin/roles";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        Role role = roleService.findById(id).orElseThrow();
        if( role.getName().equals("ROLE_ADMIN") ) {
            throw new RuntimeException("The admin role cannot be deleted!");
        }
        roleService.delete(id);
        return "redirect:/admin/roles";
    }
}