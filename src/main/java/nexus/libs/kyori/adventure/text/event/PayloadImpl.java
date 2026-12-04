/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload;

abstract class PayloadImpl
implements ClickEvent$Payload {
    PayloadImpl() {
    }

    public String toString() {
        return Internals.toString(this);
    }
}

