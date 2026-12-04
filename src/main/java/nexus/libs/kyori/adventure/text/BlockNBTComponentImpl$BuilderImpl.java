/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractNBTComponentBuilder;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl$BuilderImpl
extends AbstractNBTComponentBuilder<BlockNBTComponent, BlockNBTComponent$Builder>
implements BlockNBTComponent$Builder {
    @Nullable
    private BlockNBTComponent$Pos pos;

    BlockNBTComponentImpl$BuilderImpl() {
    }

    BlockNBTComponentImpl$BuilderImpl(@NotNull BlockNBTComponent blockNBTComponent) {
        super(blockNBTComponent);
        this.pos = blockNBTComponent.pos();
    }

    @Override
    public BlockNBTComponent$Builder pos(@NotNull BlockNBTComponent$Pos blockNBTComponent$Pos) {
        this.pos = Objects.requireNonNull(blockNBTComponent$Pos, "pos");
        return this;
    }

    @Override
    @NotNull
    public BlockNBTComponent build() {
        if (this.nbtPath == null) {
            throw new IllegalStateException("nbt path must be set");
        }
        if (this.pos == null) {
            throw new IllegalStateException("pos must be set");
        }
        return BlockNBTComponentImpl.create(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.separator, this.pos);
    }
}

