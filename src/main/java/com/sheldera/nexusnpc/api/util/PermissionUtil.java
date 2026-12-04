package com.sheldera.nexusnpc.api.util;

import java.util.Collection;
import java.util.Set;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class PermissionUtil {
   private static boolean aLK = true;

   public static boolean b(Set<String> var0, Entity var1) {
      return var0.stream().anyMatch(var1x -> var1.hasPermission(var1x));
   }

   public static Boolean a(Collection<String> var0, Player var1) {
      if (!aLK) {
         return null;
      } else {
         try {
            Permission var2 = Bukkit.getServicesManager().getRegistration(Permission.class).getProvider();
            return var0.stream().anyMatch(var2x -> var2.playerInGroup(var1, var2x));
         } catch (Throwable var3) {
            aLK = false;
            return null;
         }
      }
   }
}
