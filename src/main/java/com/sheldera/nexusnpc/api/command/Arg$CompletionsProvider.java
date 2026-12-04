/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.command.CommandSender;

public interface Arg$CompletionsProvider {
    public Collection<String> a(CommandContext var1, CommandSender var2, NPC var3);
}

