package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class ig {
   private Deque<Consumer<ig>> bmZ;
   private final String bna;
   private GameProfile bnb;
   private volatile ic bnc = ic.PENDING;

   public ig(String var1, Consumer<ig> var2) {
      Objects.requireNonNull(var1);
      this.bna = var1;
      if (var2 != null) {
         this.d(var2);
      }
   }

   public void d(Consumer<ig> var1) {
      Objects.requireNonNull(var1);
      if (this.bnc != ic.PENDING) {
         var1.accept(this);
      } else {
         if (this.bmZ == null) {
            this.bmZ = new ArrayDeque<>();
         }

         this.bmZ.addLast(var1);
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ig var2 = (ig)var1;
         if (this.bna == null) {
            if (var2.bna != null) {
               return false;
            }
         } else if (!this.bna.equals(var2.bna)) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   public String qn() {
      return this.bna;
   }

   @Nullable
   public GameProfile qo() {
      return this.bnb;
   }

   public ic qp() {
      return this.bnc;
   }

   @Override
   public int hashCode() {
      return 31 + (this.bna == null ? 0 : this.bna.hashCode());
   }

   void a(@Nullable GameProfile var1, ic var2) {
      if (NexusCoreAPI.ir()) {
         NexusCoreAPI.in().i(() -> {
            this.bnb = var1;
            this.bnc = var2;
            if (this.bmZ != null) {
               while (!this.bmZ.isEmpty()) {
                  this.bmZ.removeFirst().accept(this);
               }

               this.bmZ = null;
            }
         });
      }
   }
}
