package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Placeholders;
import java.util.ArrayList;
import java.util.List;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class jT extends jO {
   @Persist
   public List<String> permissions = new ArrayList<>();

   public jT() {
   }

   public jT(List<String> var1) {
      this.permissions = var1;
   }

   @Override
   public String qF() {
      String var1 = this.permissions.size() + btK;

      for (int var2 = 0; var2 < this.permissions.size(); var2++) {
         var1 = var1 + btL + this.permissions.get(var2);
         if (var2 == 3) {
            var1 = var1 + btM;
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
      if (!(var2 instanceof Player var5)) {
         return jQ.rz();
      } else {
         Permission var6 = rI();
         return var6 == null ? jQ.rz() : jQ.a(() -> true, () -> {
            for (String var4x : this.permissions) {
               var6.playerAdd(null, var5, Placeholders.a(var4x, var5));
            }
         }, () -> {
            for (String var4x : this.permissions) {
               var6.playerRemove(null, var5, Placeholders.a(var4x, var5));
            }
         });
      }
   }

   @Override
   public jQ b(jj var1, Entity var2, kZ var3, int var4) {
      if (!(var2 instanceof Player var5)) {
         return jQ.rz();
      } else {
         Permission var6 = rI();
         return var6 == null ? jQ.rz() : jQ.a(() -> {
            for (String var4x : this.permissions) {
               if (!var6.playerHas(var5, Placeholders.a(var4x, var5))) {
                  return false;
               }
            }

            return true;
         }, () -> {
            for (String var4x : this.permissions) {
               var6.playerRemove(null, var5, Placeholders.a(var4x, var5));
            }
         }, () -> {
            for (String var4x : this.permissions) {
               var6.playerAdd(null, var5, Placeholders.a(var4x, var5));
            }
         });
      }
   }

   private static Permission rI() {
      try {
         return Bukkit.getServicesManager().getRegistration(Permission.class) == null
            ? null
            : Bukkit.getServicesManager().getRegistration(Permission.class).getProvider();
      } catch (Throwable var1) {
         return null;
      }
   }
}
