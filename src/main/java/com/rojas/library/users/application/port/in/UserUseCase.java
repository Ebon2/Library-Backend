package com.rojas.library.users.application.port.in;

import com.rojas.library.users.application.view.UserView;

import java.util.UUID;

public interface UserUseCase {
    UserView getByUserName(String username);

    UserView register(
            String username,
            String email,
            String rawPassword
    );

    UserView updatePassword(
            UUID id,
            String newPassword
    );
}
