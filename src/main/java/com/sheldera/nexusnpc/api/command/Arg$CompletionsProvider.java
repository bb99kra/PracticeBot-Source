package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.command.CommandSender;

public interface Arg$CompletionsProvider {
   Collection<String> a(CommandContext var1, CommandSender var2, NPC var3);
}
