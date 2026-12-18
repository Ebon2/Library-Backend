package com.rojas.library.users.application.port.out;

import com.rojas.library.users.domain.User;

public interface CurrentUserProvider {
    User getCurrentUser();
}
