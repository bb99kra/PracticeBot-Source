/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.NBTComponentImpl;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class BlockNBTComponentImpl
extends NBTComponentImpl<BlockNBTComponent, BlockNBTComponent$Builder>
implements BlockNBTComponent {
    private final BlockNBTComponent$Pos pos;

    static BlockNBTComponent create(@NotNull List<? extends ComponentLike> list, @NotNull Style style, String string, boolean bl2, @Nullable ComponentLike componentLike, @NotNull BlockNBTComponent$Pos blockNBTComponent$Pos) {
        return new BlockNBTComponentImpl(ComponentLike.asComponents(list, IS_NOT_EMPTY), Objects.requireNonNull(style, "style"), Objects.requireNonNull(string, "nbtPath"), bl2, ComponentLike.unbox(componentLike), Objects.requireNonNull(blockNBTComponent$Pos, "pos"));
    }

    BlockNBTComponentImpl(@NotNull List<Component> list, @NotNull Style style, String string, boolean bl2, @Nullable Component component, @NotNull BlockNBTComponent$Pos blockNBTComponent$Pos) {
        super(list, style, string, bl2, component);
        this.pos = blockNBTComponent$Pos;
    }

    @Override
    @NotNull
    public BlockNBTComponent nbtPath(@NotNull String string) {
        if (Objects.equals(this.nbtPath, string)) {
            return this;
        }
        return BlockNBTComponentImpl.create(this.children, this.style, string, this.interpret, this.separator, this.pos);
    }

    @Override
    @NotNull
    public BlockNBTComponent interpret(boolean bl2) {
        if (this.interpret == bl2) {
            return this;
        }
        return BlockNBTComponentImpl.create(this.children, this.style, this.nbtPath, bl2, this.separator, this.pos);
    }

    @Override
    @Nullable
    public Component separator() {
        return this.separator;
    }

    @Override
    @NotNull
    public BlockNBTComponent separator(@Nullable ComponentLike componentLike) {
        return BlockNBTComponentImpl.create(this.children, this.style, this.nbtPath, this.interpret, componentLike, this.pos);
    }

    @Override
    @NotNull
    public BlockNBTComponent$Pos pos() {
        return this.pos;
    }

    @Override
    @NotNull
    public BlockNBTComponent pos(@NotNull BlockNBTComponent$Pos blockNBTComponent$Pos) {
        return BlockNBTComponentImpl.create(this.children, this.style, this.nbtPath, this.interpret, this.separator, blockNBTComponent$Pos);
    }

    @Override
    @NotNull
    public BlockNBTComponent children(@NotNull List<? extends ComponentLike> list) {
        return BlockNBTComponentImpl.create(list, this.style, this.nbtPath, this.interpret, this.separator, this.pos);
    }

    @Override
    @NotNull
    public BlockNBTComponent style(@NotNull Style style) {
        return BlockNBTComponentImpl.create(this.children, style, this.nbtPath, this.interpret, this.separator, this.pos);
    }

    @Override
    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof BlockNBTComponent)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        BlockNBTComponent blockNBTComponent = (BlockNBTComponent)object;
        return Objects.equals(this.pos, blockNBTComponent.pos());
    }

    @Override
    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.pos.hashCode();
        return n2;
    }

    @Override
    public String toString() {
        return Internals.toString(this);
    }

    @Override
    public BlockNBTComponent$Builder toBuilder() {
        return new BlockNBTComponentImpl$BuilderImpl(this);
    }
}

