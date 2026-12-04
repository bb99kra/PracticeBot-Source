package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.command.CommandSender;

public interface Arg$FlagValidator<T> {
   T a(CommandContext var1, CommandSender var2, NPC var3, String var4);
}
