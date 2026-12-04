package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import java.util.Collections;
import org.bukkit.command.CommandSender;

public class Arg$CompletionsProvider$Identity implements Arg$CompletionsProvider {
   @Override
   public Collection<String> a(CommandContext var1, CommandSender var2, NPC var3) {
      return Collections.emptyList();
   }
}
