package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name="error_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorLog {
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;

  private String path;

  private String method;

  private int status;

  @Column(length=4000)
  private String message;

  @Column(length=8000)
  private String stacktrace;

  private Instant createdAt = Instant.now();

}
