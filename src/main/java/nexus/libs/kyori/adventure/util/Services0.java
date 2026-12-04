/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.util;

import java.util.ServiceLoader;

final class Services0 {
    private Services0() {
    }

    static <S> ServiceLoader<S> loader(Class<S> clazz) {
        return ServiceLoader.load(clazz, clazz.getClassLoader());
    }
}

