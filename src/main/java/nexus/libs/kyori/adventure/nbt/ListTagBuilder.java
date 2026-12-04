/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.List;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.ListBinaryTagImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ListTagBuilder<T extends BinaryTag>
implements ListBinaryTag$Builder<T> {
    private static final int DEFAULT_CAPACITY = -1;
    @Nullable
    private List<BinaryTag> tags;
    private final boolean permitsHeterogeneity;
    private BinaryTagType<? extends BinaryTag> elementType;
    private final int initialCapacity;

    ListTagBuilder(boolean bl2) {
        this(bl2, BinaryTagTypes.END);
    }

    ListTagBuilder(boolean bl2, int n2) {
        this(bl2, BinaryTagTypes.END, n2);
    }

    ListTagBuilder(boolean bl2, BinaryTagType<? extends BinaryTag> binaryTagType) {
        this(bl2, binaryTagType, -1);
    }

    ListTagBuilder(boolean bl2, BinaryTagType<? extends BinaryTag> binaryTagType, int n2) {
        this.permitsHeterogeneity = bl2;
        this.elementType = binaryTagType;
        this.initialCapacity = n2;
    }

    @Override
    public ListBinaryTag$Builder<T> add(BinaryTag binaryTag) {
        this.elementType = ListBinaryTagImpl.validateTagType(binaryTag, this.elementType, this.permitsHeterogeneity);
        if (this.tags == null) {
            if (this.initialCapacity != -1) {
                if (this.initialCapacity < 0) {
                    throw new IllegalArgumentException("initialCapacity cannot be less than 0, was " + this.initialCapacity);
                }
                this.tags = new ArrayList<BinaryTag>(this.initialCapacity);
            } else {
                this.tags = new ArrayList<BinaryTag>();
            }
        }
        this.tags.add(binaryTag);
        return this;
    }

    @Override
    public ListBinaryTag$Builder<T> add(Iterable<? extends T> iterable) {
        for (BinaryTag binaryTag : iterable) {
            this.add(binaryTag);
        }
        return this;
    }

    @Override
    @NotNull
    public ListBinaryTag build() {
        if (this.tags == null) {
            return ListBinaryTag.empty();
        }
        return new ListBinaryTagImpl(this.elementType, this.permitsHeterogeneity, new ArrayList<BinaryTag>(this.tags));
    }
}

