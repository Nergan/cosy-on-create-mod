package com.cosyoncreate.mod;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;

public final class Machines {
    private Machines() {
    }

    public static boolean block(BlockState state) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        String namespace = id.getNamespace();
        return namespace.equals("create")
                || namespace.equals("create_aeronautics")
                || namespace.equals("aeronautics")
                || namespace.equals("railways")
                || namespace.equals("copycats")
                || namespace.equals("createdeco")
                || namespace.equals("createaddition")
                || namespace.startsWith("create");
    }

    public static boolean entity(Entity entity) {
        String name = entity.getClass().getName();
        return name.contains("Contraption") || name.contains("Airship");
    }
}
