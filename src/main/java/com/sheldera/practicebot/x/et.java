package com.sheldera.practicebot.x;

import java.util.concurrent.locks.ReentrantLock;

final class et<T> extends t<T> {
   transient ReentrantLock pY;
   ec<T> oy;

   et(long[] var1, T var2, boolean var3) {
      super(var1, (T)var2);
      this.oy = null;
      this.pY = var3 ? new ReentrantLock() : null;
   }

   et(ec<T> var1, boolean var2) {
      super(null, null);
      this.oy = var1;
      this.pY = var2 ? new ReentrantLock() : null;
   }

   void f(ec<T> var1) {
      this.b(null, null);
      this.oy = var1;
   }

   void j(long[] var1, T var2) {
      this.b(var1, (T)var2);
      this.oy = null;
   }
}
