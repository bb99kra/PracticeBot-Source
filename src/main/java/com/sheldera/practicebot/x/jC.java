package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jC extends jO {
   @Persist
   public List<String> commands = new ArrayList<>();
   @Persist
   public boolean op = false;
   @Persist
   public boolean server = false;

   public jC() {
   }

   public jC(List<String> var1) {
      this.commands = var1;
   }

   @Override
   public String qF() {
      String var1 = this.commands.size() + bsv;

      for (int var2 = 0; var2 < this.commands.size(); var2++) {
         var1 = var1 + bsw + this.commands.get(var2);
         if (var2 == 3) {
            var1 = var1 + bsx;
            break;
         }
      }

      return var1;
   }

   @Override
   public int a(Entity var1, kZ var2) {
      return -1;
   }

   @Override
   public jQ a(jj var1, Entity var2, kZ var3, int var4) {
      return !(var2 instanceof Player var5) ? jQ.rz() : jQ.a(() -> true, () -> {
         for (int var4x = 0; var4x < var4; var4x++) {
            for (String var6 : this.commands) {
               lp.a(null, var5, var6, this.op, !this.server);
            }
         }

         var3.refresh();
      }, () -> {});
   }

   @Override
   public jQ b(jj var1, Entity var2, kZ var3, int var4) {
      return !(var2 instanceof Player var5) ? jQ.rz() : jQ.a(() -> true, () -> {
         for (int var4x = 0; var4x < var4; var4x++) {
            for (String var6 : this.commands) {
               lp.a(null, var5, var6, this.op, !this.server);
            }
         }

         var3.refresh();
      }, () -> {});
   }
}
