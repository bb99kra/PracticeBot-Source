/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import nexus.libs.kyori.adventure.nbt.IOStreamUtil$1;
import nexus.libs.kyori.adventure.nbt.IOStreamUtil$2;

final class IOStreamUtil {
    private IOStreamUtil() {
    }

    static InputStream closeShield(InputStream inputStream) {
        return new IOStreamUtil$1(inputStream);
    }

    static OutputStream closeShield(OutputStream outputStream) {
        return new IOStreamUtil$2(outputStream);
    }
}

