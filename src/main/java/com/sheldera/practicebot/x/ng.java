/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.AdvancementHolder
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.resources.Identifier
 *  net.minecraft.server.ServerAdvancementManager
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nf;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.server.ServerAdvancementManager;

class ng
extends ServerAdvancementManager {
    public ng() {
        super((HolderLookup.Provider)new nf());
    }

    public AdvancementHolder get(Identifier identifier) {
        return null;
    }

    public Collection<AdvancementHolder> getAllAdvancements() {
        return Collections.emptyList();
    }
}

