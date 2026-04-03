package com.indore.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name="users")
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Username is required")
    @Size(min = 3, max=50, message = "Username must be bwtween 3 and 50 characters")
    @Column(unique = true, nullable = false)
    private String userName;

    @NotBlank(message = "Email is required")
    @Email(message = "email should be valid")
    @Column(unique = true,nullable = false)
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "password atleast contains 6 characters")
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "full name is required")
    @Column(nullable = false)
    private String fullname;

    @Column(nullable = false)
    private String role ="ADMIN";

    @Column(nullable = false)
    private boolean active =true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public boolean getActive() {
        return active;
    }
}
