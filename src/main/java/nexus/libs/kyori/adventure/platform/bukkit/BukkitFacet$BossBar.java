package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import java.util.Set;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import nexus.libs.kyori.adventure.platform.facet.Facet$BossBar;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$BossBar extends BukkitFacet$Message<Player> implements Facet$BossBar<Player> {
   protected final BossBar bar = Bukkit.createBossBar("", BarColor.PINK, BarStyle.SOLID);

   protected BukkitFacet$BossBar(@NotNull Collection<Player> var1) {
      super(Player.class);
      this.bar.setVisible(false);

      for (Player var3 : var1) {
         this.bar.addPlayer(var3);
      }
   }

   @Override
   public void bossBarInitialized(nexus.libs.kyori.adventure.bossbar.BossBar var1) {
      Facet$BossBar.super.bossBarInitialized(var1);
      this.bar.setVisible(true);
   }

   @Override
   public void bossBarNameChanged(nexus.libs.kyori.adventure.bossbar.BossBar var1, @NotNull Component var2, @NotNull Component var3) {
      if (!this.bar.getPlayers().isEmpty()) {
         this.bar.setTitle(this.createMessage(this.bar.getPlayers().get(0), var3));
      }
   }

   @Override
   public void bossBarProgressChanged(nexus.libs.kyori.adventure.bossbar.BossBar var1, float var2, float var3) {
      this.bar.setProgress(var3);
   }

   @Override
   public void bossBarColorChanged(nexus.libs.kyori.adventure.bossbar.BossBar var1, BossBar$Color var2, BossBar$Color var3) {
      BarColor var4 = this.color(var3);
      if (var4 != null) {
         this.bar.setColor(var4);
      }
   }

   @Nullable
   private BarColor color(BossBar$Color var1) {
      if (var1 == BossBar$Color.PINK) {
         return BarColor.PINK;
      } else if (var1 == BossBar$Color.BLUE) {
         return BarColor.BLUE;
      } else if (var1 == BossBar$Color.RED) {
         return BarColor.RED;
      } else if (var1 == BossBar$Color.GREEN) {
         return BarColor.GREEN;
      } else if (var1 == BossBar$Color.YELLOW) {
         return BarColor.YELLOW;
      } else if (var1 == BossBar$Color.PURPLE) {
         return BarColor.PURPLE;
      } else if (var1 == BossBar$Color.WHITE) {
         return BarColor.WHITE;
      } else {
         Knob.logUnsupported(this, var1);
         return null;
      }
   }

   @Override
   public void bossBarOverlayChanged(nexus.libs.kyori.adventure.bossbar.BossBar var1, BossBar$Overlay var2, BossBar$Overlay var3) {
      BarStyle var4 = this.style(var3);
      if (var4 != null) {
         this.bar.setStyle(var4);
      }
   }

   @Nullable
   private BarStyle style(BossBar$Overlay var1) {
      if (var1 == BossBar$Overlay.PROGRESS) {
         return BarStyle.SOLID;
      } else if (var1 == BossBar$Overlay.NOTCHED_6) {
         return BarStyle.SEGMENTED_6;
      } else if (var1 == BossBar$Overlay.NOTCHED_10) {
         return BarStyle.SEGMENTED_10;
      } else if (var1 == BossBar$Overlay.NOTCHED_12) {
         return BarStyle.SEGMENTED_12;
      } else if (var1 == BossBar$Overlay.NOTCHED_20) {
         return BarStyle.SEGMENTED_20;
      } else {
         Knob.logUnsupported(this, var1);
         return null;
      }
   }

   @Override
   public void bossBarFlagsChanged(nexus.libs.kyori.adventure.bossbar.BossBar var1, @NotNull Set<BossBar$Flag> var2, @NotNull Set<BossBar$Flag> var3) {
      for (BossBar$Flag var5 : var3) {
         BarFlag var6 = this.flag(var5);
         if (var6 != null) {
            this.bar.removeFlag(var6);
         }
      }

      for (BossBar$Flag var8 : var2) {
         BarFlag var9 = this.flag(var8);
         if (var9 != null) {
            this.bar.addFlag(var9);
         }
      }
   }

   @Nullable
   private BarFlag flag(BossBar$Flag var1) {
      if (var1 == BossBar$Flag.DARKEN_SCREEN) {
         return BarFlag.DARKEN_SKY;
      } else if (var1 == BossBar$Flag.PLAY_BOSS_MUSIC) {
         return BarFlag.PLAY_BOSS_MUSIC;
      } else if (var1 == BossBar$Flag.CREATE_WORLD_FOG) {
         return BarFlag.CREATE_FOG;
      } else {
         Knob.logUnsupported(this, var1);
         return null;
      }
   }

   public void addViewer(@NotNull Player var1) {
      this.bar.addPlayer(var1);
   }

   public void removeViewer(@NotNull Player var1) {
      this.bar.removePlayer(var1);
   }

   @Override
   public boolean isEmpty() {
      return !this.bar.isVisible() || this.bar.getPlayers().isEmpty();
   }

   @Override
   public void close() {
      this.bar.removeAll();
   }
}
