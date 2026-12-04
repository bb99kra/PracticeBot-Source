/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.plugin.Plugin
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation;

import java.lang.reflect.InvocationTargetException;
import nexus.libs.megavex.scoreboardlibrary.api.exception.NoPacketAdapterAvailableException;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PacketAdapterProvider;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PacketAdapterLoader {
    private PacketAdapterLoader() {
    }

    @NotNull
    public static PacketAdapterProvider loadPacketAdapter(Plugin plugin) {
        Class<?> clazz = PacketAdapterLoader.findAndLoadImplementationClass();
        if (clazz == null) {
            throw new NoPacketAdapterAvailableException();
        }
        try {
            return (PacketAdapterProvider)clazz.getConstructors()[0].newInstance(plugin);
        }
        catch (IllegalAccessException | InstantiationException | InvocationTargetException reflectiveOperationException) {
            throw new RuntimeException("couldn't initialize packet adapter", reflectiveOperationException);
        }
    }

    @Nullable
    private static Class<?> findAndLoadImplementationClass() {
        int n2;
        String string = Bukkit.getServer().getBukkitVersion();
        int n3 = string.indexOf(45);
        if (n3 != -1) {
            string = string.substring(0, n3);
        }
        if ((n2 = string.indexOf(".build")) != -1) {
            string = string.substring(0, n2);
        }
        return PacketAdapterLoader.tryLoadVersion(string);
    }

    @Nullable
    private static Class<?> tryLoadVersion(@NotNull String string) {
        switch (string) {
            case "1.7.10": 
            case "1.8": 
            case "1.8.3": 
            case "1.8.4": 
            case "1.8.5": 
            case "1.8.6": 
            case "1.8.7": 
            case "1.8.8": 
            case "1.9": 
            case "1.9.2": 
            case "1.9.4": 
            case "1.10.2": 
            case "1.11": 
            case "1.11.2": 
            case "1.12": 
            case "1.12.1": 
            case "1.12.2": {
                try {
                    return Class.forName("nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.PacketAdapterProviderImpl");
                }
                catch (ClassNotFoundException classNotFoundException) {
                    return null;
                }
            }
            case "1.13": 
            case "1.13.1": 
            case "1.13.2": 
            case "1.14": 
            case "1.14.1": 
            case "1.14.2": 
            case "1.14.3": 
            case "1.14.4": 
            case "1.15": 
            case "1.15.1": 
            case "1.15.2": 
            case "1.16": 
            case "1.16.1": 
            case "1.16.2": 
            case "1.16.3": 
            case "1.16.4": 
            case "1.16.5": 
            case "1.17": 
            case "1.17.1": 
            case "1.18": 
            case "1.18.1": 
            case "1.18.2": 
            case "1.19": 
            case "1.19.1": 
            case "1.19.2": 
            case "1.19.3": 
            case "1.19.4": 
            case "1.20": 
            case "1.20.1": 
            case "1.20.2": 
            case "1.20.3": 
            case "1.20.4": 
            case "1.20.5": 
            case "1.20.6": 
            case "1.21": 
            case "1.21.1": 
            case "1.21.2": 
            case "1.21.3": 
            case "1.21.4": 
            case "1.21.5": 
            case "1.21.6": 
            case "1.21.7": 
            case "1.21.8": 
            case "1.21.9": 
            case "1.21.10": 
            case "1.21.11": 
            case "26.1": 
            case "26.1.1": 
            case "26.1.2": {
                return PacketAdapterLoader.tryLoadModern();
            }
        }
        String string2 = "net.mega".concat("vex.scoreboardlibrary.forceModern");
        if (System.getProperty(string2, "").equalsIgnoreCase("true")) {
            return PacketAdapterLoader.tryLoadModern();
        }
        return null;
    }

    private static Class<?> tryLoadModern() {
        try {
            return Class.forName("nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAdapterProviderImpl");
        }
        catch (ClassNotFoundException classNotFoundException) {
            return null;
        }
    }
}

