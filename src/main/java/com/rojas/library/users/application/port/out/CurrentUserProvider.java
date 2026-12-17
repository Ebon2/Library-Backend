package com.rojas.library.users.application.port.out;

import com.rojas.library.users.domain.User;

import java.util.UUID;

public interface CurrentUserProvider {
    User getCurrentUser();
}
