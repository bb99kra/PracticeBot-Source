/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.Sound$Type;
import nexus.libs.kyori.adventure.sound.SoundStopImpl;
import org.jetbrains.annotations.NotNull;

class SoundStop$3
extends SoundStopImpl {
    final /* synthetic */ Supplier val$sound;

    SoundStop$3(Sound$Source sound$Source, Supplier supplier) {
        this.val$sound = supplier;
        super(sound$Source);
    }

    @Override
    @NotNull
    public Key sound() {
        return ((Sound$Type)this.val$sound.get()).key();
    }
}

