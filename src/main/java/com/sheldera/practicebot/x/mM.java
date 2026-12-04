/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.Brain$Visitor
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 */
package com.sheldera.practicebot.x;

import java.util.Set;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

public class mM
implements Brain.Visitor {
    final /* synthetic */ Set bVz;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public mM(Set set) {
        this.bVz = set;
    }

    public <U> void accept(MemoryModuleType<U> memoryModuleType, U u2) {
        this.bVz.add(memoryModuleType);
    }

    public <U> void accept(MemoryModuleType<U> memoryModuleType, U u2, long l2) {
        this.bVz.add(memoryModuleType);
    }

    public <U> void acceptEmpty(MemoryModuleType<U> memoryModuleType) {
        this.bVz.add(memoryModuleType);
    }
}

