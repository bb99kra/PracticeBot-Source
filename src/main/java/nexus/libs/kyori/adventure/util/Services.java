/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.Set;
import nexus.libs.kyori.adventure.internal.properties.AdventureProperties;
import nexus.libs.kyori.adventure.util.Services$Fallback;
import nexus.libs.kyori.adventure.util.Services0;
import org.jetbrains.annotations.NotNull;

public final class Services {
    private static final boolean SERVICE_LOAD_FAILURES_ARE_FATAL = Boolean.TRUE.equals(AdventureProperties.SERVICE_LOAD_FAILURES_ARE_FATAL.value());

    private Services() {
    }

    @NotNull
    public static <P> Optional<P> service(@NotNull Class<P> clazz) {
        ServiceLoader<P> serviceLoader = Services0.loader(clazz);
        Iterator<P> iterator = serviceLoader.iterator();
        while (iterator.hasNext()) {
            P p2;
            try {
                p2 = iterator.next();
            }
            catch (Throwable throwable) {
                if (!SERVICE_LOAD_FAILURES_ARE_FATAL) continue;
                throw new IllegalStateException("Encountered an exception loading service " + clazz, throwable);
            }
            if (iterator.hasNext()) {
                throw new IllegalStateException("Expected to find one service " + clazz + ", found multiple");
            }
            return Optional.of(p2);
        }
        return Optional.empty();
    }

    @NotNull
    public static <P> Optional<P> serviceWithFallback(@NotNull Class<P> clazz) {
        ServiceLoader<P> serviceLoader = Services0.loader(clazz);
        Iterator<P> iterator = serviceLoader.iterator();
        Object t2 = null;
        while (iterator.hasNext()) {
            P p2;
            try {
                p2 = iterator.next();
            }
            catch (Throwable throwable) {
                if (!SERVICE_LOAD_FAILURES_ARE_FATAL) continue;
                throw new IllegalStateException("Encountered an exception loading service " + clazz, throwable);
            }
            if (p2 instanceof Services$Fallback) {
                if (t2 != null) continue;
                t2 = p2;
                continue;
            }
            return Optional.of(p2);
        }
        return Optional.ofNullable(t2);
    }

    public static <P> Set<P> services(Class<? extends P> clazz) {
        ServiceLoader<P> serviceLoader = Services0.loader(clazz);
        HashSet<P> hashSet = new HashSet<P>();
        Iterator<P> iterator = serviceLoader.iterator();
        while (iterator.hasNext()) {
            P p2;
            try {
                p2 = iterator.next();
            }
            catch (ServiceConfigurationError serviceConfigurationError) {
                if (!SERVICE_LOAD_FAILURES_ARE_FATAL) continue;
                throw new IllegalStateException("Encountered an exception loading a provider for " + clazz + ": ", serviceConfigurationError);
            }
            hashSet.add(p2);
        }
        return Collections.unmodifiableSet(hashSet);
    }
}

