package com.sheldera.nexusnpc.api.command;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.Keyed;
import org.bukkit.command.CommandSender;

public class Arg$CompletionsProvider$OptionalKeyedCompletions implements Arg$CompletionsProvider {
   private Collection<String> awj = Collections.emptyList();

   public Arg$CompletionsProvider$OptionalKeyedCompletions(String var1) {
      try {
         Class var2 = Class.forName(var1);
         if (SpigotUtil.z(var2)) {
            this.awj = Bukkit.<Keyed>getRegistry(var2).stream().map(var0 -> var0.getKey().getKey()).collect(Collectors.toList());
         } else if (var2.getEnumConstants() != null) {
            this.awj = Lists.transform(Arrays.asList((Enum[])var2.getEnumConstants()), Enum::name);
         }
      } catch (ClassNotFoundException var4) {
      }
   }

   @Override
   public Collection<String> a(CommandContext var1, CommandSender var2, NPC var3) {
      return this.awj;
   }
}
