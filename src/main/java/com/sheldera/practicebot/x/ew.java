package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class ew {
   private final List<String> tW;
   private final String description;
   private final String tX;
   private final String name;
   private final String tY;
   private final String tZ;

   ew(String var1, String var2, String var3, String var4, String var5, List<String> var6) {
      this.name = var1;
      this.tZ = var2;
      this.description = var3;
      this.tY = var4;
      this.tX = var5;
      this.tW = Collections.unmodifiableList(new ArrayList<>(var6));
   }

   List<String> fL() {
      return this.tW;
   }

   String fM() {
      return this.description;
   }

   String fN() {
      return this.tX;
   }

   String name() {
      return this.name;
   }

   String fO() {
      return this.tY;
   }

   String fP() {
      return this.tZ;
   }
}
