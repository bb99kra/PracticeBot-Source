/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import nexus.libs.kyori.adventure.util.HSVLike;
import org.jetbrains.annotations.NotNull;

public interface RGBLike {
    public int red();

    public int green();

    public int blue();

    @NotNull
    default public HSVLike asHSV() {
        return HSVLike.fromRGB(this.red(), this.green(), this.blue());
    }
}

