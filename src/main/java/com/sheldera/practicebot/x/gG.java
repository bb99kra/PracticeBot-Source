package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import java.util.Collection;
import java.util.stream.Collectors;
import org.bukkit.command.CommandSender;

public class gG implements Arg$CompletionsProvider {
   private final TemplateRegistry bep;

   public gG(gh var1) {
      this.bep = var1.io();
   }

   @Override
   public Collection<String> a(CommandContext var1, CommandSender var2, NPC var3) {
      return this.bep.nD().stream().map(var0 -> var0.nC().toString()).collect(Collectors.toList());
   }
}
