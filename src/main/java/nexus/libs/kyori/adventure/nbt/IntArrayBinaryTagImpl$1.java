/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.NoSuchElementException;
import java.util.PrimitiveIterator;
import nexus.libs.kyori.adventure.nbt.IntArrayBinaryTagImpl;

class IntArrayBinaryTagImpl$1
implements PrimitiveIterator.OfInt {
    private int index;
    final /* synthetic */ IntArrayBinaryTagImpl this$0;

    IntArrayBinaryTagImpl$1(IntArrayBinaryTagImpl intArrayBinaryTagImpl) {
        this.this$0 = intArrayBinaryTagImpl;
    }

    @Override
    public boolean hasNext() {
        return this.index < this.this$0.value.length - 1;
    }

    @Override
    public int nextInt() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.this$0.value[this.index++];
    }
}

