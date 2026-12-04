/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.Sound$Type;
import nexus.libs.kyori.adventure.sound.SoundImpl;
import org.jetbrains.annotations.NotNull;

final class SoundImpl$Lazy
extends SoundImpl {
    final Supplier<? extends Sound$Type> supplier;

    SoundImpl$Lazy(@NotNull Supplier<? extends Sound$Type> supplier, @NotNull Sound$Source sound$Source, float f2, float f3, OptionalLong optionalLong) {
        super(sound$Source, f2, f3, optionalLong);
        this.supplier = supplier;
    }

    @Override
    @NotNull
    public Key name() {
        return this.supplier.get().key();
    }
}

