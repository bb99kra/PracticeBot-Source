package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Arg;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Pose;
import org.bukkit.entity.Warden;

@TraitName("wardentrait")
public class WardenTrait extends Trait {
   private final Map<UUID, Integer> anger = new HashMap<>();

   public WardenTrait() {
      super($e$0);
   }

   private void addAnger(Entity var1, int var2) {
      this.anger.put(var1.getUniqueId(), var2);
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Warden) {
         Warden var1 = (Warden)this.npc.getCosmeticEntity();

         for (Entry var3 : this.anger.entrySet()) {
            var1.setAnger(Bukkit.getEntity((UUID)var3.getKey()), (Integer)var3.getValue());
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "warden dig|emerge|roar|anger [entity uuid/player name] [anger]",
      kn = "",
      ks = {"warden"},
      kr = 1,
      kq = 4,
      fO = "nexusnpc.npc.warden"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.WARDEN}
   )
   public static void warden(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Arg(value = 1,ki = {"anger", "dig", "emerge", "roar"}) String var3,
      @Arg(2) String var4,
      @Arg(3) Integer var5
   ) {
      WardenTrait var6 = var2.l(WardenTrait.class);
      String var7 = "";
      if (var3.equalsIgnoreCase($e$1)) {
         if (var5 == null) {
            throw new CommandUsageException();
         }

         Object var8 = null;

         try {
            UUID var9 = UUID.fromString(var4);
            var8 = Bukkit.getEntity(var9);
         } catch (IllegalArgumentException var10) {
            var8 = Bukkit.getOfflinePlayer(var4).getPlayer();
         }

         if (var8 != null) {
            var6.addAnger((Entity)var8, var5);
            var7 = Messaging.c($e$2, var8, var5);
         }
      } else if (var3.equalsIgnoreCase($e$3)) {
         lc.setWardenPose(var2.jw(), Pose.DIGGING);
         var7 = Messaging.c($e$4, var2.jx(), $e$3);
      } else if (var3.equalsIgnoreCase($e$5)) {
         lc.setWardenPose(var2.jw(), Pose.EMERGING);
         var7 = Messaging.c($e$4, var2.jx(), $e$5);
      } else if (var3.equalsIgnoreCase($e$6)) {
         lc.setWardenPose(var2.jw(), Pose.ROARING);
         var7 = Messaging.c($e$4, var2.jx(), $e$6);
      }

      if (!var7.isEmpty()) {
         Messaging.a(var1, var7.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
