package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jH extends jO {
   @Persist
   public int exp;

   public jH() {
   }

   public jH(int var1) {
      this.exp = var1;
   }

   @Override
   public String qF() {
      return this.exp == 1 ? this.exp + bsQ : this.exp + bsR;
   }

   @Override
   public int a(Entity var1, kZ var2) {
      return !(var1 instanceof Player) ? 0 : ((Player)var1).getLevel() / this.exp;
   }

   @Override
   public jQ a(jj var1, Entity var2, kZ var3, int var4) {
      if (!(var2 instanceof Player var5)) {
         return jQ.rz();
      } else {
         int var6 = this.exp * var4;
         return jQ.a(() -> true, () -> var5.setLevel(var5.getLevel() + var6), () -> var5.setLevel(var5.getLevel() - var6));
      }
   }

   @Override
   public jQ b(jj var1, Entity var2, kZ var3, int var4) {
      if (!(var2 instanceof Player var5)) {
         return jQ.rz();
      } else {
         int var6 = this.exp * var4;
         return jQ.a(() -> var5.getLevel() >= var6, () -> var5.setLevel(var5.getLevel() - var6), () -> var5.setLevel(var5.getLevel() + var6));
      }
   }
}
