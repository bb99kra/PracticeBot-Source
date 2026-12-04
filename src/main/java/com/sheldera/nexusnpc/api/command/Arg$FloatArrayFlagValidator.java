package com.sheldera.nexusnpc.api.command;

import com.google.common.base.Splitter;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.command.CommandSender;

public class Arg$FloatArrayFlagValidator implements Arg$FlagValidator<float[]> {
   public float[] c(CommandContext var1, CommandSender var2, NPC var3, String var4) {
      List var5 = Splitter.on(',').splitToStream(var4).map(var0 -> Float.parseFloat(var0)).collect(Collectors.toList());
      float[] var6 = new float[var5.size()];

      for (int var7 = 0; var7 < var5.size(); var7++) {
         var6[var7] = (Float)var5.get(var7);
      }

      return var6;
   }
}
