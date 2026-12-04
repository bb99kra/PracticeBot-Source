package com.sheldera.practicebot.x;

import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class wn implements wp {
   private final Logger dKz;

   public wn(Logger var1) {
      this.dKz = Objects.requireNonNull(var1, "logger");
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(wl var1, String var2) {
      switch ((wl)Objects.requireNonNull(var1, "level")) {
         case dKs:
            this.dKz.log(Level.FINE, var2);
            break;
         case dKt:
            this.dKz.log(Level.INFO, var2);
            break;
         case dKu:
            this.dKz.log(Level.WARNING, var2);
            break;
         case dKv:
            this.dKz.log(Level.SEVERE, var2);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(wl var1, String var2, Throwable var3) {
      switch ((wl)Objects.requireNonNull(var1, "level")) {
         case dKs:
            this.dKz.log(Level.FINE, var2, var3);
            break;
         case dKt:
            this.dKz.log(Level.INFO, var2, var3);
            break;
         case dKu:
            this.dKz.log(Level.WARNING, var2, var3);
            break;
         case dKv:
            this.dKz.log(Level.SEVERE, var2, var3);
      }
   }
}
