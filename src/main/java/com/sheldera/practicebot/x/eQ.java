package com.sheldera.practicebot.x;

import java.util.Collections;
import java.util.List;

final class eQ {
   final List<String> Pa;
   private final List<String> Pb;

   eQ(List<String> var1, List<String> var2) {
      this.Pa = Collections.unmodifiableList(var1);
      this.Pb = Collections.unmodifiableList(var2);
   }

   List<String> gq() {
      return this.Pa;
   }

   List<String> gr() {
      return this.Pb;
   }
}
