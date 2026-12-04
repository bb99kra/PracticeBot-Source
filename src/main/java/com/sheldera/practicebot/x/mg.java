/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.ai.control.ControllerLook
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.practicebot.x.hz;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerLook;

public class mg
extends ControllerLook {
    private final Supplier<Boolean> bRR;

    public mg(EntityInsentient entityInsentient) {
        super(entityInsentient);
        if (entityInsentient instanceof hz) {
            NPC nPC = ((hz)entityInsentient).getNPC();
            this.bRR = () -> nPC.mU().a(NPC$Metadata.RESET_PITCH_ON_TICK, false);
        } else {
            this.bRR = () -> true;
        }
    }

    public boolean c() {
        return this.bRR.get();
    }
}

