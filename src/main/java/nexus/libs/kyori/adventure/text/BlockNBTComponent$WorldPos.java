/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$WorldPosImpl;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent$WorldPos
extends BlockNBTComponent$Pos {
    @NotNull
    public static BlockNBTComponent$WorldPos worldPos(@NotNull BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate, @NotNull BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate2, @NotNull BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate3) {
        return new BlockNBTComponentImpl$WorldPosImpl(blockNBTComponent$WorldPos$Coordinate, blockNBTComponent$WorldPos$Coordinate2, blockNBTComponent$WorldPos$Coordinate3);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static BlockNBTComponent$WorldPos of(@NotNull BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate, @NotNull BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate2, @NotNull BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate3) {
        return new BlockNBTComponentImpl$WorldPosImpl(blockNBTComponent$WorldPos$Coordinate, blockNBTComponent$WorldPos$Coordinate2, blockNBTComponent$WorldPos$Coordinate3);
    }

    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate x();

    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate y();

    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate z();
}

