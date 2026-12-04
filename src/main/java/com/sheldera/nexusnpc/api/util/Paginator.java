package com.sheldera.nexusnpc.api.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.command.CommandSender;

public class Paginator {
   private boolean aLu;
   private String ajt;
   private final List<String> lines = new ArrayList<>();
   private String aLv;
   private boolean aLw;
   private static final int aLx = 9;

   public Paginator() {
   }

   public Paginator(Collection<String> var1) {
      this.lines.addAll(var1);
   }

   public Paginator(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         this.lines.add("");
      }
   }

   public void addLine(String var1) {
      this.lines.add(var1);
   }

   public Paginator ae(boolean var1) {
      this.aLu = var1;
      return this;
   }

   public Paginator oC() {
      this.aLw = true;
      this.aLv = aLy;
      return this;
   }

   public Paginator R(String var1) {
      this.aLw = true;
      this.aLv = var1;
      return this;
   }

   public String getPageText(int var1) {
      int var2 = this.aLu ? 200 : 9;
      int var3 = (int)(Math.ceil((double)this.lines.size() / var2) == 0.0 ? 1.0 : Math.ceil((double)this.lines.size() / var2));
      if (var1 > 0 && var1 <= var3) {
         int var4 = var2 * var1 - var2;
         int var5 = var1 * var2;
         String var6 = var1 + aLz + var3;
         if (this.aLw) {
            if (var1 > 1) {
               var6 = aLA + this.aLv.replace(aLB, "" + (var1 - 1)) + aLC + var6;
            }

            if (var3 > 1 && var1 != var3) {
               var6 = var6 + aLD + this.aLv.replace(aLB, "" + (var1 + 1)) + aLE;
            }
         }

         String var7 = this.ajt == null ? "" : ak(aLF + this.ajt + aLG + var6);
         if (this.lines.size() < var5) {
            var5 = this.lines.size();
         }

         for (String var9 : this.lines.subList(var4, var5)) {
            var7 = var7 + aLH + var9;
         }

         return var7;
      } else {
         return null;
      }
   }

   public boolean hasPage(int var1) {
      int var2 = this.aLu ? 200 : 9;
      int var3 = (int)(Math.ceil((double)this.lines.size() / var2) == 0.0 ? 1.0 : Math.ceil((double)this.lines.size() / var2));
      return var1 > 0 && var1 <= var3;
   }

   public Paginator S(String var1) {
      this.ajt = var1;
      return this;
   }

   public boolean sendPage(CommandSender var1, int var2) {
      String var3 = this.getPageText(var2);
      if (var3 != null) {
         Messaging.a(var1, var3);
         return true;
      } else {
         return false;
      }
   }

   public static String ak(Object var0) {
      return aLI + var0.toString() + aLJ;
   }
}
