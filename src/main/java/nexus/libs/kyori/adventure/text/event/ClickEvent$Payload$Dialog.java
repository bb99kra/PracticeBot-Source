/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload;
import org.jetbrains.annotations.NotNull;

public interface ClickEvent$Payload$Dialog
extends ClickEvent$Payload {
    @NotNull
    public DialogLike dialog();
}

