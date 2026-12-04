package com.sheldera.nexusnpc.core.trait.versioned;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.primitives.Doubles;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.Registry;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;

@TraitName("bossbar")
public class BossBarTrait extends Trait {
   private BossBar activeBar;
   @Persist
   private BarColor color = BarColor.PURPLE;
   @Persist
   private List<BarFlag> flags = new ArrayList<>();
   private Supplier<Double> progressProvider;
   @Persist
   private int range = -1;
   @Persist
   private BarStyle style = BarStyle.SOLID;
   @Persist
   private String title = "";
   @Persist
   private String track;
   @Persist
   private String viewPermission;
   @Persist
   private boolean visible = true;
   private static boolean SUPPORT_ATTRIBUTES = true;

   public BossBarTrait() {
      super($e$0);
   }

   private BossBar getBar() {
      if (this.npc.nv() && this.isBoss(this.npc.jw()) && lc.getBossBar(this.npc.jw()) != null) {
         return (BossBar)lc.getBossBar(this.npc.jw());
      } else {
         if (this.activeBar == null) {
            this.activeBar = Bukkit.getServer().createBossBar(this.npc.mX(), this.color, this.style, this.flags.toArray(new BarFlag[0]));
         }

         return this.activeBar;
      }
   }

   public BarColor getColor() {
      return this.color;
   }

   public List<BarFlag> getFlags() {
      return this.flags;
   }

   public int getRange() {
      return this.range;
   }

   public BarStyle getStyle() {
      return this.style;
   }

   public String getTitle() {
      return this.title;
   }

   public String getTrackingVariable() {
      return this.track;
   }

   public String getViewPermission() {
      return this.viewPermission;
   }

   private boolean isBoss(Entity var1) {
      boolean var2 = var1.getType() == EntityType.ENDER_DRAGON || var1.getType() == EntityType.WITHER;
      if (var2) {
         this.onDespawn();
      }

      return var2;
   }

   public boolean isVisible() {
      return this.visible;
   }

   @Override
   public void onDespawn() {
      if (this.activeBar != null) {
         this.activeBar.removeAll();
         this.activeBar.hide();
         this.activeBar = null;
      }
   }

   @Override
   public void onRemove() {
      this.onDespawn();
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         BossBar var1 = this.getBar();
         if (var1 != null) {
            if (this.track != null && !this.track.isEmpty()) {
               if (this.track.equalsIgnoreCase($e$1)) {
                  if (this.npc.jw() instanceof LivingEntity) {
                     LivingEntity var2 = (LivingEntity)this.npc.jw();
                     double var3 = var2.getMaxHealth();
                     if (SUPPORT_ATTRIBUTES) {
                        var3 = var2.getAttribute(SpigotUtil.a(Registry.ATTRIBUTE, $e$2, $e$3)).getValue();
                     }

                     var1.setProgress(var2.getHealth() / var3);
                  }
               } else {
                  String var6 = Placeholders.a(this.track, this.npc.jw() instanceof Player ? (Player)this.npc.jw() : null);
                  Double var10 = Doubles.tryParse(var6);
                  if (var10 == null) {
                     return;
                  }

                  if (var10 >= 1.0 && var10 <= 100.0) {
                     var10 = var10 / 100.0;
                  }

                  var1.setProgress(Math.max(0.0, Math.min(1.0, var10)));
               }
            }

            var1.setTitle(this.title);
            var1.setVisible(this.visible);
            if (this.progressProvider != null) {
               var1.setProgress(this.progressProvider.get());
            }

            if (this.style != null) {
               var1.setStyle(this.style);
            }

            if (this.color != null) {
               var1.setColor(this.color);
            }

            for (BarFlag var5 : BarFlag.values()) {
               var1.removeFlag(var5);
            }

            for (BarFlag var12 : this.flags) {
               var1.addFlag(var12);
            }

            var1.removeAll();

            for (Player var13 : NexusCoreAPI.ii().b(this.npc.jw().getLocation(), this.range > 0 ? this.range : gw.BOSSBAR_RANGE.asInt())) {
               if (this.viewPermission == null || var13.hasPermission(this.viewPermission)) {
                  var1.addPlayer(var13);
               }
            }
         }
      }
   }

   public void setColor(BarColor var1) {
      this.color = var1;
   }

   public void setFlags(Collection<BarFlag> var1) {
      this.flags = Lists.newArrayList(var1);
   }

   public void setFlags(List<BarFlag> var1) {
      this.flags = var1;
   }

   public void setProgressProvider(Supplier<Double> var1) {
      this.progressProvider = var1;
   }

   public void setRange(int var1) {
      this.range = var1;
   }

   public void setStyle(BarStyle var1) {
      this.style = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void setTrackVariable(String var1) {
      this.track = var1;
   }

   public void setViewPermission(String var1) {
      this.viewPermission = var1;
   }

   public void setVisible(boolean var1) {
      this.visible = var1;
   }

   @Command(
      km = {"npc"},
      kv = "bossbar --style [style] --color [color] --title [title] --visible [visible] --viewpermission [permission] --flags [flags] --track [health | placeholder] --range [range]",
      kn = "",
      ks = {"bossbar"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.bossbar"
   )
   @Requirements(
      kQ = true,
      kP = true
   )
   public static void bossbar(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"style"}) BarStyle var3,
      @Flag(kL = {"track"}) String var4,
      @Flag(kL = {"color"}) BarColor var5,
      @Flag(kL = {"visible"}) Boolean var6,
      @Flag(kL = {"range"}) Integer var7,
      @Flag(kL = {"title"}) String var8,
      @Flag(kL = {"flags"}) String var9,
      @Flag(kL = {"viewpermission"}) String var10
   ) {
      BossBarTrait var11 = var2.l(BossBarTrait.class);
      if (var3 != null) {
         var11.setStyle(var3);
      }

      if (var5 != null) {
         var11.setColor(var5);
      }

      if (var4 != null) {
         var11.setTrackVariable(var4);
      }

      if (var8 != null) {
         var11.setTitle(Messaging.H(var8));
      }

      if (var6 != null) {
         var11.setVisible(var6);
      }

      if (var7 != null && var1.hasPermission($e$4)) {
         var11.setRange(var7);
      }

      if (var10 != null) {
         var11.setViewPermission(var10);
      }

      if (var9 != null) {
         ArrayList var12 = new ArrayList();

         for (String var14 : Splitter.on(',').omitEmptyStrings().trimResults().split(var9)) {
            BarFlag var15 = lp.a(BarFlag.values(), var14);
            if (var15 != null) {
               var12.add(var15);
            }
         }

         var11.setFlags(var12);
      }
   }

   static {
      try {
         Class.forName($e$5);
      } catch (ClassNotFoundException var1) {
         SUPPORT_ATTRIBUTES = false;
      }
   }
}
