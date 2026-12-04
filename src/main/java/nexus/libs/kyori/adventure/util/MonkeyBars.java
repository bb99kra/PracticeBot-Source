/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import org.jetbrains.annotations.NotNull;

public final class MonkeyBars {
    private MonkeyBars() {
    }

    @SafeVarargs
    @NotNull
    public static <E extends Enum<E>> Set<E> enumSet(Class<E> clazz, E ... EArray) {
        EnumSet<E> enumSet = EnumSet.noneOf(clazz);
        Collections.addAll(enumSet, EArray);
        return Collections.unmodifiableSet(enumSet);
    }

    @NotNull
    public static <T> List<T> addOne(@NotNull List<T> list, T t2) {
        if (list.isEmpty()) {
            return Collections.singletonList(t2);
        }
        ArrayList<T> arrayList = new ArrayList<T>(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(t2);
        return Collections.unmodifiableList(arrayList);
    }

    @SafeVarargs
    @NotNull
    public static <I, O> List<O> nonEmptyArrayToList(@NotNull Function<I, O> function, @NotNull I i2, I ... IArray) {
        ArrayList<O> arrayList = new ArrayList<O>(IArray.length + 1);
        arrayList.add(function.apply(i2));
        for (I i3 : IArray) {
            arrayList.add(Objects.requireNonNull(function.apply(Objects.requireNonNull(i3, "source[?]")), "mapper(source[?])"));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @NotNull
    public static <I, O> List<O> toUnmodifiableList(@NotNull Function<I, O> function, @NotNull Iterable<? extends I> iterable) {
        ArrayList<O> arrayList = iterable instanceof Collection ? new ArrayList<O>(((Collection)iterable).size()) : new ArrayList();
        for (I i2 : iterable) {
            arrayList.add(Objects.requireNonNull(function.apply(Objects.requireNonNull(i2, "source[?]")), "mapper(source[?])"));
        }
        return Collections.unmodifiableList(arrayList);
    }
}

