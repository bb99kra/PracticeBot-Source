/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Text;
import nexus.libs.kyori.adventure.text.event.PayloadImpl;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$TextImpl
extends PayloadImpl
implements ClickEvent$Payload$Text {
    private final String value;

    PayloadImpl$TextImpl(@NotNull String string) {
        this.value = string;
    }

    @Override
    @NotNull
    public String value() {
        return this.value;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("value", this.value));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        PayloadImpl$TextImpl payloadImpl$TextImpl = (PayloadImpl$TextImpl)object;
        return Objects.equals(this.value, payloadImpl$TextImpl.value);
    }

    public int hashCode() {
        return this.value.hashCode();
    }
}

