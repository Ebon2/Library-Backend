package com.rojas.library.users.application.port.in;

import org.springframework.modulith.NamedInterface;

import java.util.UUID;

@NamedInterface("auth")
public interface UserAuthUseCase {
    void requireAdmin(UUID adminId);
    UUID getIdByUserName(String userName);
    UUID getCurrentUserId();
    String getCurrentUserName();

    void requireCurrentAdmin();
}
