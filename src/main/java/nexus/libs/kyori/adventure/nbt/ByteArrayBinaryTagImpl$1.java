/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.Iterator;
import nexus.libs.kyori.adventure.nbt.ByteArrayBinaryTagImpl;

class ByteArrayBinaryTagImpl$1
implements Iterator<Byte> {
    private int index;
    final /* synthetic */ ByteArrayBinaryTagImpl this$0;

    ByteArrayBinaryTagImpl$1(ByteArrayBinaryTagImpl byteArrayBinaryTagImpl) {
        this.this$0 = byteArrayBinaryTagImpl;
    }

    @Override
    public boolean hasNext() {
        return this.index < this.this$0.value.length - 1;
    }

    @Override
    public Byte next() {
        return this.this$0.value[this.index++];
    }
}

