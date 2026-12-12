package com.sakuraryoko.unplugged_afk.impl.commands;

import com.mojang.serialization.MapCodec;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionProviderCheck;
import net.minecraft.server.permissions.PermissionSet;

public class AlwaysFalse implements PermissionCheck {
    public static final AlwaysFalse INSTANCE = new AlwaysFalse();
    public static final PermissionProviderCheck<?> ALWAYS_FALSE = new PermissionProviderCheck<>(INSTANCE);
    public static final MapCodec<AlwaysFalse> MAP_CODEC = MapCodec.unit(INSTANCE);

    private AlwaysFalse() {
    }

    @Override
    public boolean check(PermissionSet source) {
        return false;
    }

    @Override
    public MapCodec<AlwaysFalse> codec() {
        return MAP_CODEC;
    }
}
