package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class kW {
   private final Set<kX> bzq = Sets.newHashSet();
   private List<Object> bzr;

   public void a(UUID var1, Consumer<Object> var2) {
      this.bzq.add(new kX(var1, var2));
   }

   public void q(UUID var1) {
      this.bzq.remove(new kX(var1, null));
   }

   public void ao(Object var1) {
      if (this.bzr != null) {
         this.bzr.add(var1);
      } else {
         for (kX var3 : this.bzq) {
            var3.bzs.accept(var1);
         }
      }
   }

   public void a(Object var1, List<UUID> var2) {
      for (kX var4 : this.bzq) {
         if (!var2.contains(var4.uuid)) {
            var4.bzs.accept(var1);
         }
      }
   }

   public void a(Object var1, Predicate<UUID> var2) {
      for (kX var4 : this.bzq) {
         if (!var2.test(var4.uuid)) {
            var4.bzs.accept(var1);
         }
      }
   }

   public void sD() {
      this.bzr = new ArrayList<>();
   }

   public void sE() {
      Iterable var1 = lc.createBundlePacket(this.bzr);
      this.bzr = null;

      for (Object var3 : var1) {
         for (kX var5 : this.bzq) {
            var5.bzs.accept(var3);
         }
      }
   }
}
