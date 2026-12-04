/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.event.DataComponentValue$Removed;
import nexus.libs.kyori.adventure.text.event.RemovedDataComponentValueImpl;
import nexus.libs.kyori.examination.Examinable;

public interface DataComponentValue
extends Examinable {
    public static DataComponentValue$Removed removed() {
        return RemovedDataComponentValueImpl.REMOVED;
    }
}

