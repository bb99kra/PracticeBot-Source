/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import java.util.function.Function;
import org.bukkit.entity.Player;

public abstract class iZ
implements Cloneable {
    public float bodyYaw;
    public float bpE;
    public float pitch;

    public iZ(float f2, float f3, float f4) {
        this.bodyYaw = f2;
        this.bpE = f3;
        this.pitch = f4;
    }

    public abstract void j(Function<Player, Boolean> var1);

    public iZ qJ() {
        try {
            return (iZ)super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            cloneNotSupportedException.printStackTrace();
            return null;
        }
    }

    public /* synthetic */ Object clone() {
        return this.qJ();
    }
}

