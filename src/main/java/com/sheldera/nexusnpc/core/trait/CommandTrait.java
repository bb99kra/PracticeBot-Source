package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCCommandDispatchEvent;
import com.sheldera.nexusnpc.api.persistence.DelegatePersistence;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.Translator;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.ij;
import com.sheldera.practicebot.x.ik;
import com.sheldera.practicebot.x.il;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.io;
import com.sheldera.practicebot.x.ip;
import com.sheldera.practicebot.x.iq;
import com.sheldera.practicebot.x.ir;
import com.sheldera.practicebot.x.jH;
import com.sheldera.practicebot.x.jJ;
import com.sheldera.practicebot.x.jM;
import com.sheldera.practicebot.x.jQ;
import com.sheldera.practicebot.x.lo;
import com.sheldera.practicebot.x.lp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

@TraitName("commandtrait")
public class CommandTrait extends Trait {
   @Persist(
      nF = Integer.class
   )
   @DelegatePersistence(
      mC = iq.class
   )
   public final Map<Integer, io> commands = new HashMap<>();
   @Persist
   private double cost = -1.0;
   @Persist(
      nF = ik.class
   )
   private final Map<ik, String> customErrorMessages = Maps.newEnumMap(ik.class);
   public final Map<String, Set<ik>> executionErrors = new HashMap<>();
   @Persist
   public il executionMode = il.LINEAR;
   @Persist
   private int experienceCost = -1;
   @Persist(
      nH = Long.class
   )
   public final Map<String, Long> globalCooldowns = new HashMap<>();
   @Persist(
      nH = Integer.class
   )
   public final Map<String, Integer> globalUses = new HashMap<>();
   @Persist
   private boolean hideErrorMessages;
   @Persist
   public final List<ItemStack> itemRequirements = new ArrayList<>();
   public int lastUsedId = -1;
   @Persist(
      nF = UUID.class,
      nG = true,
      value = "cooldowns"
   )
   public final Map<UUID, ir> playerTracking = new HashMap<>();
   @Persist("persistSequence")
   private boolean rememberLastUsed = false;
   @Persist
   public final List<String> temporaryPermissions = new ArrayList<>();
   @Persist
   public int temporaryPermissionsDuration;

   public CommandTrait() {
      super($e$0);
   }

   public int addCommand(ip var1) {
      int var2 = this.getNewId();
      this.commands.put(var2, var1.X(var2));
      return var2;
   }

   public jQ chargeCommandCosts(Player var1, im var2, io var3) {
      if (var1.hasPermission($e$1)) {
         return jQ.rA();
      } else {
         ArrayList var4 = new ArrayList();
         if (this.nonZeroOrNegativeOne(var3.cost) && !var1.hasPermission($e$2)) {
            jQ var5 = new jM(var3.cost).j(var1, 1);
            if (!var5.rx()) {
               this.sendErrorMessage(var1, ik.MISSING_MONEY, null, var3.cost);
            }

            var4.add(var5);
         }

         if (var3.experienceCost != -1 && !var1.hasPermission($e$3)) {
            jQ var7 = new jH(var3.experienceCost).j(var1, 1);
            if (!var7.rx()) {
               this.sendErrorMessage(var1, ik.MISSING_EXPERIENCE, null, var3.experienceCost);
            }

            var4.add(var7);
         }

         if (var3.bnw != null && var3.bnw.size() > 0 && !var1.hasPermission($e$4)) {
            jQ var8 = new jJ(var3.bnw).j(var1, 1);
            if (!var8.rx()) {
               ItemStack var6 = var3.bnw.get(0);
               this.sendErrorMessage(
                  var1,
                  ik.MISSING_ITEM,
                  null,
                  var6.hasItemMeta() && var6.getItemMeta().hasDisplayName() ? var6.getItemMeta().getDisplayName() : lp.a(var6.getType()),
                  var6.getAmount()
               );
            }

            var4.add(var8);
         }

         return jQ.g(var4);
      }
   }

