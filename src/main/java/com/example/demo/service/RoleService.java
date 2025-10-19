package com.example.demo.service;

import com.example.demo.model.Role;
import com.example.demo.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roles;

    public Page<Role> findAll(Pageable pageable) {
        return roles.findAll(pageable);
    }

    public Optional<Role> findById(Long id) {
        return roles.findById(id);
    }

    @Transactional
    public Role create(String name) {
        roles.findByName(name).ifPresent(r -> { throw new IllegalArgumentException("ROLE_TAKEN"); });
        Role r = new Role();
        r.setName(name);
        return roles.save(r);
    }

    @Transactional
    public Role update(Long id, String name) {
        Role r = roles.findById(id).orElseThrow(() -> new IllegalArgumentException("ROLE_NOT_FOUND"));
        roles.findByName(name).ifPresent(exist -> {
            if (!exist.getId().equals(id))
                throw new IllegalArgumentException("ROLE_TAKEN");
        });
        r.setName(name);
        return roles.save(r);
    }

    @Transactional
    public void delete(Long id) {
        if (!roles.existsById(id)) {
            throw new IllegalArgumentException("ROLE_NOT_FOUND");
        }
        roles.deleteById(id);
    }
}
