package com.sheldera.practicebot.x;

import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;

public class wr {
   private String pattern;
   private String dKC;
   private final Collection<String> dKF = new LinkedList<>();
   private final Collection<String> dKG = new LinkedList<>();

   public wr fT(String var1) {
      this.pattern = Objects.requireNonNull(var1, "pattern");
      return this;
   }

   public wr fU(String var1) {
      this.dKC = Objects.requireNonNull(var1, "relocatedPattern");
      return this;
   }

   public wr fV(String var1) {
      this.dKF.add(Objects.requireNonNull(var1, "include"));
      return this;
   }

   public wr fW(String var1) {
      this.dKG.add(Objects.requireNonNull(var1, "exclude"));
      return this;
   }

   public wq RZ() {
      return new wq(this.pattern, this.dKC, this.dKF, this.dKG);
   }
}
