package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.event.NPCTraitCommandAttachEvent;
import com.sheldera.nexusnpc.api.event.NPCTraitCommandDetachEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

@Requirements(
   kQ = true,
   kP = true
)
public class gH {
   private final gh beq;

   public gH(gh var1) {
      this.beq = var1;
   }

   @Command(
      km = {"trait"},
      kv = "add [trait name]...",
      kn = "",
      ks = {"add", "a"},
      kr = 2,
      fO = "nexusnpc.npc.trait"
   )
   public void ai(CommandContext var1, CommandSender var2, NPC var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();

      for (String var7 : Splitter.on(',').split(var1.E(1))) {
         if (!var2.hasPermission(ber + var7) && !var2.hasPermission(bes)) {
            var5.add(String.format(bet, var7));
         } else {
            Class var8 = NexusCoreAPI.iq().w1(var7);
            if (var8 == null) {
               var5.add(String.format(beu, var7));
            } else if (var3.o(var8)) {
               var5.add(String.format(bev, var7));
            } else {
               this.a(var3, var8, var2);
               var4.add(lo.ax(var7));
            }
         }
      }

      if (var4.size() > 0) {
         Messaging.b(var2, bew, Joiner.on(bex).join(var4));
      }

      if (var5.size() > 0) {
         Messaging.b(var2, bey, Joiner.on(bex).join(var5));
      }
   }

   private void a(NPC var1, Class<? extends Trait> var2, CommandSender var3) {
      var1.k(var2);
      Bukkit.getPluginManager().callEvent(new NPCTraitCommandAttachEvent(var1, var2, var3));
   }

   @Command(
      km = {"trait"},
      kv = "clearsaves [trait name]",
      kn = "",
      ks = {"clearsaves"},
      kr = 2,
      fO = "nexusnpc.npc.trait.clearsaves"
   )
   public void aj(CommandContext var1, CommandSender var2, NPC var3) {
      List var4 = Splitter.on(',').splitToStream(var1.E(1)).map(var0 -> var0.toLowerCase(Locale.ROOT)).collect(Collectors.toList());
      this.beq.oY().c(var4);
      Messaging.b(var2, bez, Joiner.on(bex).join(var4));
   }

   @Command(
      km = {"trait"},
      kv = "remove [trait names]...",
      kn = "",
      ks = {"remove", "rem", "r"},
      kr = 2,
      fO = "nexusnpc.npc.trait"
   )
   public void ak(CommandContext var1, CommandSender var2, NPC var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();

      for (String var7 : Splitter.on(',').split(var1.E(1))) {
         if (!var2.hasPermission(ber + var7) && !var2.hasPermission(bes)) {
            var5.add(String.format(bet, var7));
         } else {
            Class var8 = NexusCoreAPI.iq().w1(var7);
            if (var8 == null) {
               var5.add(String.format(beu, var7));
            } else {
               boolean var9 = var3.o(var8);
               if (!var9) {
                  var5.add(String.format(beA, var7));
               } else {
                  this.b(var3, var8, var2);
                  var4.add(lo.ax(var7));
               }
            }
         }
      }

      if (var4.size() > 0) {
         Messaging.b(var2, beB, Joiner.on(bex).join(var4));
      }

      if (var5.size() > 0) {
         Messaging.b(var2, beC, Joiner.on(bex).join(var5));
      }
   }

   private void b(NPC var1, Class<? extends Trait> var2, CommandSender var3) {
      Bukkit.getPluginManager().callEvent(new NPCTraitCommandDetachEvent(var1, var2, var3));
      var1.p(var2);
   }

   @Command(
      km = {"trait"},
      kv = "[trait name], [trait name]...",
      kn = "",
      ks = {"*"},
      kr = 1,
      fO = "nexusnpc.npc.trait"
   )
   public void al(CommandContext var1, CommandSender var2, NPC var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();

      for (String var8 : Splitter.on(',').split(var1.E(0))) {
         if (!var2.hasPermission(ber + var8) && !var2.hasPermission(bes)) {
            var6.add(String.format(bet, var8));
         } else {
            Class var9 = NexusCoreAPI.iq().w1(var8);
            if (var9 == null) {
               var6.add(String.format(beu, var8));
            } else {
               boolean var10 = var3.o(var9);
               if (var10) {
                  this.b(var3, var9, var2);
                  var5.add(lo.ax(var8));
               } else {
                  this.a(var3, var9, var2);
                  var4.add(lo.ax(var8));
               }
            }
         }
      }

      if (var4.size() > 0) {
         Messaging.b(var2, bew, Joiner.on(bex).join(var4));
      }

      if (var5.size() > 0) {
         Messaging.b(var2, beB, Joiner.on(bex).join(var5));
      }

      if (var6.size() > 0) {
         Messaging.a(var2, beD, Joiner.on(bex).join(var6));
      }
   }
}
