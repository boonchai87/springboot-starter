package com.example.demo.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class UserFormRequest {
    private Long id;

    @NotBlank
    private String username;

    private String password;

    private boolean enabled = true;

    private Set<String> roleNames = Set.of("ROLE_USER");
}
