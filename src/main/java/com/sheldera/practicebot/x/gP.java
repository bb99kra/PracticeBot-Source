/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.practicebot.x.gN;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;

public class gP
implements gN {
    private final int beY;
    private final DataKey beZ = new MemoryDataKey();
    private final EntityType bfa;
    private final UUID bfb;
    private static final /* synthetic */ String bfc;

    public gP(NPC nPC) {
        nPC.save(this.beZ);
        this.bfa = nPC.l(MobType.class).getType();
        this.bfb = nPC.iE();
        this.beY = nPC.mY();
    }

    @Override
    public void a(CommandSender commandSender, NPCSelector nPCSelector) {
        NPC nPC = NexusCoreAPI.il().a(this.bfa, this.bfb, this.beY, this.beZ.getString(bfc));
        nPC.load(this.beZ);
        nPCSelector.d(commandSender, nPC);
    }

    static {
        bfc = nL.h("woLovw==", 358128579);
    }
}