   private jQ chargeGlobalCommandCosts(Player var1, im var2) {
      if (var1.hasPermission($e$1)) {
         return jQ.rA();
      } else {
         ArrayList var3 = new ArrayList();
         if (this.nonZeroOrNegativeOne(this.cost) && !var1.hasPermission($e$2)) {
            jQ var4 = new jM(this.cost).j(var1, 1);
            if (!var4.rx()) {
               this.sendErrorMessage(var1, ik.MISSING_MONEY, null, this.cost);
            }

            var3.add(var4);
         }

         if (this.experienceCost > 0 && !var1.hasPermission($e$3)) {
            jQ var6 = new jH(this.experienceCost).j(var1, 1);
            if (!var6.rx()) {
               this.sendErrorMessage(var1, ik.MISSING_EXPERIENCE, null, this.experienceCost);
            }

            var3.add(var6);
         }

         if (this.itemRequirements.size() > 0 && !var1.hasPermission($e$4)) {
            jQ var7 = new jJ(this.itemRequirements).j(var1, 1);
            if (!var7.rx()) {
               ItemStack var5 = this.itemRequirements.get(0);
               this.sendErrorMessage(
                  var1,
                  ik.MISSING_ITEM,
                  null,
                  var5.hasItemMeta() && var5.getItemMeta().hasDisplayName() ? var5.getItemMeta().getDisplayName() : lp.a(var5.getType()),
                  var5.getAmount()
               );
            }

            var3.add(var7);
         }

         return jQ.g(var3);
      }
   }

   public void clear() {
      this.commands.clear();
   }

   public void clearHistory(ik var1, UUID var2) {
      ArrayList var3 = new ArrayList();
      if (var2 != null) {
         var3.add(this.playerTracking.get(var2));
      } else {
         var3.addAll(this.playerTracking.values());
      }

      switch (var1) {
         case MAXIMUM_TIMES_USED:
            for (ir var7 : var3) {
               var7.nUsed.clear();
            }
            break;
         case ON_COOLDOWN:
            for (ir var5 : var3) {
               var5.lastUsed.clear();
            }
            break;
         case ON_GLOBAL_COOLDOWN:
            this.globalCooldowns.clear();
            break;
         default:
            return;
      }
   }

   public void clearPlayerHistory(UUID var1) {
      if (var1 == null) {
         this.playerTracking.clear();
      } else {
         this.playerTracking.remove(var1);
      }
   }

   public void describe(CommandSender var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();

      for (io var5 : this.commands.values()) {
         if (var5.bnv == im.LEFT || var5.bnv == im.SHIFT_LEFT || var5.bnv == im.BOTH) {
            var2.add(var5);
         }

         if (var5.bnv == im.RIGHT || var5.bnv == im.SHIFT_RIGHT || var5.bnv == im.BOTH) {
            var3.add(var5);
         }
      }

      ArrayList var8 = new ArrayList();
      if (this.cost > 0.0) {
         var8.add($e$5 + lo.ax(this.cost));
      }

      if (this.experienceCost > 0) {
         var8.add($e$6 + lo.ax(this.experienceCost));
      }

      if (var2.size() > 0) {
         var8.add(Messaging.c($e$7));

         for (io var6 : var2) {
            var8.add(this.describe(var6));
         }
      }

      if (var3.size() > 0) {
         var8.add(Messaging.c($e$8));

         for (io var12 : var3) {
            var8.add(this.describe(var12));
         }
      }

      if (var8.isEmpty()) {
         var8.add(Messaging.c($e$9));
      } else {
         var8.add(0, this.executionMode.toString());
      }

      StringBuilder var11 = new StringBuilder();

      for (String var7 : var8) {
         var11.append(var7);
         var11.append($e$a);
      }

      Messaging.a(var1, var11.toString().trim());
   }

