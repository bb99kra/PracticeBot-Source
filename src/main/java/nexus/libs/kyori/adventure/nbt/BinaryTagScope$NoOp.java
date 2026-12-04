/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import nexus.libs.kyori.adventure.nbt.BinaryTagScope;

public final class BinaryTagScope$NoOp
implements BinaryTagScope {
    static final BinaryTagScope$NoOp INSTANCE = new BinaryTagScope$NoOp();

    private BinaryTagScope$NoOp() {
    }

    @Override
    public void close() {
    }
}

