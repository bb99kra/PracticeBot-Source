/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  net.minecraft.world.entity.Entity
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.nL;
import org.bukkit.entity.Entity;

public interface mC
extends hz,
Entity {
    public static final /* synthetic */ String $e$0;

    @Override
    default public NPC getNPC() {
        net.minecraft.world.entity.Entity entity = NMSImpl.getHandle(this);
        if (!(entity instanceof hz)) {
            Messaging.m(() -> Joiner.on((char)' ').join((Object)$e$0, (Object)this, new Object[]{entity}));
            return null;
        }
        return ((hz)entity).getNPC();
    }

    static {
        $e$0 = nL.h("TMTIEU4jp2gvFUDTDynvnc8EoMPXWDnK3lUwgv+YxbtkY0oZRQgOfI9ORRyn3gAughY=", 1833091983);
    }
}

