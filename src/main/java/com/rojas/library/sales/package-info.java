@NullMarked
@ApplicationModule(
        displayName = "Sales",
        allowedDependencies = {
                "shared",
                "users :: auth"
        }
)
package com.rojas.library.sales;

import org.jspecify.annotations.NullMarked;
import org.springframework.modulith.ApplicationModule;