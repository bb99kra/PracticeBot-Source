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
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$WorldPos$Coordinate$Type;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl
implements BlockNBTComponent$WorldPos$Coordinate {
    private final int value;
    private final BlockNBTComponent$WorldPos$Coordinate$Type type;

    BlockNBTComponentImpl$WorldPosImpl$CoordinateImpl(int n2, @NotNull BlockNBTComponent$WorldPos$Coordinate$Type blockNBTComponent$WorldPos$Coordinate$Type) {
        this.value = n2;
        this.type = Objects.requireNonNull(blockNBTComponent$WorldPos$Coordinate$Type, "type");
    }

    @Override
    public int value() {
        return this.value;
    }

    @Override
    @NotNull
    public BlockNBTComponent$WorldPos$Coordinate$Type type() {
        return this.type;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("value", this.value), ExaminableProperty.of("type", (Object)this.type));
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof BlockNBTComponent$WorldPos$Coordinate)) {
            return false;
        }
        BlockNBTComponent$WorldPos$Coordinate blockNBTComponent$WorldPos$Coordinate = (BlockNBTComponent$WorldPos$Coordinate)object;
        return this.value() == blockNBTComponent$WorldPos$Coordinate.value() && this.type() == blockNBTComponent$WorldPos$Coordinate.type();
    }

    public int hashCode() {
        int n2 = this.value;
        n2 = 31 * n2 + this.type.hashCode();
        return n2;
    }

    public String toString() {
        return (this.type == BlockNBTComponent$WorldPos$Coordinate$Type.RELATIVE ? "~" : "") + this.value;
    }
}

