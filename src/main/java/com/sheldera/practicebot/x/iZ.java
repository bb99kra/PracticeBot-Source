package com.sheldera.practicebot.x;

import java.util.function.Function;
import org.bukkit.entity.Player;

public abstract class iZ implements Cloneable {
   public float bodyYaw;
   public float bpE;
   public float pitch;

   public iZ(float var1, float var2, float var3) {
      this.bodyYaw = var1;
      this.bpE = var2;
      this.pitch = var3;
   }

   public abstract void j(Function<Player, Boolean> var1);

   public iZ qJ() {
      try {
         return (iZ)super.clone();
      } catch (CloneNotSupportedException var2) {
         var2.printStackTrace();
         return null;
      }
   }
}
