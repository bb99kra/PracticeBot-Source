/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;

class kX {
    Consumer<Object> bzs;
    UUID uuid;

    public kX(UUID uUID, Consumer<Object> consumer) {
        this.uuid = uUID;
        this.bzs = consumer;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        kX kX2 = (kX)object;
        return Objects.equals(this.uuid, kX2.uuid);
    }

    public int hashCode() {
        return 31 + (this.uuid == null ? 0 : this.uuid.hashCode());
    }
}

