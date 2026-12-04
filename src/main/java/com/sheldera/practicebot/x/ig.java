/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  javax.annotation.Nullable
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.practicebot.x.ic;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class ig {
    private Deque<Consumer<ig>> bmZ;
    private final String bna;
    private GameProfile bnb;
    private volatile ic bnc = ic.PENDING;

    public ig(String string, Consumer<ig> consumer) {
        Objects.requireNonNull(string);
        this.bna = string;
        if (consumer != null) {
            this.d(consumer);
        }
    }

    public void d(Consumer<ig> consumer) {
        Objects.requireNonNull(consumer);
        if (this.bnc != ic.PENDING) {
            consumer.accept(this);
            return;
        }
        if (this.bmZ == null) {
            this.bmZ = new ArrayDeque<Consumer<ig>>();
        }
        this.bmZ.addLast(consumer);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ig ig2 = (ig)object;
        return !(this.bna == null ? ig2.bna != null : !this.bna.equals(ig2.bna));
    }

    public String qn() {
        return this.bna;
    }

    @Nullable
    public GameProfile qo() {
        return this.bnb;
    }

    public ic qp() {
        return this.bnc;
    }

    public int hashCode() {
        return 31 + (this.bna == null ? 0 : this.bna.hashCode());
    }

    void a(@Nullable GameProfile gameProfile, ic ic2) {
        if (!NexusCoreAPI.ir()) {
            return;
        }
        NexusCoreAPI.in().i(() -> {
            this.bnb = gameProfile;
            this.bnc = ic2;
            if (this.bmZ == null) {
                return;
            }
            while (!this.bmZ.isEmpty()) {
                this.bmZ.removeFirst().accept(this);
            }
            this.bmZ = null;
        });
    }
}

