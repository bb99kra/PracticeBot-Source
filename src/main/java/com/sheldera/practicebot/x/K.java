package com.sheldera.practicebot.x;

public class K {
   private static final String ee = System.lineSeparator();
   private final StringBuilder ef = new StringBuilder();

   public void b(String var1) {
      this.ef.append(var1);
   }

   public void c(String var1) {
      this.ef.append(var1).append(ee);
   }

   public void aT() {
      this.ef.append(ee);
   }

   @Override
   public String toString() {
      return this.ef.toString();
   }
}
