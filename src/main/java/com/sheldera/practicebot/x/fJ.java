package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class fJ {
   private final List<NPC> anD;

   private fJ(List<NPC> var1) {
      this.anD = var1;
   }

   static fJ b(List<NPC> var0) {
      return new fJ(Collections.unmodifiableList(new ArrayList<>(var0)));
   }

   static fJ w(NPC var0) {
      return new fJ(Collections.singletonList(var0));
   }

   static fJ hJ() {
      return new fJ(Collections.emptyList());
   }

   boolean hK() {
      return this.anD.size() > 1;
   }

   boolean hL() {
      return this.anD.isEmpty();
   }

   List<NPC> hM() {
      return this.anD;
   }

   NPC hN() {
      return this.anD.size() == 1 ? this.anD.get(0) : null;
   }
}
