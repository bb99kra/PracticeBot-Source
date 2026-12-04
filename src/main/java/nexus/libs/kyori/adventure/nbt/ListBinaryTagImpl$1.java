/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.Iterator;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTagImpl;

class ListBinaryTagImpl$1
implements Iterator<BinaryTag> {
    final /* synthetic */ Iterator val$iterator;
    final /* synthetic */ ListBinaryTagImpl this$0;

    ListBinaryTagImpl$1() {
        this.this$0 = var1_1;
        this.val$iterator = var2_2;
    }

    @Override
    public boolean hasNext() {
        return this.val$iterator.hasNext();
    }

    @Override
    public BinaryTag next() {
        return (BinaryTag)this.val$iterator.next();
    }

    @Override
    public void forEachRemaining(Consumer<? super BinaryTag> consumer) {
        this.val$iterator.forEachRemaining(consumer);
    }
}

