package com.rojas.library.users.application.port.in;

import com.rojas.library.users.application.view.UserView;
import lombok.NonNull;

import java.util.UUID;

public interface UserUseCase {
    UserView getByUserName(@NonNull String username);

    UserView register(
            @NonNull String username,
            @NonNull String email,
            @NonNull String rawPassword
    );

    UserView updatePassword(
            @NonNull UUID id,
            @NonNull String newPassword
    );
}
