package com.rojas.library.users.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;

import java.util.UUID;

/**
 * User entity representation
 */
@Getter
@AllArgsConstructor
public class User {

    private UUID id;

    private final  String userName;

    private final String email;

    @Setter
    private String pw;

    private boolean isAdmin;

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
}
