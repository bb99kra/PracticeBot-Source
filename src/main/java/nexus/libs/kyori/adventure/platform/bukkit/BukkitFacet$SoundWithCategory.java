/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.SoundCategory
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$Sound;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.SoundStop;
import org.bukkit.SoundCategory;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$SoundWithCategory
extends BukkitFacet$Sound {
    private static final boolean SUPPORTED = MinecraftReflection.hasMethod(Player.class, "stopSound", String.class, MinecraftReflection.findClass("org.bukkit.SoundCategory"));

    BukkitFacet$SoundWithCategory() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    @Override
    public void playSound(@NotNull Player player, Sound sound, @NotNull Vector vector) {
        SoundCategory soundCategory = this.category(sound.source());
        if (soundCategory == null) {
            super.playSound(player, sound, vector);
        } else {
            String string = BukkitFacet$SoundWithCategory.name(sound.name());
            player.playSound(vector.toLocation(player.getWorld()), string, soundCategory, sound.volume(), sound.pitch());
        }
    }

    @Override
    public void stopSound(@NotNull Player player, @NotNull SoundStop soundStop) {
        SoundCategory soundCategory = this.category(soundStop.source());
        if (soundCategory == null) {
            super.stopSound(player, soundStop);
        } else {
            String string = BukkitFacet$SoundWithCategory.name(soundStop.sound());
            player.stopSound(string, soundCategory);
        }
    }

    @Nullable
    private SoundCategory category(Sound$Source sound$Source) {
        if (sound$Source == null) {
            return null;
        }
        if (sound$Source == Sound$Source.MASTER) {
            return SoundCategory.MASTER;
        }
        if (sound$Source == Sound$Source.MUSIC) {
            return SoundCategory.MUSIC;
        }
        if (sound$Source == Sound$Source.RECORD) {
            return SoundCategory.RECORDS;
        }
        if (sound$Source == Sound$Source.WEATHER) {
            return SoundCategory.WEATHER;
        }
        if (sound$Source == Sound$Source.BLOCK) {
            return SoundCategory.BLOCKS;
        }
        if (sound$Source == Sound$Source.HOSTILE) {
            return SoundCategory.HOSTILE;
        }
        if (sound$Source == Sound$Source.NEUTRAL) {
            return SoundCategory.NEUTRAL;
        }
        if (sound$Source == Sound$Source.PLAYER) {
            return SoundCategory.PLAYERS;
        }
        if (sound$Source == Sound$Source.AMBIENT) {
            return SoundCategory.AMBIENT;
        }
        if (sound$Source == Sound$Source.VOICE) {
            return SoundCategory.VOICE;
        }
        Knob.logUnsupported(this, (Object)sound$Source);
        return null;
    }
}

