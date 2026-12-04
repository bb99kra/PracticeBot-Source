/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Collection;
import java.util.LinkedList;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public interface Facet<V> {
    @SafeVarargs
    @NotNull
    public static <V, F extends Facet<? extends V>> Collection<F> of(Supplier<F> ... supplierArray) {
        LinkedList<Facet> linkedList = new LinkedList<Facet>();
        for (Supplier<F> supplier : supplierArray) {
            Facet facet;
            try {
                facet = (Facet)supplier.get();
            }
            catch (NoClassDefFoundError noClassDefFoundError) {
                Knob.logMessage("Skipped facet: %s", supplier.getClass().getName());
                continue;
            }
            catch (Throwable throwable) {
                Knob.logError(throwable, "Failed facet: %s", supplier);
                continue;
            }
            if (!facet.isSupported()) {
                Knob.logMessage("Skipped facet: %s", facet);
                continue;
            }
            linkedList.add(facet);
            Knob.logMessage("Added facet: %s", facet);
        }
        return linkedList;
    }

    @Nullable
    public static <V, F extends Facet<V>> F of(@Nullable Collection<F> collection, @Nullable V v2) {
        if (collection == null || v2 == null) {
            return null;
        }
        for (Facet facet : collection) {
            try {
                if (facet.isApplicable(v2)) {
                    Knob.logMessage("Selected facet: %s for %s", facet, v2);
                    return (F)facet;
                }
                if (!Knob.DEBUG) continue;
                Knob.logMessage("Not selecting %s for %s", facet, v2);
            }
            catch (ClassCastException classCastException) {
                if (!Knob.DEBUG) continue;
                Knob.logMessage("Exception while getting facet %s for %s: %s", facet, v2, classCastException.getMessage());
            }
        }
        return null;
    }

    default public boolean isSupported() {
        return true;
    }

    default public boolean isApplicable(@NotNull V v2) {
        return true;
    }
}

