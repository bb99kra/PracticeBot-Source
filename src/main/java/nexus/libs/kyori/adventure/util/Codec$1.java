/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import nexus.libs.kyori.adventure.util.Codec;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import org.jetbrains.annotations.NotNull;

class Codec$1
implements Codec<D, E, DX, EX> {
    final /* synthetic */ Codec$Decoder val$decoder;
    final /* synthetic */ Codec$Encoder val$encoder;

    Codec$1() {
        this.val$decoder = var1_1;
        this.val$encoder = var2_2;
    }

    @Override
    @NotNull
    public D decode(@NotNull E e2) {
        return this.val$decoder.decode(e2);
    }

    @Override
    @NotNull
    public E encode(@NotNull D d2) {
        return this.val$encoder.encode(d2);
    }
}

