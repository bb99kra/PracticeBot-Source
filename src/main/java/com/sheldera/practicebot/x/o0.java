package com.sheldera.practicebot.x;

import java.io.BufferedReader;
import java.io.IOException;

public class o0 {
   private final BufferedReader cZ;
   private String da = null;
   private int db = 0;

   public o0(BufferedReader var1) {
      this.cZ = var1;

      try {
         this.da = var1.readLine();
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
   }

   public String H() {
      try {
         String var1 = this.da.substring(this.db);
         this.da = this.cZ.readLine();
         if (this.da != null) {
            this.da = this.da.trim();
         }

         this.db = 0;
         return var1;
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }
   }

   public void close() {
      try {
         this.cZ.close();
      } catch (IOException var2) {
         throw new RuntimeException(var2);
      }
   }

   public boolean hasNext() {
      return this.da != null;
   }

   public String I() {
      int var1;
      while ((var1 = this.da.indexOf(32, this.db)) == this.db) {
         this.db++;
      }

      String var2;
      if (var1 < 0) {
         var2 = this.da.substring(this.db);
         this.H();
      } else {
         var2 = this.da.substring(this.db, var1);
         this.db = var1 + 1;
      }

      return var2;
   }
}
