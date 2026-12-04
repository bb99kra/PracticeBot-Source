package com.sheldera.practicebot.x;

import java.util.Objects;

public class wm {
   private final wp dKx;
   private wl dKy = wl.dKt;

   public wm(wp var1) {
      this.dKx = Objects.requireNonNull(var1, "adapter");
   }

   public wl RU() {
      return this.dKy;
   }

   public void b(wl var1) {
      this.dKy = Objects.requireNonNull(var1, "level");
   }

   private boolean c(wl var1) {
      return Objects.requireNonNull(var1, "level").compareTo(this.dKy) >= 0;
   }

   public void a(wl var1, String var2) {
      if (this.c(var1)) {
         this.dKx.a(var1, var2);
      }
   }

   public void a(wl var1, String var2, Throwable var3) {
      if (this.c(var1)) {
         this.dKx.a(var1, var2, var3);
      }
   }

   public void fQ(String var1) {
      this.a(wl.dKs, var1);
   }

   public void c(String var1, Throwable var2) {
      this.a(wl.dKs, var1, var2);
   }

   public void fR(String var1) {
      this.a(wl.dKt, var1);
   }

   public void d(String var1, Throwable var2) {
      this.a(wl.dKt, var1, var2);
   }

   public void eP(String var1) {
      this.a(wl.dKu, var1);
   }

   public void e(String var1, Throwable var2) {
      this.a(wl.dKu, var1, var2);
   }

   public void fS(String var1) {
      this.a(wl.dKv, var1);
   }

   public void f(String var1, Throwable var2) {
      this.a(wl.dKv, var1, var2);
   }
}
