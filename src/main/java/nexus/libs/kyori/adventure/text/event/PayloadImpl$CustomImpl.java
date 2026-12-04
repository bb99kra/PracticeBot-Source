/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Payload$Custom;
import nexus.libs.kyori.adventure.text.event.PayloadImpl;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class PayloadImpl$CustomImpl
extends PayloadImpl
implements ClickEvent$Payload$Custom {
    private final Key key;
    private final BinaryTagHolder nbt;

    PayloadImpl$CustomImpl(@NotNull Key key, @NotNull BinaryTagHolder binaryTagHolder) {
        this.key = key;
        this.nbt = binaryTagHolder;
    }

    @Override
    @NotNull
    public Key key() {
        return this.key;
    }

    @Override
    @NotNull
    public String data() {
        return this.nbt.string();
    }

    @Override
    @NotNull
    public BinaryTagHolder nbt() {
        return this.nbt;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("key", this.key), ExaminableProperty.of("nbt", this.nbt));
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        PayloadImpl$CustomImpl payloadImpl$CustomImpl = (PayloadImpl$CustomImpl)object;
        return Objects.equals(this.key, payloadImpl$CustomImpl.key) && Objects.equals(this.nbt, payloadImpl$CustomImpl.nbt);
    }

    public int hashCode() {
        int n2 = this.key.hashCode();
        n2 = 31 * n2 + this.nbt.hashCode();
        return n2;
    }
}

