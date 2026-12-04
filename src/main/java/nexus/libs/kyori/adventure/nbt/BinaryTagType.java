/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Impl;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Impl$Numeric;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Reader;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Writer;
import nexus.libs.kyori.adventure.nbt.NumberBinaryTag;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BinaryTagType<T extends BinaryTag>
implements Predicate<BinaryTagType<? extends BinaryTag>> {
    private static final List<BinaryTagType<? extends BinaryTag>> TYPES = new ArrayList<BinaryTagType<? extends BinaryTag>>();

    public abstract byte id();

    abstract boolean numeric();

    @NotNull
    public abstract T read(@NotNull DataInput var1);

    public abstract void write(@NotNull T var1, @NotNull DataOutput var2);

    static <T extends BinaryTag> void writeUntyped(BinaryTagType<? extends BinaryTag> binaryTagType, T t2, DataOutput dataOutput) {
        binaryTagType.write(t2, dataOutput);
    }

    @NotNull
    static BinaryTagType<? extends BinaryTag> binaryTagType(byte by2) {
        for (int i2 = 0; i2 < TYPES.size(); ++i2) {
            BinaryTagType<? extends BinaryTag> binaryTagType = TYPES.get(i2);
            if (binaryTagType.id() != by2) continue;
            return binaryTagType;
        }
        throw new IllegalArgumentException(String.valueOf(by2));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    static BinaryTagType<? extends BinaryTag> of(byte by2) {
        return BinaryTagType.binaryTagType(by2);
    }

    @NotNull
    static <T extends BinaryTag> BinaryTagType<T> register(Class<T> clazz, byte by2, BinaryTagType$Reader<T> binaryTagType$Reader, @Nullable BinaryTagType$Writer<T> binaryTagType$Writer) {
        return BinaryTagType.register(new BinaryTagType$Impl<T>(clazz, by2, binaryTagType$Reader, binaryTagType$Writer));
    }

    @NotNull
    static <T extends NumberBinaryTag> BinaryTagType<T> registerNumeric(Class<T> clazz, byte by2, BinaryTagType$Reader<T> binaryTagType$Reader, BinaryTagType$Writer<T> binaryTagType$Writer) {
        return BinaryTagType.register(new BinaryTagType$Impl$Numeric<T>(clazz, by2, binaryTagType$Reader, binaryTagType$Writer));
    }

    private static <T extends BinaryTag, Y extends BinaryTagType<T>> Y register(Y y2) {
        TYPES.add(y2);
        return y2;
    }

    @Override
    public boolean test(BinaryTagType<? extends BinaryTag> binaryTagType) {
        return this == binaryTagType || this.numeric() && binaryTagType.numeric();
    }
}

