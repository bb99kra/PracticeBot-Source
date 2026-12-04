package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;

final class eM {
   String OO = "";
   final LinkedHashMap<String, eN> OP = new LinkedHashMap<>();

   String gj() {
      return this.OO;
   }

   List<eN> gk() {
      ArrayList var1 = new ArrayList<>(this.OP.values());
      var1.sort(Comparator.comparingInt(eN::go).thenComparingInt(eN::gl));
      return Collections.unmodifiableList(var1);
   }
}
