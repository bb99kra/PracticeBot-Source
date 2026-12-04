/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.NotNull;

public interface Facet$ChatPacket<V, M>
extends Facet$Chat<V, M> {
    public static final byte TYPE_CHAT = 0;
    public static final byte TYPE_SYSTEM = 1;
    public static final byte TYPE_ACTION_BAR = 2;

    default public byte createMessageType(@NotNull MessageType messageType) {
        if (messageType == MessageType.CHAT) {
            return 0;
        }
        if (messageType == MessageType.SYSTEM) {
            return 1;
        }
        Knob.logUnsupported(this, (Object)messageType);
        return 0;
    }
}

