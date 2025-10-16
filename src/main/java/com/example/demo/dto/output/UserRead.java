package com.example.demo.dto.output;

import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRead {
    Long id;
    String username;
    boolean enabled;
    Set<String> roles; // เช่น ["ROLE_USER","ROLE_ADMIN"]
}
