/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.platform.facet.Facet;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import org.jetbrains.annotations.NotNull;

public interface Facet$EntitySound<V, M>
extends Facet<V> {
    public M createForSelf(V var1, Sound var2);

    public M createForEmitter(Sound var1, Sound$Emitter var2);

    public void playSound(@NotNull V var1, M var2);
}

