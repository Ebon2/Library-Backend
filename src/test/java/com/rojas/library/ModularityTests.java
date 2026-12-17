package com.rojas.library;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

class ModularityTests {

    ApplicationModules modules = ApplicationModules.of(LibraryApplication.class);

    @Test
    void verifyModularity() {
        // Verifica fronteras, ciclos y allowedDependencies
        modules.verify();
    }

    @Test
    void writeDocumentationSnippets() {
        // Opcional: genera diagramas PlantUML / C4 de tus módulos en build/spring-modulith-docs
        new Documenter(modules)
                .writeModulesAsPlantUml()
                .writeIndividualModulesAsPlantUml()
                .writeModuleCanvases();
    }
}