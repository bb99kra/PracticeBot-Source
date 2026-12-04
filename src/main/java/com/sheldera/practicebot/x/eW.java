package com.sheldera.practicebot.x;

import java.util.concurrent.ThreadFactory;

class eW implements ThreadFactory {
   eW(eV var1) {
   }

   @Override
   public Thread newThread(Runnable var1) {
      Thread var2 = new Thread(var1, Qd);
      var2.setDaemon(true);
      return var2;
   }
}
