package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import java.util.Arrays;
import java.util.Iterator;

class gj implements Iterator<NPCRegistry> {
   Iterator<NPCRegistry> aTj;

   gj(gh var1) {
      this.aTk = var1;
   }

   @Override
   public boolean hasNext() {
      return this.aTj == null ? true : this.aTj.hasNext();
   }

   public NPCRegistry pu() {
      if (this.aTj == null) {
         this.aTj = Iterables.concat(this.aTk.aRH.values(), this.aTk.aRs, Arrays.asList(this.aTk.aRJ)).iterator();
         return this.aTk.aRz;
      } else {
         return this.aTj.next();
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
