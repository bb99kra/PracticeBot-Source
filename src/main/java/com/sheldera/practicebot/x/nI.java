/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.control.LookControl
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.practicebot.x.hz;
import java.util.function.Supplier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;

public class nI
extends LookControl {
    private final Supplier<Boolean> cam;

    public nI(Mob mob) {
        super(mob);
        if (mob instanceof hz) {
            NPC nPC = ((hz)mob).getNPC();
            this.cam = () -> nPC.mU().a(NPC$Metadata.RESET_PITCH_ON_TICK, false);
        } else {
            this.cam = () -> true;
        }
    }

    public boolean resetXRotOnTick() {
        return this.cam.get();
    }
}

