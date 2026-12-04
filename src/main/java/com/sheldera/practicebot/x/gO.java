/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.practicebot.x.gN;
import java.util.UUID;
import org.bukkit.command.CommandSender;

public class gO
implements gN {
    private final UUID beX;

    public gO(NPC nPC) {
        this.beX = nPC.iE();
    }

    @Override
    public void a(CommandSender commandSender, NPCSelector nPCSelector) {
        NPC nPC = NexusCoreAPI.il().o(this.beX);
        if (nPC != null) {
            nPC.mV();
        }
    }
}

