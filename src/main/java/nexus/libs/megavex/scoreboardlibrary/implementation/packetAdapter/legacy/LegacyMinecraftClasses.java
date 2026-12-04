/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

public final class LegacyMinecraftClasses {
    private static final String NMS_VERSION_STRING = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];

    private LegacyMinecraftClasses() {
    }

    @NotNull
    public static String server(String string) {
        return "net.minecraft.server." + NMS_VERSION_STRING + "." + string;
    }
}

