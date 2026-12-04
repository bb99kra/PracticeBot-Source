/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.practicebot.x.gh;
import java.util.Collection;
import java.util.stream.Collectors;
import org.bukkit.command.CommandSender;

public class gG
implements Arg$CompletionsProvider {
    private final TemplateRegistry bep;

    public gG(gh gh2) {
        this.bep = gh2.io();
    }

    @Override
    public Collection<String> a(CommandContext commandContext, CommandSender commandSender, NPC nPC) {
        return this.bep.nD().stream().map(template -> template.nC().toString()).collect(Collectors.toList());
    }
}

