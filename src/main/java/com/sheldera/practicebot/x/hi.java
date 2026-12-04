package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Iterator;
import java.util.UUID;

class hi implements Iterator<NPC> {
   Iterator<NPC> bhF;
   UUID bhG;

   hi(hh var1) {
      this.bhH = var1;
      this.bhF = this.bhH.bhq.values().iterator();
   }

   @Override
   public boolean hasNext() {
      return this.bhF.hasNext();
   }

   public NPC pI() {
      NPC var1 = this.bhF.next();
      if (var1 != null && var1.iE() != null) {
         this.bhG = var1.iE();
      }

      return var1;
   }

   @Override
   public void remove() {
      this.bhF.remove();
      if (this.bhG != null) {
         this.bhH.bht.remove(this.bhG);
         this.bhG = null;
      }
   }
}
