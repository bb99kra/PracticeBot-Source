/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$Tokens;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$WorldPosImpl
implements BlockNBTComponent$WorldPos {
    private final BlockNBTComponent$WorldPos$Coordinate x;
    private final BlockNBTComponent$WorldPos$Coordinate y;
    private final BlockNBTComponent$WorldPos$Coordinate z;

    BlockNBTComponentImpl$WorldPosImpl(BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate, BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate2, BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate3) {
        this.x = Objects.requireNonNull(blockNBTComponent$WorldPos$Coordinate, "x");
        this.y = Objects.requireNonNull(blockNBTComponent$WorldPos$Coordinate2, "y");
        this.z = Objects.requireNonNull(blockNBTComponent$WorldPos$Coordinate3, "z");
    }

    @Override
    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate x() {
        return this.x;
    }

    @Override
    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate y() {
        return this.y;
    }

    @Override
    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate z() {
        return this.z;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("x", this.x), ExaminableProperty.of("y", this.y), ExaminableProperty.of("z", this.z));
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof BlockNBTComponent$WorldPos)) {
            return false;
        }
        BlockNBTComponent$WorldPos blockNBTComponent$WorldPos = (BlockNBTComponent$WorldPos)object;
        return this.x.equals(blockNBTComponent$WorldPos.x()) && this.y.equals(blockNBTComponent$WorldPos.y()) && this.z.equals(blockNBTComponent$WorldPos.z());
    }

    public int hashCode() {
        int n2 = this.x.hashCode();
        n2 = 31 * n2 + this.y.hashCode();
        n2 = 31 * n2 + this.z.hashCode();
        return n2;
    }

    public String toString() {
        return this.x.toString() + ' ' + this.y.toString() + ' ' + this.z.toString();
    }

    @Override
    @NotNull
    public String asString() {
        return BlockNBTComponentImpl$Tokens.serializeCoordinate(this.x()) + ' ' + BlockNBTComponentImpl$Tokens.serializeCoordinate(this.y()) + ' ' + BlockNBTComponentImpl$Tokens.serializeCoordinate(this.z());
    }
}

