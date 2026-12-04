/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.OutputStream;

class IOStreamUtil$2
extends OutputStream {
    final /* synthetic */ OutputStream val$stream;

    IOStreamUtil$2(OutputStream outputStream) {
        this.val$stream = outputStream;
    }

    @Override
    public void write(int n2) {
        this.val$stream.write(n2);
    }

    @Override
    public void write(byte[] byArray) {
        this.val$stream.write(byArray);
    }

    @Override
    public void write(byte[] byArray, int n2, int n3) {
        this.val$stream.write(byArray, n2, n3);
    }
}

