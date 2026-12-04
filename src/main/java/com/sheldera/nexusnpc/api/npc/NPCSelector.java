/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.npc;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;

public interface NPCSelector {
    public void k(CommandSender var1);

    public NPC l(CommandSender var1);

    public void d(CommandSender var1, NPC var2);
}

