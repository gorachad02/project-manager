package org.team.projectmanager;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModuleTest {

    @Test
    void testModules() {
        var modules = ApplicationModules.of(BugtrackerApplication.class);
        modules.verify();
    }
}
