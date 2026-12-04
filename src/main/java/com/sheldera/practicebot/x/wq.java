package com.sheldera.practicebot.x;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;

public class wq {
   private final String dKB;
   private final String dKC;
   private final Collection<String> dKD;
   private final Collection<String> dKE;

   public wq(String var1, String var2, Collection<String> var3, Collection<String> var4) {
      this.dKB = Objects.requireNonNull(var1, "pattern").replace("{}", ".");
      this.dKC = Objects.requireNonNull(var2, "relocatedPattern").replace("{}", ".");
      this.dKD = var3 != null ? Collections.unmodifiableList(new LinkedList<>(var3)) : Collections.emptyList();
      this.dKE = var4 != null ? Collections.unmodifiableList(new LinkedList<>(var4)) : Collections.emptyList();
   }

   public wq(String var1, String var2) {
      this(var1, var2, null, null);
   }

   public String me() {
      return this.dKB;
   }

   public String RV() {
      return this.dKC;
   }

   public Collection<String> RW() {
      return this.dKD;
   }

   public Collection<String> RX() {
      return this.dKE;
   }

   public static wr RY() {
      return new wr();
   }
}
