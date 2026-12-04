/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.gK;
import java.util.function.Consumer;
import org.bukkit.Material;

class gL {
    final Consumer<gK> beT;
    final Material beU;

    public gL(Material material, Consumer<gK> consumer) {
        this.beU = material;
        this.beT = consumer;
    }
}

