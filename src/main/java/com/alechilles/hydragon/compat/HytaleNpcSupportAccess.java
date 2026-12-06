package com.alechilles.hydragon.compat;

import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentAccessor;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.npc.role.Role;
import com.hypixel.hytale.server.npc.role.support.MarkedEntitySupport;
import com.hypixel.hytale.server.npc.role.support.StateSupport;
import com.hypixel.hytale.server.npc.role.support.WorldSupport;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

/**
 * Reads NPC role state on Hytale 0.7 and 0.8 from one jar.
 *
 * <p>The role lives on {@code NPCEntity} in 0.7 and on {@code NPCComponent} in 0.8, where
 * {@code NPCEntity} is an empty shell. The component class and its getters are bound once by
 * name, so neither engine links a class that only the other one has. Role support (state,
 * marked entities, world) is an ECS component with the same API on both engines.</p>
 */
public final class HytaleNpcSupportAccess {
    private static final String NPC_COMPONENT_0_8 = "com.hypixel.hytale.server.npc.components.NPCComponent";
    private static final String NPC_ENTITY_0_7 = "com.hypixel.hytale.server.npc.entities.NPCEntity";

    private static final Class<?> NPC_CLASS = npcClass();
    private static final MethodHandle NPC_COMPONENT_TYPE = bind("getComponentType", null);
    private static final MethodHandle NPC_ROLE = bind("getRole", Role.class);
    private static final MethodHandle NPC_ROLE_NAME = bind("getRoleName", String.class);

    private HytaleNpcSupportAccess() {
    }

    /**
     * Returns the role of a loaded NPC, or {@code null} when the reference is not a live NPC.
     */
    public static Role role(Ref<EntityStore> ref, ComponentAccessor<EntityStore> accessor) {
        Object npc = npc(ref, accessor);
        if (npc == null) return null;
        try {
            return (Role) NPC_ROLE.invokeExact(npc);
        } catch (Throwable ignored) {
            return null;
        }
    }

    /**
     * Returns the role id of a loaded NPC, or {@code null} when the reference is not a live NPC.
     */
    public static String roleName(Ref<EntityStore> ref, ComponentAccessor<EntityStore> accessor) {
        Object npc = npc(ref, accessor);
        if (npc == null) return null;
        try {
            return (String) NPC_ROLE_NAME.invokeExact(npc);
        } catch (Throwable ignored) {
            return null;
        }
    }

    /**
     * Returns the state support for an NPC, or {@code null} when the reference is unavailable.
     */
    public static StateSupport stateSupport(Ref<EntityStore> ref, ComponentAccessor<EntityStore> accessor) {
        return live(ref, accessor) ? accessor.getComponent(ref, StateSupport.getComponentType()) : null;
    }

    /**
     * Returns marked-entity support for an NPC, or {@code null} when it is unavailable.
     */
    public static MarkedEntitySupport markedEntitySupport(
            Ref<EntityStore> ref, ComponentAccessor<EntityStore> accessor) {
        return live(ref, accessor) ? accessor.getComponent(ref, MarkedEntitySupport.getComponentType()) : null;
    }

    /**
     * Returns world support for an NPC, or {@code null} when it is unavailable.
     */
    public static WorldSupport worldSupport(Ref<EntityStore> ref, ComponentAccessor<EntityStore> accessor) {
        return live(ref, accessor) ? accessor.getComponent(ref, WorldSupport.getComponentType()) : null;
    }

    static boolean usesNpcComponent() {
        return NPC_CLASS.getName().equals(NPC_COMPONENT_0_8);
    }

    private static boolean live(Ref<EntityStore> ref, ComponentAccessor<EntityStore> accessor) {
        return ref != null && ref.isValid() && accessor != null;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static Object npc(Ref<EntityStore> ref, ComponentAccessor<EntityStore> accessor) {
        if (!live(ref, accessor)) return null;
        ComponentType type;
        try {
            type = (ComponentType) NPC_COMPONENT_TYPE.invokeExact();
        } catch (Throwable ignored) {
            return null;
        }
        return type == null ? null : accessor.getComponent(ref, (ComponentType<EntityStore, Component<EntityStore>>) type);
    }

    private static Class<?> npcClass() {
        ClassLoader loader = HytaleNpcSupportAccess.class.getClassLoader();
        try {
            return Class.forName(NPC_COMPONENT_0_8, false, loader);
        } catch (ClassNotFoundException | LinkageError notOnThisEngine) {
            try {
                return Class.forName(NPC_ENTITY_0_7, false, loader);
            } catch (ClassNotFoundException exception) {
                throw new ExceptionInInitializerError(exception);
            }
        }
    }

    private static MethodHandle bind(String methodName, Class<?> returnType) {
        try {
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            if (returnType == null) {
                return lookup.findStatic(NPC_CLASS, methodName, MethodType.methodType(ComponentType.class))
                        .asType(MethodType.methodType(ComponentType.class));
            }
            return lookup.findVirtual(NPC_CLASS, methodName, MethodType.methodType(returnType))
                    .asType(MethodType.methodType(returnType, Object.class));
        } catch (NoSuchMethodException | IllegalAccessException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }
}
