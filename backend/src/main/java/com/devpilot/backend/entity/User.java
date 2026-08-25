package com.devpilot.backend.entity;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private Long githubId;

    @Column(nullable = false, length = 200)
    private String githubUserName;

    @Column(nullable = false, length = 200)
    private String displayName;

    @Column(nullable = false, length = 500)
    private String avatarUrl;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String accessToken;

    @Column(length = 500)
    private String tokenScope;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate(){
        if (createdAt == null){
            createdAt = Instant.now();
        }
    }


}
