/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$LocalPosImpl;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent$LocalPos
extends BlockNBTComponent$Pos {
    @NotNull
    public static BlockNBTComponent$LocalPos localPos(double d2, double d3, double d4) {
        return new BlockNBTComponentImpl$LocalPosImpl(d2, d3, d4);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static BlockNBTComponent$LocalPos of(double d2, double d3, double d4) {
        return new BlockNBTComponentImpl$LocalPosImpl(d2, d3, d4);
    }

    public double left();

    public double up();

    public double forwards();
}

