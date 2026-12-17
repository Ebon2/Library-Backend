package com.rojas.library.users.application.port.in;

import com.rojas.library.users.application.view.AdminUserView;
import lombok.NonNull;

import java.util.List;
import java.util.UUID;

public interface AdminUserUseCase {

    AdminUserView setAdmin(@NonNull UUID id );

    AdminUserView removeAdmin( @NonNull UUID id );

    AdminUserView getUser(@NonNull UUID id);

    List<AdminUserView> getAllUsers();

    void deleteUser(@NonNull UUID id);
}
