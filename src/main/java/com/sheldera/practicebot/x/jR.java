package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jR extends jO {
   @Persist
   public String shopName;

   public jR() {
   }

   public jR(String var1) {
      this.shopName = var1;
   }

   @Override
   public String qF() {
      ja var1 = ((gh)NexusCoreAPI.im()).pd().getShop(this.shopName);
      return var1 == null ? btG : btH + var1.jx();
   }

   @Override
   public int a(Entity var1, kZ var2) {
      return -1;
   }

   @Override
   public jQ a(jj var1, Entity var2, kZ var3, int var4) {
      return this.b(null, var2, var3, var4);
   }

   @Override
   public jQ b(jj var1, Entity var2, kZ var3, int var4) {
      if (!(var2 instanceof Player)) {
         return jQ.rz();
      } else {
         ja var5 = ((gh)NexusCoreAPI.im()).pd().getShop(this.shopName);
         Player var6 = (Player)var2;
         return jQ.a(() -> var5.ac(var6), () -> {
            var6.closeInventory();
            NexusCoreAPI.in().a(var6, () -> var5.display(var6), 2L);
         }, () -> {});
      }
   }
}
