/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

public final class MinecraftClasses {
    private static final String CB_PACKAGE = Bukkit.getServer().getClass().getPackage().getName();

    private MinecraftClasses() {
    }

    @NotNull
    public static String craftBukkit(String string) {
        return CB_PACKAGE + '.' + string;
    }
}

