/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$LocalPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.ScopedComponent;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent
extends NBTComponent<BlockNBTComponent, BlockNBTComponent$Builder>,
ScopedComponent<BlockNBTComponent> {
    @NotNull
    public BlockNBTComponent$Pos pos();

    @Contract(pure=true)
    @NotNull
    public BlockNBTComponent pos(@NotNull BlockNBTComponent$Pos var1);

    @Contract(pure=true)
    @NotNull
    default public BlockNBTComponent localPos(double d2, double d3, double d4) {
        return this.pos(BlockNBTComponent$LocalPos.localPos(d2, d3, d4));
    }

    @Contract(pure=true)
    @NotNull
    default public BlockNBTComponent worldPos(BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate, BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate2, BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate3) {
        return this.pos(BlockNBTComponent$WorldPos.worldPos(blockNBTComponent$WorldPos$Coordinate, blockNBTComponent$WorldPos$Coordinate2, blockNBTComponent$WorldPos$Coordinate3));
    }

    @Contract(pure=true)
    @NotNull
    default public BlockNBTComponent absoluteWorldPos(int n2, int n3, int n4) {
        return this.worldPos(BlockNBTComponent$WorldPos$Coordinate.absolute(n2), BlockNBTComponent$WorldPos$Coordinate.absolute(n3), BlockNBTComponent$WorldPos$Coordinate.absolute(n4));
    }

    @Contract(pure=true)
    @NotNull
    default public BlockNBTComponent relativeWorldPos(int n2, int n3, int n4) {
        return this.worldPos(BlockNBTComponent$WorldPos$Coordinate.relative(n2), BlockNBTComponent$WorldPos$Coordinate.relative(n3), BlockNBTComponent$WorldPos$Coordinate.relative(n4));
    }

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat(Stream.of(ExaminableProperty.of("pos", this.pos())), NBTComponent.super.examinableProperties());
    }
}

