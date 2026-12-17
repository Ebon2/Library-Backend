package com.rojas.library.users.domain;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Nested
    class Constructor {
        @Test
        void shouldInstanceAUserWithAllProperties() {
            var id = UUID.randomUUID();
            var userName = "johndoe";
            var email = "john@example.com";
            var pw = "securePassword123";

            var user = new User(id, userName, email, pw, true);

            assertEquals(id, user.getId());
            assertEquals(userName, user.getUserName());
            assertEquals(email, user.getEmail());
            assertEquals(pw, user.getPw());
            assertTrue(user.isAdmin());
        }
    }

    @Nested
    class NewUser {
        @Test
        void shouldCreateANewUserWithDefaultValues() {
            var userName = "johndoe";
            var email = "john@example.com";
            var pw = "securePassword123";

            var user = User.newUser(userName, email, pw);

            assertNotNull(user.getId());
            assertEquals(userName, user.getUserName());
            assertEquals(email, user.getEmail());
            assertEquals(pw, user.getPw());
            assertFalse(user.isAdmin());
        }
    }

    @Nested
    class SetAsAdmin {
        @Test
        void shouldSetUserAsAdminWhenUserIsNotAdmin() {
            var user = User.newUser("johndoe", "john@example.com", "password");

            user.setAsAdmin();

            assertTrue(user.isAdmin());
        }

        @Test
        void shouldThrowExceptionWhenUserIsAlreadyAdmin() {
            var user = User.newUser("johndoe", "john@example.com", "password");
            user.setAsAdmin();

            var ex = assertThrows(IllegalStateException.class, user::setAsAdmin);

            assertEquals("User already has an admin", ex.getMessage());
        }
    }

    @Nested
    class RemoveAsAdmin {
        @Test
        void shouldRemoveAdminRoleWhenUserIsAdmin() {
            var user = User.newUser("johndoe", "john@example.com", "password");
            user.setAsAdmin();

            user.removeAsAdmin();

            assertFalse(user.isAdmin());
        }

        @Test
        void shouldThrowExceptionWhenUserIsNotAdmin() {
            var user = User.newUser("johndoe", "john@example.com", "password");

            var ex = assertThrows(IllegalStateException.class, user::removeAsAdmin);

            assertEquals("User has no an admin", ex.getMessage());
        }
    }
}