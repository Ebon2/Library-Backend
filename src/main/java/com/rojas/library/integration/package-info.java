
@NullMarked
@ApplicationModule(
        type = ApplicationModule.Type.CLOSED,
        allowedDependencies = {
                "loans :: *",
                "books :: *",
                "dbLogs :: *",
                "users :: *",
                "sales :: *",
                "shopping :: *"
        }
)
package com.rojas.library.integration;

import org.jspecify.annotations.NullMarked;
import org.springframework.modulith.ApplicationModule;