/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$Position;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Facet$Sound;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.SoundStop;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$Sound
extends BukkitFacet$Position
implements Facet$Sound<Player, Vector> {
    private static final boolean KEY_SUPPORTED = MinecraftReflection.hasClass("org.bukkit.NamespacedKey");
    private static final boolean STOP_SUPPORTED = MinecraftReflection.hasMethod(Player.class, "stopSound", String.class);
    private static final MethodHandle STOP_ALL_SUPPORTED = MinecraftReflection.findMethod(Player.class, "stopAllSounds", Void.TYPE, new Class[0]);

    BukkitFacet$Sound() {
    }

    @Override
    public void playSound(@NotNull Player player, Sound sound, @NotNull Vector vector) {
        String string = BukkitFacet$Sound.name(sound.name());
        Location location = vector.toLocation(player.getWorld());
        player.playSound(location, string, sound.volume(), sound.pitch());
    }

    @Override
    public void stopSound(@NotNull Player player, @NotNull SoundStop soundStop) {
        if (STOP_SUPPORTED) {
            String string = BukkitFacet$Sound.name(soundStop.sound());
            if (string.isEmpty() && STOP_ALL_SUPPORTED != null) {
                try {
                    STOP_ALL_SUPPORTED.invoke(player);
                }
                catch (Throwable throwable) {
                    Knob.logError(throwable, "Could not invoke stopAllSounds on %s", player);
                }
                return;
            }
            player.stopSound(string);
        }
    }

    @NotNull
    protected static String name(@Nullable Key key) {
        if (key == null) {
            return "";
        }
        if (KEY_SUPPORTED) {
            return key.asString();
        }
        return key.value();
    }
}

