/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.NoSuchElementException;
import java.util.PrimitiveIterator;
import nexus.libs.kyori.adventure.nbt.LongArrayBinaryTagImpl;

class LongArrayBinaryTagImpl$1
implements PrimitiveIterator.OfLong {
    private int index;
    final /* synthetic */ LongArrayBinaryTagImpl this$0;

    LongArrayBinaryTagImpl$1(LongArrayBinaryTagImpl longArrayBinaryTagImpl) {
        this.this$0 = longArrayBinaryTagImpl;
    }

    @Override
    public boolean hasNext() {
        return this.index < this.this$0.value.length - 1;
    }

    @Override
    public long nextLong() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.this$0.value[this.index++];
    }
}

