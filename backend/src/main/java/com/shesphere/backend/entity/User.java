package com.shespehere.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name="user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User{

    @Id
    @GeneratedValue(StrategyType= GenerationType.IDENTITY)
    private Long Id;

    @NotBlank
    @column(nullable=false)
    private String userName;

    @NotNull
    @Column(nullable=false)
    private String password;

    private String email;

    private LocalDateTime createdAt;
}