/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.Map;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.ByteArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.ByteBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.DoubleBinaryTag;
import nexus.libs.kyori.adventure.nbt.FloatBinaryTag;
import nexus.libs.kyori.adventure.nbt.IntArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.IntBinaryTag;
import nexus.libs.kyori.adventure.nbt.LongArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.LongBinaryTag;
import nexus.libs.kyori.adventure.nbt.ShortBinaryTag;
import nexus.libs.kyori.adventure.nbt.StringBinaryTag;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface CompoundTagSetter<R> {
    @NotNull
    public R put(@NotNull String var1, @NotNull BinaryTag var2);

    @NotNull
    public R put(@NotNull CompoundBinaryTag var1);

    @NotNull
    public R put(@NotNull Map<String, ? extends BinaryTag> var1);

    @NotNull
    default public R remove(@NotNull String string) {
        return this.remove(string, null);
    }

    @NotNull
    public R remove(@NotNull String var1, @Nullable Consumer<? super BinaryTag> var2);

    @NotNull
    default public R putBoolean(@NotNull String string, boolean bl2) {
        return this.put(string, bl2 ? ByteBinaryTag.ONE : ByteBinaryTag.ZERO);
    }

    @NotNull
    default public R putByte(@NotNull String string, byte by2) {
        return this.put(string, ByteBinaryTag.byteBinaryTag(by2));
    }

    @NotNull
    default public R putShort(@NotNull String string, short s2) {
        return this.put(string, ShortBinaryTag.shortBinaryTag(s2));
    }

    @NotNull
    default public R putInt(@NotNull String string, int n2) {
        return this.put(string, IntBinaryTag.intBinaryTag(n2));
    }

    @NotNull
    default public R putLong(@NotNull String string, long l2) {
        return this.put(string, LongBinaryTag.longBinaryTag(l2));
    }

    @NotNull
    default public R putFloat(@NotNull String string, float f2) {
        return this.put(string, FloatBinaryTag.floatBinaryTag(f2));
    }

    @NotNull
    default public R putDouble(@NotNull String string, double d2) {
        return this.put(string, DoubleBinaryTag.doubleBinaryTag(d2));
    }

    @NotNull
    default public R putByteArray(@NotNull String string, byte[] byArray) {
        return this.put(string, ByteArrayBinaryTag.byteArrayBinaryTag(byArray));
    }

    @NotNull
    default public R putString(@NotNull String string, @NotNull String string2) {
        return this.put(string, StringBinaryTag.stringBinaryTag(string2));
    }

    @NotNull
    default public R putIntArray(@NotNull String string, int[] nArray) {
        return this.put(string, IntArrayBinaryTag.intArrayBinaryTag(nArray));
    }

    @NotNull
    default public R putLongArray(@NotNull String string, long[] lArray) {
        return this.put(string, LongArrayBinaryTag.longArrayBinaryTag(lArray));
    }
}