   private String describe(io var1) {
      String var2 = Messaging.c(
         $e$b,
         var1.bnr,
         lo.ax(var1.bns != 0 ? var1.bns : gw.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds()),
         lo.ax(var1.cost > 0.0 ? var1.cost : $e$c),
         lo.ax(var1.experienceCost > 0 ? var1.experienceCost : $e$c),
         var1.aEs
      );
      if (var1.bnt > 0) {
         var2 = var2 + $e$d + lo.ax(var1.bnt) + $e$e;
      }

      if (var1.delay > 0) {
         var2 = var2 + $e$f + lo.ax(var1.delay) + $e$10;
      }

      if (var1.aPp > 0) {
         var2 = var2 + $e$11 + lo.ax(var1.aPp) + $e$12;
      }

      if (var1.bnu > 0) {
         var2 = var2 + $e$11 + lo.ax(var1.bnu) + $e$13;
      }

      if (var1.op) {
         var2 = var2 + $e$14;
      }

      if (var1.bnz) {
         var2 = var2 + $e$15;
      }

      return var2;
   }

   public void dispatch(Player var1, im var2) {
      im var3 = var1.isSneaking() ? (var2 == im.LEFT ? im.SHIFT_LEFT : im.SHIFT_RIGHT) : var2;
      NPCCommandDispatchEvent var4 = new NPCCommandDispatchEvent(this.npc, var1);
      Bukkit.getServer().getPluginManager().callEvent(var4);
      if (!var4.isCancelled()) {
         jQ var5 = this.chargeGlobalCommandCosts(var1, var3);
         if (var5.rx()) {
            var5.run();
            ij var6 = new ij(this, var3, var1);
            NexusCoreAPI.in().a(var1, var6);
         }
      }
   }

   public double getCost() {
      return this.cost;
   }

   public il getExecutionMode() {
      return this.executionMode;
   }

   public int getExperienceCost() {
      return this.experienceCost;
   }

   private int getNewId() {
      int var1 = 0;

      while (this.commands.containsKey(var1)) {
         var1++;
      }

      return var1;
   }

   public boolean hasCommandId(int var1) {
      return this.commands.containsKey(var1);
   }

   public boolean isHideErrorMessages() {
      return this.hideErrorMessages;
   }

   private boolean nonZeroOrNegativeOne(double var1) {
      return Math.abs(var1) > 1.0E-4 && Math.abs(-1.0 - var1) > 1.0E-4;
   }

   public boolean rememberLastUsed() {
      return this.rememberLastUsed;
   }

   public void removeCommandById(int var1) {
      this.commands.remove(var1);
   }

   @Override
   public void save(DataKey var1) {
      Collection var2 = this.commands.values();
      Iterator var3 = this.playerTracking.values().iterator();

      while (var3.hasNext()) {
         ir var4 = (ir)var3.next();
         var4.a(this.globalCooldowns, var2);
         if (var4.lastUsed.isEmpty() && var4.nUsed.isEmpty() && (!this.rememberLastUsed || var4.lastUsedId == -1)) {
            var3.remove();
         }
      }
   }

   public void sendErrorMessage(Player var1, ik var2, Function<String, String> var3, Object... var4) {
      if (!this.hideErrorMessages) {
         Set var5 = this.executionErrors.get(var1.getUniqueId().toString());
         if (var5 != null) {
            if (var5.contains(var2)) {
               return;
            }

            var5.add(var2);
         }

         String var6 = Placeholders.a(this.customErrorMessages.getOrDefault(var2, var2.setting.asString()), var1, this.npc);
         if (var3 != null) {
            var6 = (String)var3.apply(var6);
         }

         if (var6 != null && var6.trim().length() > 0) {
            Messaging.a(var1, Translator.d(var6, var4));
         }
      }
   }

   public void setCost(double var1) {
      this.cost = var1;
   }

   public void setCustomErrorMessage(ik var1, String var2) {
      this.customErrorMessages.put(var1, var2);
   }

   public void setExecutionMode(il var1) {
      this.executionMode = var1;
   }

   public void setExperienceCost(int var1) {
      this.experienceCost = var1;
   }

   public void setHideErrorMessages(boolean var1) {
      this.hideErrorMessages = var1;
   }

   public void setRememberLastUsed(boolean var1) {
      this.rememberLastUsed = var1;
   }

   public void setTemporaryPermissions(List<String> var1) {
      this.setTemporaryPermissions(var1, -1);
   }

   public void setTemporaryPermissions(List<String> var1, int var2) {
      this.temporaryPermissions.clear();
      this.temporaryPermissions.addAll(var1);
      this.temporaryPermissionsDuration = var2;
   }
}
