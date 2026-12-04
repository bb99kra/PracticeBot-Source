/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$LocalPos;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$Tokens;
import nexus.libs.kyori.adventure.util.ShadyPines;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$LocalPosImpl
implements BlockNBTComponent$LocalPos {
    private final double left;
    private final double up;
    private final double forwards;

    BlockNBTComponentImpl$LocalPosImpl(double d2, double d3, double d4) {
        this.left = d2;
        this.up = d3;
        this.forwards = d4;
    }

    @Override
    public double left() {
        return this.left;
    }

    @Override
    public double up() {
        return this.up;
    }

    @Override
    public double forwards() {
        return this.forwards;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("left", this.left), ExaminableProperty.of("up", this.up), ExaminableProperty.of("forwards", this.forwards));
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof BlockNBTComponent$LocalPos)) {
            return false;
        }
        BlockNBTComponent$LocalPos blockNBTComponent$LocalPos = (BlockNBTComponent$LocalPos)object;
        return ShadyPines.equals(blockNBTComponent$LocalPos.left(), this.left()) && ShadyPines.equals(blockNBTComponent$LocalPos.up(), this.up()) && ShadyPines.equals(blockNBTComponent$LocalPos.forwards(), this.forwards());
    }

    public int hashCode() {
        int n2 = Double.hashCode(this.left);
        n2 = 31 * n2 + Double.hashCode(this.up);
        n2 = 31 * n2 + Double.hashCode(this.forwards);
        return n2;
    }

    public String toString() {
        return String.format("^%f ^%f ^%f", this.left, this.up, this.forwards);
    }

    @Override
    @NotNull
    public String asString() {
        return BlockNBTComponentImpl$Tokens.serializeLocal(this.left) + ' ' + BlockNBTComponentImpl$Tokens.serializeLocal(this.up) + ' ' + BlockNBTComponentImpl$Tokens.serializeLocal(this.forwards);
    }
}

