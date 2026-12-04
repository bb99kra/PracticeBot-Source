/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import nexus.libs.kyori.adventure.sound.SoundImpl;
import org.jetbrains.annotations.NotNull;

public interface Sound$Emitter {
    @NotNull
    public static Sound$Emitter self() {
        return SoundImpl.EMITTER_SELF;
    }
}

