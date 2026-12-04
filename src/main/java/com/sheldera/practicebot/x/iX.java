package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.Persistable;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.core.trait.RotationTrait;
import java.util.Collection;
import java.util.UUID;
import java.util.function.Function;
import org.bukkit.entity.Player;

public class iX implements Persistable, Cloneable {
   public Function<Player, Boolean> filter;
   @Persist
   boolean headOnly;
   @Persist
   boolean immediate;
   @Persist
   boolean linkedBody;
   @Persist
   boolean lockPitch;
   @Persist
   private float maxPitchPerTick = 10.0F;
   @Persist
   private float maxYawPerTick = 40.0F;
   volatile boolean boG = false;
   private float[] bpo = new float[]{-180.0F, 180.0F};
   public Collection<UUID> bpp;
   private float[] bpq = new float[]{-180.0F, 180.0F};

   public boolean ab(Player var1) {
      return this.filter.apply(var1);
   }

   public iX qE() {
      try {
         return (iX)super.clone();
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public String qF() {
      return this.immediate ? bpr : bps + (this.headOnly ? bpt : "") + bpu + this.maxPitchPerTick + bpv + this.maxYawPerTick + bpw;
   }

   public iX k(Function<Player, Boolean> var1) {
      this.filter = var1;
      return this;
   }

   public iX al(boolean var1) {
      this.headOnly = var1;
      return this;
   }

   public iX am(boolean var1) {
      this.immediate = var1;
      return this;
   }

   public iX an(boolean var1) {
      this.linkedBody = var1;
      return this;
   }

   @Override
   public void load(DataKey var1) {
      if (var1.A(bpx)) {
         String[] var2 = var1.getString(bpx).split(bpy);
         this.bpq = new float[]{Float.parseFloat(var2[0]), Float.parseFloat(var2[1])};
      }

      if (var1.A(bpz)) {
         String[] var3 = var1.getString(bpz).split(bpy);
         this.bpo = new float[]{Float.parseFloat(var3[0]), Float.parseFloat(var3[1])};
      }
   }

   public iX ao(boolean var1) {
      this.lockPitch = var1;
      return this;
   }

   public iX k(float var1) {
      this.maxPitchPerTick = var1;
      return this;
   }

   public iX l(float var1) {
      this.maxYawPerTick = var1;
      return this;
   }

   public iX ap(boolean var1) {
      this.boG = var1;
      return this;
   }

   public iX a(float[] var1) {
      this.bpo = var1;
      return this;
   }

   public float a(int var1, float var2, float var3) {
      float var4 = this.a(var2, var3, this.maxYawPerTick);
      return lp.a(var4, this.bpq[0], this.bpq[1], 360.0F);
   }

   public float b(int var1, float var2, float var3) {
      float var4 = this.a(var2, var3, this.maxPitchPerTick);
      return lp.a(var4, this.bpo[0], this.bpo[1], 360.0F);
   }

   private float a(float var1, float var2, float var3) {
      float var4 = lp.o(var2 - var1);
      return var1 + RotationTrait.clamp(var4, -var3, var3);
   }

   @Override
   public void save(DataKey var1) {
      if (this.bpo[0] == -180.0F && this.bpo[1] == 180.0F) {
         var1.B(bpz);
      } else {
         var1.setString(bpz, this.bpo[0] + bpy + this.bpo[1]);
      }

      if (this.bpq[0] == -180.0F && this.bpq[1] == 180.0F) {
         var1.B(bpx);
      } else {
         var1.setString(bpx, this.bpq[0] + bpy + this.bpq[1]);
      }
   }

   public iX f(Collection<UUID> var1) {
      this.bpp = var1;
      this.filter = var1x -> var1.contains(var1x.getUniqueId());
      return this;
   }

   public iX a(UUID... var1) {
      return this.f(Sets.newHashSet(var1));
   }

   public iX b(float[] var1) {
      this.bpq = var1;
      return this;
   }
}
