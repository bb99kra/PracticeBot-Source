package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableSet;
import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.bukkit.command.CommandSender;

public class iO implements Arg$CompletionsProvider {
   private static final Set<String> boV = ImmutableSet.of(iO.boW, iO.boX, iO.boY, iO.boZ);

   @Override
   public Collection<String> a(CommandContext var1, CommandSender var2, NPC var3) {
      if (var1.kG() > 1 && var3 != null && boV.contains(var1.getString(1).toLowerCase(Locale.ROOT))) {
         HologramTrait var4 = var3.l(HologramTrait.class);
         return IntStream.range(0, var4.getLines().size()).mapToObj(Integer::toString).collect(Collectors.toList());
      } else {
         return Collections.emptyList();
      }
   }
}
