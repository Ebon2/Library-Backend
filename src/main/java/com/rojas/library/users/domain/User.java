package com.rojas.library.users.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class User {
    private UUID id;
    private String userName;
    private String email;
    private String pw;
    private boolean isAdmin;

    public User(
            UUID id,
            String userName,
            String email,
            String pwd,
            boolean isAdmin
    ) {
        this.id = id;
        this.userName = userName;
        this.email = email;
        this.pw = pwd;
        this.isAdmin = isAdmin;
    }


    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", pw='" + pw + '\'' +
                ", isAdmin=" + isAdmin +
                '}';
    }
}
