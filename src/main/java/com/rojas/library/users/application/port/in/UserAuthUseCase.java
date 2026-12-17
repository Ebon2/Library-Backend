package com.rojas.library.users.application.port.in;

import lombok.NonNull;
import org.springframework.modulith.NamedInterface;

import java.util.UUID;

@NamedInterface("auth")
public interface UserAuthUseCase {
    void requireAdmin(@NonNull UUID adminId);
    UUID getIdByUserName(@NonNull String userName);
    UUID getCurrentUserId();
    String getCurrentUserName();

    void requireCurrentAdmin();
}
