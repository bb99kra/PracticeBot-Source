/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$1;

final class CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream
extends ByteArrayOutputStream {
    private CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream() {
    }

    public InputStream toInputStream() {
        return new ByteArrayInputStream(this.buf, 0, this.count);
    }

    /* synthetic */ CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream(CraftBukkitFacet$1 craftBukkitFacet$1) {
        this();
    }
}

