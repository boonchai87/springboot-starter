package com.example.demo.dto.input;

import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SelfUpdate {
    @Size(min = 3, max = 50)
    String username;

    @Size(min = 6, max = 200)
    String password;
}
