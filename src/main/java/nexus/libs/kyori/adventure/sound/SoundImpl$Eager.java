/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.SoundImpl;
import org.jetbrains.annotations.NotNull;

final class SoundImpl$Eager
extends SoundImpl {
    final Key name;

    SoundImpl$Eager(@NotNull Key key, @NotNull Sound$Source sound$Source, float f2, float f3, OptionalLong optionalLong) {
        super(sound$Source, f2, f3, optionalLong);
        this.name = key;
    }

    @Override
    @NotNull
    public Key name() {
        return this.name;
    }
}

