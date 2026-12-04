/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.AdvancementHolder
 *  net.minecraft.core.HolderLookup$a
 *  net.minecraft.resources.MinecraftKey
 *  net.minecraft.server.AdvancementDataWorld
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lE;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.server.AdvancementDataWorld;

class lF
extends AdvancementDataWorld {
    public lF() {
        super((HolderLookup.a)new lE());
    }

    public AdvancementHolder a(MinecraftKey minecraftKey) {
        return null;
    }

    public Collection<AdvancementHolder> b() {
        return Collections.emptyList();
    }
}

