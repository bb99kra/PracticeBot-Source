package com.sheldera.practicebot.x;

public final class ui {
   private final ud doC;

   ui(ud var1) {
      this.doC = var1;
   }

   public <T> T get(Object var1) {
      return (T)this.doC.NU().dataGet(this.doC, var1);
   }

   public boolean ba(Object var1) {
      return this.doC.NU().dataHas(this.doC, var1);
   }

   public void bb(Object var1) {
      this.doC.NU().dataRemove(this.doC, var1);
   }

   public void set(Object var1, Object var2) {
      this.doC.NU().dataSet(this.doC, var1, var2, false);
   }

   public void b(Object var1, Object var2) {
      this.doC.NU().dataSet(this.doC, var1, var2, true);
   }
}
