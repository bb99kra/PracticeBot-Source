package com.sheldera.practicebot.x;

import com.google.common.base.Throwables;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nullable;

class id implements Runnable {
   private final List<ig> bmJ = new ArrayList<>();
   private final Map<String, ig> bmK = new HashMap<>(40);
   private final Object bmL = new Object();

   void a(String var1, @Nullable Consumer<ig> var2) {
      Objects.requireNonNull(var1);
      var1 = var1.toLowerCase(Locale.ROOT);
      ig var3;
      synchronized (this.bmL) {
         var3 = this.bmK.get(var1);
         if (var3 == null) {
            var3 = new ig(var1, var2);
            this.bmJ.add(var3);
            this.bmK.put(var1, var3);
            return;
         }

         if (var3.qp() == ic.TOO_MANY_REQUESTS) {
            this.bmJ.add(var3);
         }
      }

      if (var2 != null) {
         if (var3.qp() != ic.PENDING && var3.qp() != ic.TOO_MANY_REQUESTS) {
            a(var2, var3);
         } else {
            a(var3, var2);
         }
      }
   }

   public void b(String var1, Consumer<ig> var2) {
      Objects.requireNonNull(var1);
      var1 = var1.toLowerCase(Locale.ROOT);
      ig var3;
      synchronized (this.bmL) {
         var3 = this.bmK.get(var1);
         if (var3 != null) {
            if (var3.qp() == ic.TOO_MANY_REQUESTS) {
               this.bmJ.add(var3);
            } else {
               this.bmK.remove(var1);
               this.bmJ.remove(var3);
               var3 = null;
            }
         }

         if (var3 == null) {
            var3 = new ig(var1, var2);
            this.bmJ.add(var3);
            this.bmK.put(var1, var3);
            return;
         }
      }

      if (var2 != null) {
         if (var3.qp() != ic.PENDING && var3.qp() != ic.TOO_MANY_REQUESTS) {
            a(var2, var3);
         } else {
            a(var3, var2);
         }
      }
   }

   private void e(Collection<ig> var1) {
      Objects.requireNonNull(var1);
      ArrayList var2 = new ArrayList(var1.size());
      ArrayList var3 = new ArrayList(0);

      for (ig var5 : var1) {
         if (lp.bK(var5.qn())) {
            var3.add(var5.qn());
         } else {
            var2.add(var5.qn());
         }
      }

      lc.a(var2.toArray(new String[0]), new ie(this, var1));

      for (String var11 : var3) {
         String var6 = lp.bM(var11);
         ig var7 = a(var11, var1);

         try {
            Long var8 = lb.bI(var6);
            if (var8 == null) {
               var7.a(null, ic.NOT_FOUND);
            } else {
               var7.a(lb.c(var11, var8), ic.SUCCESS);
            }
         } catch (Exception var9) {
            var7.a(null, ic.FAILED);
         }
      }
   }

   @Override
   public void run() {
      ArrayList var1;
      synchronized (this.bmL) {
         if (this.bmJ.isEmpty()) {
            return;
         }

         var1 = new ArrayList(10);

         for (int var3 = 0; var3 < 30 && !this.bmJ.isEmpty(); var3++) {
            var1.add(this.bmJ.remove(this.bmJ.size() - 1));
         }
      }

      try {
         this.e(var1);
      } catch (Exception var5) {
         Messaging.f(bmM + var5.getMessage());

         for (ig var4 : var1) {
            var4.a(null, ic.FAILED);
         }
      }
   }

   private static void a(ig var0, Consumer<ig> var1) {
      NexusCoreAPI.in().a(() -> var0.d(var1), 1L);
   }

   @Nullable
   static ig a(String var0, Collection<ig> var1) {
      var0 = var0.toLowerCase(Locale.ROOT);

      for (ig var3 : var1) {
         if (var3.qn().equals(var0)) {
            return var3;
         }
      }

      return null;
   }

   static String b(Throwable var0) {
      return Throwables.getRootCause(var0).getMessage();
   }

   static boolean a(Exception var0) {
      String var1 = var0.getMessage();
      String var2 = var0.getCause() != null ? var0.getCause().getMessage() : null;
      return var1 != null && var1.contains(bmN) || var2 != null && var2.contains(bmN);
   }

   static boolean c(Throwable var0) {
      String var1 = var0.getMessage();
      String var2 = var0.getCause() != null ? var0.getCause().getMessage() : null;
      return var1 != null && (var1.contains(bmO) || var1.contains(bmP)) || var2 != null && (var2.contains(bmO) || var2.contains(bmP));
   }

   private static void a(Consumer<ig> var0, ig var1) {
      NexusCoreAPI.in().a(() -> var0.accept(var1), 1L);
   }
}
