/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload;
import org.jetbrains.annotations.NotNull;

public interface ClickEvent$Payload$Custom
extends Keyed,
ClickEvent$Payload {
    @Deprecated
    @NotNull
    public String data();

    @NotNull
    public BinaryTagHolder nbt();
}

