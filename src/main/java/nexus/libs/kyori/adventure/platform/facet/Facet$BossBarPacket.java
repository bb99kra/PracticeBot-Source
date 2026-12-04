package nexus.libs.kyori.adventure.platform.facet;

import java.util.Set;
import nexus.libs.kyori.adventure.bossbar.BossBar$Color;
import nexus.libs.kyori.adventure.bossbar.BossBar$Flag;
import nexus.libs.kyori.adventure.bossbar.BossBar$Overlay;
import org.jetbrains.annotations.NotNull;

public interface Facet$BossBarPacket<V> extends Facet$BossBar<V> {
   int ACTION_ADD = 0;
   int ACTION_REMOVE = 1;
   int ACTION_HEALTH = 2;
   int ACTION_TITLE = 3;
   int ACTION_STYLE = 4;
   int ACTION_FLAG = 5;

   default int createColor(BossBar$Color var1) {
      if (var1 == BossBar$Color.PURPLE) {
         return 5;
      } else if (var1 == BossBar$Color.PINK) {
         return 0;
      } else if (var1 == BossBar$Color.BLUE) {
         return 1;
      } else if (var1 == BossBar$Color.RED) {
         return 2;
      } else if (var1 == BossBar$Color.GREEN) {
         return 3;
      } else if (var1 == BossBar$Color.YELLOW) {
         return 4;
      } else if (var1 == BossBar$Color.WHITE) {
         return 6;
      } else {
         Knob.logUnsupported(this, var1);
         return 5;
      }
   }

   default int createOverlay(BossBar$Overlay var1) {
      if (var1 == BossBar$Overlay.PROGRESS) {
         return 0;
      } else if (var1 == BossBar$Overlay.NOTCHED_6) {
         return 1;
      } else if (var1 == BossBar$Overlay.NOTCHED_10) {
         return 2;
      } else if (var1 == BossBar$Overlay.NOTCHED_12) {
         return 3;
      } else if (var1 == BossBar$Overlay.NOTCHED_20) {
         return 4;
      } else {
         Knob.logUnsupported(this, var1);
         return 0;
      }
   }

   default byte createFlag(byte var1, @NotNull Set<BossBar$Flag> var2, @NotNull Set<BossBar$Flag> var3) {
      byte var4 = var1;

      for (BossBar$Flag var6 : var2) {
         if (var6 == BossBar$Flag.DARKEN_SCREEN) {
            var4 = (byte)(var4 | 1);
         } else if (var6 == BossBar$Flag.PLAY_BOSS_MUSIC) {
            var4 = (byte)(var4 | 2);
         } else if (var6 == BossBar$Flag.CREATE_WORLD_FOG) {
            var4 = (byte)(var4 | 4);
         } else {
            Knob.logUnsupported(this, var6);
         }
      }

      for (BossBar$Flag var8 : var3) {
         if (var8 == BossBar$Flag.DARKEN_SCREEN) {
            var4 &= -2;
         } else if (var8 == BossBar$Flag.PLAY_BOSS_MUSIC) {
            var4 &= -3;
         } else if (var8 == BossBar$Flag.CREATE_WORLD_FOG) {
            var4 &= -5;
         } else {
            Knob.logUnsupported(this, var8);
         }
      }

      return var4;
   }
}
