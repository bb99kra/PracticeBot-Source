package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.command.TabCompleter;

final class ex implements TabCompleter {
   private final eD ua;
   private PluginCommand ub;
   private final ev uc = new ev();
   private final ey ud;
   private final fI ue;
   private final fu uf;
   private final fw ug;
   private PluginCommand uh;

   ex(fw var1, fI var2, eD var3, fx var4, fd var5, eY var6, eK var7, fA var8, fl var9, eH var10, eR var11, fH var12, fn var13, fu var14) {
      this.ug = var1;
      this.ue = var2;
      this.ua = var3;
      this.uf = var14;
      this.ud = new ey(var1, var2, var3, var4, this.uc, var5, var6, var7, var8, var9, var10, var12, var13, var14);
      this.ud.a(var11);
   }

   void fQ() {
      if (this.uh != null && this.uh.getTabCompleter() == this) {
         this.uh.setTabCompleter(null);
      }

      if (this.ub != null && this.ub.getTabCompleter() == this) {
         this.ub.setTabCompleter(null);
      }

      this.uh = null;
      this.ub = null;
   }

   void fR() {
      this.uh = this.ug.getCommand(ui);
      if (this.uh == null) {
         this.ug.getLogger().warning(uj);
      } else {
         this.uh.setTabCompleter(this);
      }

      this.ub = this.ug.getCommand(uk);
      if (this.ub != null) {
         this.ub.setTabCompleter(this);
      }
   }

   Boolean a(CommandSender var1, Command var2, String var3, String[] var4) {
      if (var2.getName().equalsIgnoreCase(uk)) {
         return this.ud.b(var1, var4);
      } else if (!var2.getName().equalsIgnoreCase(ui)) {
         return null;
      } else if (var4.length == 0) {
         this.ud.a(var1, 1);
         return Boolean.TRUE;
      } else {
         ew var5 = this.uc.g(var4[0]);
         if (var5 == null) {
            if (this.ud.h(var4[0])) {
               this.ud.a(var1, this.uf.a(ul, um, null));
            } else {
               this.ud.a(var1, this.uf.a(un, uo, this.a(uq, this.ud.i(var4[0]))));
            }

            return Boolean.TRUE;
         } else if (!this.ud.a(var1, var5)) {
            this.ud.a(var1, this.uf.a(ur, us, null));
            return Boolean.TRUE;
         } else if (this.ud.a(var5)) {
            this.ud.a(var1, var5, var4);
            return Boolean.TRUE;
         } else if (var4.length < 2) {
            this.ud.b(var1, var5);
            return Boolean.TRUE;
         } else {
            fJ var6 = this.ue.bi(var4[1]);
            if (var6.hL()) {
               this.ud.a(var1, this.uf.a(ut, uu, this.a(uv, this.ud.i(var4[1]))));
               return Boolean.TRUE;
            } else if (var6.hK()) {
               this.ud.a(var1, var4[1], var6.hM());
               return Boolean.TRUE;
            } else {
               this.ud.a(var1, var5, var6.hN(), var4);
               return Boolean.TRUE;
            }
         }
      }
   }

   @Override
   public List<String> onTabComplete(CommandSender var1, Command var2, String var3, String[] var4) {
      LinkedHashSet var5 = new LinkedHashSet();
      if (var2.getName().equalsIgnoreCase(uk)) {
         if (var4.length == 1) {
            this.a(var5, this.ud.a(var1), var4[0]);
         } else {
            this.a(var5, this.ud.a(var1, var4), var4[var4.length - 1]);
         }

         return this.a(var5);
      } else if (!var2.getName().equalsIgnoreCase(ui)) {
         return this.a(var5);
      } else if (var4.length == 1) {
         for (ew var7 : this.uc.fJ()) {
            if (this.ud.a(var1, var7)) {
               this.a(var5, Collections.singletonList(var7.name()), var4[0]);
            }
         }

         return this.a(var5);
      } else {
         ew var6 = this.uc.g(var4[0]);
         if (var6 != null && this.ud.a(var1, var6)) {
            if (!this.ud.a(var6) && var4.length == 2) {
               var5.addAll(this.ue.a(var4[1], 100));
            } else {
               this.a(var5, this.ud.b(var1, var6, var4), var4[var4.length - 1]);
            }

            return this.a(var5);
         } else {
            return this.a(var5);
         }
      }
   }

   private void a(Set<String> var1, Iterable<String> var2, String var3) {
      String var4 = var3 == null ? "" : var3.toLowerCase(Locale.ROOT);

      for (String var6 : var2) {
         if (var6 != null && var6.toLowerCase(Locale.ROOT).startsWith(var4)) {
            var1.add(var6);
         }
      }
   }

   private Map<String, String> a(String var1, String var2) {
      LinkedHashMap var3 = new LinkedHashMap();
      var3.put(var1, var2);
      return var3;
   }

   private List<String> a(Set<String> var1) {
      ArrayList var2 = new ArrayList(var1);
      Collections.sort(var2, String.CASE_INSENSITIVE_ORDER);
      return var2;
   }
}
