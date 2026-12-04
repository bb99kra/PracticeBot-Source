/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import nexus.libs.kyori.adventure.util.Codec$1;
import nexus.libs.kyori.adventure.util.Codec$2;
import nexus.libs.kyori.adventure.util.Codec$Decoder;
import nexus.libs.kyori.adventure.util.Codec$Encoder;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public interface Codec<D, E, DX extends Throwable, EX extends Throwable> {
    @NotNull
    public static <D, E, DX extends Throwable, EX extends Throwable> Codec<D, E, DX, EX> codec(@NotNull Codec$Decoder<D, E, DX> codec$Decoder, @NotNull Codec$Encoder<D, E, EX> codec$Encoder) {
        return new Codec$1(codec$Decoder, codec$Encoder);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static <D, E, DX extends Throwable, EX extends Throwable> Codec<D, E, DX, EX> of(@NotNull Codec$Decoder<D, E, DX> codec$Decoder, @NotNull Codec$Encoder<D, E, EX> codec$Encoder) {
        return new Codec$2(codec$Decoder, codec$Encoder);
    }

    @NotNull
    public D decode(@NotNull E var1);

    @NotNull
    public E encode(@NotNull D var1);
}

