package com.example.catsspringapi.domain;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = "username"),
        @UniqueConstraint(columnNames = "email")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "username", nullable = false, unique = true, length = 256)
    private String username;

    @Column(name = "password", length = 256)
    private String password;

    @Column(name = "email", nullable = false, unique = true, length = 256)
    private String email;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "role", nullable = false, length = 50)
    private String role = "USER";
}
