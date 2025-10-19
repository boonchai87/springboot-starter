package com.example.demo.api;

import com.example.demo.dto.input.UserDetailRequest;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserApiController {
    private final UserRepository users;

    @GetMapping("/me")
    public ResponseEntity<UserDetailRequest> me(@AuthenticationPrincipal UserDetails principal) {
        User u = users.findByUsername(principal.getUsername()).orElseThrow(()->new RuntimeException("No data!"));
        UserDetailRequest obj = new UserDetailRequest(u.getId(), u.getUsername(), u.isEnabled());
        return ResponseEntity.ok(obj);
    }
}
