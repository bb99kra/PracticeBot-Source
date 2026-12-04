/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.function.BiFunction;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConversionImpl;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface DataComponentValueConverterRegistry$Conversion<I, O>
extends Examinable {
    @NotNull
    public static <I1, O1> DataComponentValueConverterRegistry$Conversion<I1, O1> convert(@NotNull Class<I1> clazz, @NotNull Class<O1> clazz2, @NotNull BiFunction<Key, I1, O1> biFunction) {
        return new DataComponentValueConversionImpl<I1, O1>(Objects.requireNonNull(clazz, "src"), Objects.requireNonNull(clazz2, "dst"), Objects.requireNonNull(biFunction, "op"));
    }

    @Contract(pure=true)
    @NotNull
    public Class<I> source();

    @Contract(pure=true)
    @NotNull
    public Class<O> destination();

    @NotNull
    public O convert(@NotNull Key var1, @NotNull I var2);
}

