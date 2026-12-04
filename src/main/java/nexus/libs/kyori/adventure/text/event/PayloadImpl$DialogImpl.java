/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Dialog;
import nexus.libs.kyori.adventure.text.event.PayloadImpl;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$DialogImpl
extends PayloadImpl
implements ClickEvent$Payload$Dialog {
    private final DialogLike dialogLike;

    PayloadImpl$DialogImpl(@NotNull DialogLike dialogLike) {
        this.dialogLike = dialogLike;
    }

    @Override
    @NotNull
    public DialogLike dialog() {
        return this.dialogLike;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("dialog", this.dialogLike));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        PayloadImpl$DialogImpl payloadImpl$DialogImpl = (PayloadImpl$DialogImpl)object;
        return Objects.equals(this.dialogLike, payloadImpl$DialogImpl.dialogLike);
    }

    public int hashCode() {
        return this.dialogLike.hashCode();
    }
}

