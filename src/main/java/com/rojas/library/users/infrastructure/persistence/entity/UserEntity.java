package com.rojas.library.users.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NullUnmarked;

import java.util.UUID;

@Entity
@NullUnmarked
@Table(name = "users")
public class UserEntity {

    @Id
    private UUID id;

    @NotBlank
    @Column(unique = true, name = "username", nullable = false, length = 100)
    private String userName;

    @Email
    @NotNull
    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @SuppressWarnings("DefaultAnnotationParam")
    @NotBlank
    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "is_admin", nullable = false)
    private boolean isAdmin = false;

    @SuppressWarnings("unused")
    protected UserEntity() {
    }

    public UserEntity(
            final UUID id,
            final String userName,
            final String email,
            final String password,
            final boolean isAdmin
    ) {
        this.id       = id;
        this.userName = userName;
        this.email    = email;
        this.password = password;
        this.isAdmin  = isAdmin;
    }

    public UUID getId() {
        return id;
    }

    public void setId(final UUID id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(final String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(final String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(final String password) {
        this.password = password;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(final boolean admin) {
        isAdmin = admin;
    }
}