/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate$Type;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent$WorldPos$Coordinate
extends Examinable {
    @NotNull
    public static BlockNBTComponent$WorldPos$Coordinate absolute(int n2) {
        return BlockNBTComponent$WorldPos$Coordinate.coordinate(n2, BlockNBTComponent$WorldPos$Coordinate$Type.ABSOLUTE);
    }

    @NotNull
    public static BlockNBTComponent$WorldPos$Coordinate relative(int n2) {
        return BlockNBTComponent$WorldPos$Coordinate.coordinate(n2, BlockNBTComponent$WorldPos$Coordinate$Type.RELATIVE);
    }

    @NotNull
    public static BlockNBTComponent$WorldPos$Coordinate coordinate(int n2, @NotNull BlockNBTComponent$WorldPos$Coordinate$Type blockNBTComponent$WorldPos$Coordinate$Type) {
        return new BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl(n2, blockNBTComponent$WorldPos$Coordinate$Type);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static BlockNBTComponent$WorldPos$Coordinate of(int n2, @NotNull BlockNBTComponent$WorldPos$Coordinate$Type blockNBTComponent$WorldPos$Coordinate$Type) {
        return new BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl(n2, blockNBTComponent$WorldPos$Coordinate$Type);
    }

    public int value();

    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate$Type type();
}

