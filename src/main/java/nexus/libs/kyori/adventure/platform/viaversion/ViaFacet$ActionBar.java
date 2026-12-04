/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.viaversion.viaversion.api.connection.UserConnection
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import java.util.function.Function;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import nexus.libs.kyori.adventure.platform.viaversion.ViaFacet$Chat;
import org.jetbrains.annotations.NotNull;

public class ViaFacet$ActionBar<V>
extends ViaFacet$Chat<V>
implements Facet$ActionBar<V, String> {
    public ViaFacet$ActionBar(@NotNull Class<? extends V> clazz, @NotNull Function<V, UserConnection> function) {
        super(clazz, function);
    }

    @Override
    public byte createMessageType(@NotNull MessageType messageType) {
        return 2;
    }

    @Override
    public void sendMessage(@NotNull V v2, @NotNull String string) {
        this.sendMessage(v2, Identity.nil(), string, (Object)MessageType.CHAT);
    }
}

