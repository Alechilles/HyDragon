package com.alechilles.hydragon.compat;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class HytaleNpcSupportAccessTest {
    @Test
    void bindsTheRoleGettersOfTheServerItRunsOn() {
        // Fails when the NPC class or its role getters cannot be bound on the compile-time engine.
        assertDoesNotThrow(() -> Class.forName(HytaleNpcSupportAccess.class.getName(), true,
                HytaleNpcSupportAccess.class.getClassLoader()));
        boolean engineHasNpcComponent;
        try {
            Class.forName("com.hypixel.hytale.server.npc.components.NPCComponent");
            engineHasNpcComponent = true;
        } catch (ClassNotFoundException absent) {
            engineHasNpcComponent = false;
        }
        assertEquals(engineHasNpcComponent, HytaleNpcSupportAccess.usesNpcComponent());
    }

    @Test
    void missingNpcContextIsReportedAsMissing() {
        assertNull(HytaleNpcSupportAccess.role(null, null));
        assertNull(HytaleNpcSupportAccess.roleName(null, null));
        assertNull(HytaleNpcSupportAccess.stateSupport(null, null));
        assertNull(HytaleNpcSupportAccess.markedEntitySupport(null, null));
        assertNull(HytaleNpcSupportAccess.worldSupport(null, null));
    }
}
