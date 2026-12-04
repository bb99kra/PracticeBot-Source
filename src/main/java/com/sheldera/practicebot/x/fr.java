package com.sheldera.practicebot.x;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

final class fr {
   final int aiO;
   final List<fq> aiP;
   final File aiQ;
   final AtomicBoolean aiR = new AtomicBoolean(true);
   final fs aiS;
   volatile ft aiT = ft.RENAME;
   final int aiU;

   fr(fs var1, File var2, List<fq> var3, int var4, int var5) {
      this.aiS = var1;
      this.aiQ = var2;
      this.aiP = Collections.unmodifiableList(new ArrayList<>(var3));
      this.aiO = var4;
      this.aiU = var5;
   }

   int ho() {
      return this.aiO;
   }

   int count() {
      return this.aiP.size();
   }

   File hp() {
      return this.aiQ;
   }

   fs hq() {
      return this.aiS;
   }

   ft hr() {
      return this.aiT;
   }

   int gz() {
      return this.aiU;
   }
}
