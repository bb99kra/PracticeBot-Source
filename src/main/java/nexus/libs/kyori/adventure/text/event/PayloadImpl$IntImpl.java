/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Int;
import nexus.libs.kyori.adventure.text.event.PayloadImpl;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$IntImpl
extends PayloadImpl
implements ClickEvent$Payload$Int {
    private final int integer;

    PayloadImpl$IntImpl(int n2) {
        this.integer = n2;
    }

    @Override
    public int integer() {
        return this.integer;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("integer", this.integer));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        PayloadImpl$IntImpl payloadImpl$IntImpl = (PayloadImpl$IntImpl)object;
        return Objects.equals(this.integer, payloadImpl$IntImpl.integer);
    }

    public int hashCode() {
        return this.integer;
    }
}

