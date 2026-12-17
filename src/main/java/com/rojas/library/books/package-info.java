@NullMarked
@ApplicationModule(
        displayName = "Books Catalog",
        allowedDependencies = {
                "shared",
                "users :: auth",
        }
)

package com.rojas.library.books;

import org.jspecify.annotations.NullMarked;
import org.springframework.modulith.ApplicationModule;