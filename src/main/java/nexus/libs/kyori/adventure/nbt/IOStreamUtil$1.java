/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;

class IOStreamUtil$1
extends InputStream {
    final /* synthetic */ InputStream val$stream;

    IOStreamUtil$1(InputStream inputStream) {
        this.val$stream = inputStream;
    }

    @Override
    public int read() {
        return this.val$stream.read();
    }

    @Override
    public int read(byte[] byArray) {
        return this.val$stream.read(byArray);
    }

    @Override
    public int read(byte[] byArray, int n2, int n3) {
        return this.val$stream.read(byArray, n2, n3);
    }
}

