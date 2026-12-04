/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$LocalPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent$Builder
extends NBTComponentBuilder<BlockNBTComponent, BlockNBTComponent$Builder> {
    @Contract(value="_ -> this")
    @NotNull
    public BlockNBTComponent$Builder pos(@NotNull BlockNBTComponent$Pos var1);

    @Contract(value="_, _, _ -> this")
    @NotNull
    default public BlockNBTComponent$Builder localPos(double d2, double d3, double d4) {
        return this.pos(BlockNBTComponent$LocalPos.localPos(d2, d3, d4));
    }

    @Contract(value="_, _, _ -> this")
    @NotNull
    default public BlockNBTComponent$Builder worldPos(BlockNBTComponent$WorldPos$Coordinate coordinate, BlockNBTComponent$WorldPos$Coordinate coordinate2, BlockNBTComponent$WorldPos$Coordinate coordinate3) {
        return this.pos(BlockNBTComponent$WorldPos.worldPos(coordinate, coordinate2, coordinate3));
    }

    @Contract(value="_, _, _ -> this")
    @NotNull
    default public BlockNBTComponent$Builder absoluteWorldPos(int n2, int n3, int n4) {
        return this.worldPos(BlockNBTComponent$WorldPos$Coordinate.absolute(n2), BlockNBTComponent$WorldPos$Coordinate.absolute(n3), BlockNBTComponent$WorldPos$Coordinate.absolute(n4));
    }

    @Contract(value="_, _, _ -> this")
    @NotNull
    default public BlockNBTComponent$Builder relativeWorldPos(int n2, int n3, int n4) {
        return this.worldPos(BlockNBTComponent$WorldPos$Coordinate.relative(n2), BlockNBTComponent$WorldPos$Coordinate.relative(n3), BlockNBTComponent$WorldPos$Coordinate.relative(n4));
    }
}

