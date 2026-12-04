package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.core.trait.HologramTrait;
import org.joml.Vector3d;

public class iH {
   public double boE;
   public double boF;
   public boolean boG;
   public iI boH;
   public String text;
   public int ticks;

   public iH(HologramTrait var1, String var2, boolean var3, int var4, iI var5) {
      this.boI = var1;
      if (HologramTrait.ITEM_MATCHER.matcher(var2).find()) {
         this.boE = 0.21;
         this.boF = 0.07;
         var5 = new iM();
      }

      this.boG = var3;
      this.ticks = var4;
      this.boH = (iI)var5;
      if (this.boH instanceof iN var6) {
         var6.setViewRange(var1.viewRange);
         var6.d(var1.registry);
      }

      this.setText(var2);
   }

   public iH(HologramTrait var1, String var2, iI var3) {
      this(var1, var2, false, -1, var3);
   }

   public void qs() {
      this.boH.mV();
   }

   public void a(Vector3d var1) {
      this.boH.b(HologramTrait.access$000(this.boI), var1);
   }

   public void setText(String var1) {
      this.text = var1 == null ? "" : var1;
      if (HologramTrait.ITEM_MATCHER.matcher(this.text).find() && !(this.boH instanceof iM)) {
         this.boH.mV();
         this.boE = 0.21;
         this.boF = 0.07;
         this.boH = new iM();
      }

      this.boH.k(HologramTrait.access$100(this.boI), var1);
   }
}
