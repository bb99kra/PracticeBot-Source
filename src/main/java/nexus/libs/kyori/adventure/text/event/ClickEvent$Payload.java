/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Custom;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Dialog;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Int;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Text;
import nexus.libs.kyori.adventure.text.event.PayloadImpl$CustomImpl;
import nexus.libs.kyori.adventure.text.event.PayloadImpl$DialogImpl;
import nexus.libs.kyori.adventure.text.event.PayloadImpl$IntImpl;
import nexus.libs.kyori.adventure.text.event.PayloadImpl$TextImpl;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public interface ClickEvent$Payload
extends Examinable {
    public static ClickEvent$Payload$Text string(@NotNull String string) {
        Objects.requireNonNull(string, "value");
        return new PayloadImpl$TextImpl(string);
    }

    public static ClickEvent$Payload$Int integer(int n2) {
        return new PayloadImpl$IntImpl(n2);
    }

    public static ClickEvent$Payload$Dialog dialog(@NotNull DialogLike dialogLike) {
        Objects.requireNonNull(dialogLike, "dialog");
        return new PayloadImpl$DialogImpl(dialogLike);
    }

    @Deprecated
    public static ClickEvent$Payload$Custom custom(@NotNull Key key, @NotNull String string) {
        return ClickEvent$Payload.custom(key, BinaryTagHolder.binaryTagHolder(string));
    }

    public static ClickEvent$Payload$Custom custom(@NotNull Key key, @NotNull BinaryTagHolder binaryTagHolder) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(binaryTagHolder, "nbt");
        return new PayloadImpl$CustomImpl(key, binaryTagHolder);
    }
}

