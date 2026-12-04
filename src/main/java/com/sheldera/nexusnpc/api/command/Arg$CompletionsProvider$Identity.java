/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.command.CommandSender;

public class Arg$CompletionsProvider$Identity
implements Arg$CompletionsProvider {
    @Override
    public Collection<String> a(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        return Collections.emptyList();
    }
}

