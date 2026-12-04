/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.command.Arg$FlagValidator;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;

public class Arg$FlagValidator$Identity
implements Arg$FlagValidator<String> {
    public String b(CommandContext commandContext, CommandSender commandSender, NPC nPC, String string) {
        return string;
    }

    @Override
    public /* synthetic */ Object a(CommandContext commandContext, CommandSender commandSender, NPC nPC, String string) {
        return this.b(commandContext, commandSender, nPC, string);
    }
}

