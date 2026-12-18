@ApplicationModule(
        displayName = "Loans Registry",
        allowedDependencies = {
                "shared",
                "users :: auth"
        }
)
@NullMarked
package com.rojas.library.loans;

import org.jspecify.annotations.NullMarked;
import org.springframework.modulith.ApplicationModule;