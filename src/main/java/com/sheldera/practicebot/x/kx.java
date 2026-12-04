/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persistable;
import com.sheldera.practicebot.x.kw;
import org.bukkit.command.CommandSender;

public interface kx
extends Persistable {
    public kw a(CommandSender var1, CommandContext var2);

    public boolean iH();

    public void onRemove();

    public void bx(NPC var1);

    public void q(boolean var1);
}

