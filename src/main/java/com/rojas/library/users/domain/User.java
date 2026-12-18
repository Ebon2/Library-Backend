package com.rojas.library.users.domain;

import org.jetbrains.annotations.Contract;

import java.util.UUID;

/**
 * User entity representation
 */
public class User {

    private final UUID id;

    private final  String userName;

    private final String email;

    private String pw;

    private boolean isAdmin;

    public User(
            final UUID id,
            final String userName,
            final String email,
            final String pw,
            final boolean isAdmin
    ) {
        this.id       = id;
        this.userName = userName;
        this.email    = email;
        this.pw       = pw;
        this.isAdmin  = isAdmin;
    }

    /**
     * Sets {@code isAdmin} property as true
     * @throws IllegalStateException when {@code isAdmin} is true
     */
    public void setAsAdmin() {
        if (isAdmin)
            throw new IllegalStateException("User already has an admin");

        isAdmin = true;
    }

    /**
     * Sets {@code isAdmin} property as false
     * @throws IllegalStateException when {@code isAdmin} is false
     */
    public void removeAsAdmin() {
        if (!isAdmin)
            throw new IllegalStateException("User has no an admin");

        isAdmin = false;
    }

    /**
     * Creates a new user
     * @param userName username to create
     * @param email email to create
     * @param pwd password
     * @return  a new user
     */
    @Contract("_, _, _ -> new")
    public static User newUser(
            String userName,
            String email,
            String pwd
    ) {
        return new User(UUID.randomUUID(), userName, email, pwd, false);
    }

    public void setPw(final String pw) {
        this.pw = pw;
    }

    public UUID getId() {
        return id;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public String getPw() {
        return pw;
    }

    public boolean isAdmin() {
        return isAdmin;
    }
}
