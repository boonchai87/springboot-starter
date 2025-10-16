package com.example.demo.dto.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateRequest {
    @NotBlank
    @Size(min = 3, max = 50)
    String username;

    @Size(min = 6, max = 200)
    String password; // อนุญาตเป็น null/ว่าง = ไม่เปลี่ยนรหัสผ่าน

    boolean enabled;

    Set<String> roles;
}
