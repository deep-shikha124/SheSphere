package com.shesphere.backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "paintings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Painting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    @NotNuLL
    private String imageUrl;

    private String artistName;

    private LocalDateTime createdAt;
}
