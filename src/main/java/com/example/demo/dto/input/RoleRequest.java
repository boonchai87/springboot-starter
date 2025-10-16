package com.example.demo.dto.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleRequest {
    @NotBlank
    @Size(min = 5, max = 50)
    @Pattern(regexp = "ROLE_[A-Z]+", message = "Role name must start with ROLE_ and contain only uppercase letters")
    private String name;
}