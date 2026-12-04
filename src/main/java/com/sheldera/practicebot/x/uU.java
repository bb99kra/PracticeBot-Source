package com.sheldera.practicebot.x;

import java.util.List;

public record uU(String dAN, List<String> dAO, List<String> dAP) {
   public uU(String dAN, List<String> dAO, List<String> dAP) {
      dAO = List.copyOf(dAO);
      dAP = List.copyOf(dAP);
      this.dAN = dAN;
      this.dAO = dAO;
      this.dAP = dAP;
   }

   public boolean Ao() {
      return this.dAO.isEmpty();
   }

   public String key() {
      return this.dAN;
   }

   public List<String> gq() {
      return this.dAO;
   }

   public List<String> gr() {
      return this.dAP;
   }
}
