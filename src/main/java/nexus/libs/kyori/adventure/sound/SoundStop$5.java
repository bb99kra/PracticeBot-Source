/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.SoundStopImpl;
import org.jetbrains.annotations.NotNull;

class SoundStop$5
extends SoundStopImpl {
    final /* synthetic */ Key val$sound;

    SoundStop$5(Sound$Source sound$Source, Key key) {
        this.val$sound = key;
        super(sound$Source);
    }

    @Override
    @NotNull
    public Key sound() {
        return this.val$sound;
    }
}

