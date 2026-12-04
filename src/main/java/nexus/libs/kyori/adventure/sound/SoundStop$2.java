/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.Sound$Type;
import nexus.libs.kyori.adventure.sound.SoundStopImpl;
import org.jetbrains.annotations.NotNull;

class SoundStop$2
extends SoundStopImpl {
    final /* synthetic */ Sound$Type val$sound;

    SoundStop$2(Sound$Source sound$Source, Sound$Type sound$Type) {
        this.val$sound = sound$Type;
        super(sound$Source);
    }

    @Override
    @NotNull
    public Key sound() {
        return this.val$sound.key();
    }
}

