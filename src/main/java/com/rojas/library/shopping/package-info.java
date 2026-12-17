@NullMarked
@ApplicationModule(
        displayName = "Shopping Cart",
        allowedDependencies = {
                "shared",
                "users :: auth",
        }
)

package com.rojas.library.shopping;

import org.jspecify.annotations.NullMarked;
import org.springframework.modulith.ApplicationModule;