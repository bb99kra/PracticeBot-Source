/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.sound;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.SoundStopImpl;
import org.jetbrains.annotations.Nullable;

class SoundStop$4
extends SoundStopImpl {
    SoundStop$4(Sound$Source sound$Source) {
        super(sound$Source);
    }

    @Override
    @Nullable
    public Key sound() {
        return null;
    }
}

