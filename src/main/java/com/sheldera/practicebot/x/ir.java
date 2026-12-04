package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.core.trait.CommandTrait;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.bukkit.entity.Player;

public class ir {
   @Persist(
      nH = Long.class
   )
   public Map<String, Long> lastUsed = new HashMap<>();
   @Persist
   im lastUsedHand;
   @Persist
   public int lastUsedId = -1;
   @Persist
   public Map<String, Integer> nUsed = new HashMap<>();

   public boolean a(CommandTrait var1, Player var2, im var3, io var4) {
      for (String var6 : var4.bny) {
         if (!var2.hasPermission(var6)) {
            var1.sendErrorMessage(var2, ik.NO_PERMISSION, null);
            return false;
         }
      }

      long var14 = gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds();
      long var7 = System.currentTimeMillis() / 1000L;
      String var9 = var4.qq();
      if (!var2.hasPermission(bnQ) && this.lastUsed.containsKey(var9)) {
         long var10 = this.lastUsed.get(var9) + (var4.bns != 0 ? var4.bns : var14);
         if (var7 < var10) {
            long var17 = var10 - var7;
            var1.sendErrorMessage(var2, ik.ON_COOLDOWN, new is(var17, TimeUnit.SECONDS), var17);
            return false;
         }

         this.lastUsed.remove(var9);
      }

      if (!var2.hasPermission(bnR) && var4.bnt > 0 && var1.globalCooldowns.containsKey(var9)) {
         long var15 = var1.globalCooldowns.get(var9) + var4.bnt;
         if (var7 < var15) {
            long var12 = var15 - var7;
            var1.sendErrorMessage(var2, ik.ON_GLOBAL_COOLDOWN, new is(var12, TimeUnit.SECONDS), var12);
            return false;
         }

         var1.globalCooldowns.remove(var9);
      }

      int var16 = this.nUsed.getOrDefault(var9, 0);
      if (!var2.hasPermission(bnS) && var4.aPp > 0 && var4.aPp <= var16) {
         var1.sendErrorMessage(var2, ik.MAXIMUM_TIMES_USED, null, var4.aPp);
         return false;
      } else {
         if (var4.bns > 0 || var14 > 0L) {
            this.lastUsed.put(var9, var7);
         }

         if (var4.bnt > 0) {
            var1.globalCooldowns.put(var9, var7);
         }

         if (var4.aPp > 0) {
            this.nUsed.put(var9, var16 + 1);
         }

         if (var4.bnu > 0) {
            var1.globalUses.put(var9, var1.globalUses.getOrDefault(var9, 0) + 1);
         }

         this.lastUsedId = var4.aEs;
         this.lastUsedHand = var3;
         return true;
      }
   }

   public void a(Map<String, Long> var1, Collection<io> var2) {
      long var3 = System.currentTimeMillis() / 1000L;
      HashSet var5 = Sets.newHashSet();

      for (io var7 : var2) {
         String var8 = var7.qq();
         var5.add(var8);
         Number var9 = this.lastUsed.get(var8);
         if (var9 != null && var9.longValue() + (var7.bns != 0 ? var7.bns : gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds()) < var3) {
            this.lastUsed.remove(var8);
         }

         if (var1 != null) {
            var9 = (Number)var1.get(var8);
            if (var9 != null && var9.longValue() + var7.bnt < var3) {
               var1.remove(var8);
            }
         }
      }

      HashSet var10 = Sets.newHashSet(this.lastUsed.keySet());
      var10.removeAll(var5);

      for (String var12 : var10) {
         this.lastUsed.remove(var12);
         this.nUsed.remove(var12);
      }
   }

   public static boolean b(io var0) {
      return var0.bnt > 0
         || var0.bns > 0
         || var0.aPp > 0
         || var0.bnu > 0
         || var0.bny != null && var0.bny.size() > 0
         || gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds() > 0;
   }
}
