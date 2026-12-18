package com.rojas.library.users.application.port.in;

import com.rojas.library.users.application.view.AdminUserView;

import java.util.List;
import java.util.UUID;

public interface AdminUserUseCase {

    AdminUserView setAdmin(UUID id );

    AdminUserView removeAdmin(UUID id );

    AdminUserView getUser(UUID id);

    List<AdminUserView> getAllUsers();

    void deleteUser(UUID id);
}
