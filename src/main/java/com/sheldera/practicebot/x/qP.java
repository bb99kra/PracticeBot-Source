package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.metadata.MetadataValue;
import org.bukkit.permissions.PermissionAttachment;
import org.bukkit.plugin.Plugin;

public final class qP {
   private static final String cLf = "practicebot-anticheat-permissions";
   private static final Set<String> cLg = Set.of("angleguard.bypass", "angleguard.bypass.*", "angleguard.exempt", "angleguard.ignore");
   private final PracticeBotPlugin cLh;
   private final nO cLi;
   private final AtomicBoolean cLj = new AtomicBoolean();

   public qP(PracticeBotPlugin var1, nO var2) {
      this.cLh = var1;
      this.cLi = var2;
   }

   public void m0(Player var1) {
      if (var1 != null) {
         PermissionAttachment var2 = this.m1(var1);
         if (var2 == null) {
            var2 = var1.addAttachment(this.cLh);
            var1.setMetadata("practicebot-anticheat-permissions", new FixedMetadataValue(this.cLh, var2));
         }

         for (String var4 : Set.copyOf(var2.getPermissions().keySet())) {
            var2.unsetPermission(var4);
         }

         if (!this.cLi.xN()) {
            var1.recalculatePermissions();
         } else {
            Plugin var9 = this.Hp();
            LinkedHashSet var10 = new LinkedHashSet();
            if (var9 != null) {
               Bukkit.getPluginManager().getPermissions().forEach(var1x -> var10.add(var1x.getName()));
            }

            Set var5 = a(this.cLi.xO(), var10, var9 != null);

            for (String var7 : var5) {
               var2.setPermission(var7, true);
            }

            var1.recalculatePermissions();
            if (var9 != null && this.cLj.compareAndSet(false, true)) {
               LinkedHashSet var11 = new LinkedHashSet();

               for (String var8 : var5) {
                  if (!var1.hasPermission(var8)) {
                     var11.add(var8);
                  }
               }

               if (var11.isEmpty()) {
                  this.cLh.getLogger().info("AngleGuard detected; verified " + var5.size() + " bot exemption permission(s).");
               } else {
                  this.cLh.getLogger().warning("AngleGuard bot exemption verification failed for: " + String.join(", ", var11));
               }
            }
         }
      }
   }

   static Set<String> a(Collection<String> var0, Collection<String> var1, boolean var2) {
      LinkedHashSet var3 = new LinkedHashSet();
      if (var0 != null) {
         var0.stream().filter(var0x -> var0x != null && !var0x.isBlank()).map(var0x -> var0x.trim().toLowerCase(Locale.ROOT)).forEach(var3::add);
      }

      if (var3.isEmpty()) {
         var3.addAll(cLg);
      }

      if (var2 && var1 != null) {
         var1.stream().filter(qP::dJ).map(var0x -> var0x.toLowerCase(Locale.ROOT)).forEach(var3::add);
      }

      return var3;
   }

   static boolean dJ(String var0) {
      if (var0 == null) {
         return false;
      } else {
         String var1 = var0.trim().toLowerCase(Locale.ROOT);
         boolean var2 = var1.startsWith("angleguard.") || var1.startsWith("angle.guard.") || var1.startsWith("ag.");
         boolean var3 = var1.contains("bypass") || var1.contains("exempt") || var1.contains("ignore");
         return var2 && var3;
      }
   }

   private PermissionAttachment m1(Player var1) {
      for (MetadataValue var3 : var1.getMetadata("practicebot-anticheat-permissions")) {
         if (var3.getOwningPlugin() == this.cLh && var3.value() instanceof PermissionAttachment var4) {
            return var4;
         }
      }

      return null;
   }

   private Plugin Hp() {
      for (Plugin var4 : Bukkit.getPluginManager().getPlugins()) {
         String var5 = var4.getName().replaceAll("[^A-Za-z0-9]", "").toLowerCase(Locale.ROOT);
         if (var5.contains("angleguard")) {
            return var4;
         }
      }

      return null;
   }
}
