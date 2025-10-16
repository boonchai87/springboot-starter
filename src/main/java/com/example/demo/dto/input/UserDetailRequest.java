package com.example.demo.dto.input;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDetailRequest {
    Long id;

    String username;

    boolean enabled;
}
