package com.alechilles.hydragon.abilities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.hypixel.hytale.component.ComponentRegistry;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.modules.entity.damage.Damage;
import org.junit.jupiter.api.Test;

class MiniwyvernAuraMarkedTargetDamageSystemTest {
    @Test
    void ignoresDamageWhoseAttackerIsAlreadyGone() {
        MiniwyvernAuraMarkedTargetDamageSystem system =
                new MiniwyvernAuraMarkedTargetDamageSystem(new MiniwyvernOwnerAuraRegistry());
        Damage damage = new Damage(new Damage.EntitySource(
                new Ref<>(null, ComponentRegistry.UNASSIGNED_INDEX)), 0, 12.0F);

        // No world objects are supplied: a stale attacker must be rejected before any component read.
        system.handle(0, null, null, null, damage);

        assertEquals(12.0F, damage.getAmount());
    }

    @Test
    void appliesTheLiveOwnerBonus() {
        assertEquals(110.0F,
                MiniwyvernAuraMarkedTargetDamageSystem.increasedOwnerDamage(100.0F, 0.10D));
        assertEquals(105.0F,
                MiniwyvernAuraMarkedTargetDamageSystem.increasedOwnerDamage(100.0F, 0.05D));
    }

    @Test
    void excludesCancelledInvalidSelfBlockedHealingAndUnmarkedDamage() {
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                true, 100.0F, true, false, false, false, true, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, Float.NaN, true, false, false, false, true, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 0.0F, true, false, false, false, true, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 100.0F, false, false, false, false, true, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 100.0F, true, true, false, false, true, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 100.0F, true, false, true, false, true, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 100.0F, true, false, false, true, true, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 100.0F, true, false, false, false, false, true));
        assertFalse(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 100.0F, true, false, false, false, true, false));
        assertTrue(MiniwyvernAuraMarkedTargetDamageSystem.shouldModify(
                false, 100.0F, true, false, false, false, true, true));
    }
}
