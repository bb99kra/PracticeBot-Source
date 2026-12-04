package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.NexusEquipmentSlot;
import com.sheldera.nexusnpc.api.NexusInteractionStats;
import com.sheldera.nexusnpc.api.NexusNpcAPI;
import com.sheldera.nexusnpc.api.NexusNpcCreateRequest;
import com.sheldera.nexusnpc.api.NexusNpcDescriptor;
import com.sheldera.nexusnpc.api.NexusTrigger;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

final class fC implements NexusNpcAPI {
   private final eD alc;
   private final eH ald;
   private final fd ale;
   private final fI alf;
   private final fA alg;
   private final fH alh;

   fC(fI var1, eD var2, fA var3, eH var4, fH var5, fd var6) {
      this.alf = var1;
      this.alc = var2;
      this.alg = var3;
      this.ald = var4;
      this.alh = var5;
      this.ale = var6;
   }

   @Override
   public CompletableFuture<NPC> a(NexusNpcCreateRequest var1) {
      CompletableFuture var2 = new CompletableFuture();
      if (var1 == null) {
         var2.completeExceptionally(new IllegalArgumentException(ali));
         return var2;
      } else {
         String var3 = var1.iC();
         if (var3 != null && var3.matches(alj)) {
            Location var4 = var1.getLocation();
            if (!var1.shouldSpawn() || var4 != null && var4.getWorld() != null) {
               NexusCoreAPI.in().i(() -> {
                  if (!this.alf.a(var3, null)) {
                     var2.completeExceptionally(new IllegalArgumentException(alu + var3));
                  } else {
                     NPC var5;
                     try {
                        var5 = NexusCoreAPI.il().a(var1.iB(), var1.iA());
                        if (!this.alf.h(var5, var3)) {
                           var5.j(Bukkit.getConsoleSender());
                           var2.completeExceptionally(new IllegalStateException(alv));
                           return;
                        }

                        var5.l(Spawned.class).setSpawned(var1.shouldSpawn());
                        if (var4 != null) {
                           var5.l(CurrentLocation.class).setLocation(var4);
                        }

                        this.alf.q(var5);
                     } catch (RuntimeException var7) {
                        var2.completeExceptionally(var7);
                        return;
                     }

                     if (!var1.shouldSpawn()) {
                        var2.complete(var5);
                     } else {
                        NexusCoreAPI.in().b(var4, () -> {
                           try {
                              if (!var5.a(var4, SpawnReason.PLUGIN)) {
                                 var5.j(Bukkit.getConsoleSender());
                                 var2.completeExceptionally(new IllegalStateException(alw));
                              } else {
                                 var2.complete(var5);
                              }
                           } catch (RuntimeException var4xx) {
                              var5.j(Bukkit.getConsoleSender());
                              var2.completeExceptionally(var4xx);
                           }
                        });
                     }
                  }
               });
               return var2;
            } else {
               var2.completeExceptionally(new IllegalArgumentException(all));
               return var2;
            }
         } else {
            var2.completeExceptionally(new IllegalArgumentException(alk));
            return var2;
         }
      }
   }

   @Override
   public CompletableFuture<Boolean> f(UUID var1) {
      NPC var2 = this.alf.h(var1);
      if (var2 == null) {
         return CompletableFuture.completedFuture(Boolean.FALSE);
      } else {
         CompletableFuture var3 = new CompletableFuture();
         this.c(var2, () -> {
            try {
               var2.j(Bukkit.getConsoleSender());
               var3.complete(Boolean.TRUE);
            } catch (RuntimeException var3x) {
               var3.completeExceptionally(var3x);
            }
         });
         return var3;
      }
   }

   @Override
   public CompletableFuture<Void> a(NPC var1, Player var2, NexusTrigger var3) {
      CompletableFuture var4 = new CompletableFuture();
      if (var1 != null && var2 != null && var3 != null) {
         NexusCoreAPI.in().b(var2, () -> {
            try {
               this.alc.a(var1, var2, eG.valueOf(var3.name()));
               var4.complete(null);
            } catch (RuntimeException var6) {
               var4.completeExceptionally(var6);
            }
         });
         return var4;
      } else {
         var4.completeExceptionally(new IllegalArgumentException(alm));
         return var4;
      }
   }

   @Override
   public Optional<NPC> bf(String var1) {
      return Optional.ofNullable(this.alf.bj(var1));
   }

   @Override
   public Optional<NPC> g(UUID var1) {
      return Optional.ofNullable(this.alf.h(var1));
   }

   @Override
   public NexusInteractionStats l(NPC var1) {
      if (var1 == null) {
         throw new IllegalArgumentException(aln);
      } else {
         eI var2 = this.ald.c(var1);
         return new NexusInteractionStats(var1.iE(), var2.gh(), var2.gc(), var2.ge(), var2.ga(), var2.gf(), var2.gg());
      }
   }

   @Override
   public String getApiVersion() {
      return alo;
   }

   @Override
   public String c(UUID var1, NPC var2, String var3, String var4) {
      this.b(var1, var2, var3);
      return this.alg.a(var1, var2, var3, var4);
   }

   @Override
   public String m(NPC var1) {
      if (var1 == null) {
         throw new IllegalArgumentException(aln);
      } else {
         return this.alf.r(var1);
      }
   }

   @Override
   public List<NexusNpcDescriptor> hy() {
      ArrayList var1 = new ArrayList();

      for (fK var3 : this.alf.hH()) {
         var1.add(new NexusNpcDescriptor(var3.hQ(), var3.hO(), var3.displayName(), var3.hP()));
      }

      return Collections.unmodifiableList(var1);
   }

   @Override
   public void g(Player var1, NPC var2) {
      if (var1 != null && var2 != null) {
         this.ale.b(var1, var2);
      } else {
         throw new IllegalArgumentException(alp);
      }
   }

   @Override
   public void h(Player var1, NPC var2) {
      if (var1 != null && var2 != null) {
         this.c(var2, () -> {
            if (var1.isOnline()) {
               var2.l(ShopTrait.class).getDefaultShop().display(var1);
            }
         });
      } else {
         throw new IllegalArgumentException(alp);
      }
   }

   @Override
   public CompletableFuture<Boolean> a(NPC var1, NexusEquipmentSlot var2, String var3, String var4) {
      if (var1 != null && var2 != null) {
         CompletableFuture var5 = new CompletableFuture();
         this.c(var1, () -> {
            try {
               var5.complete(this.alh.a(var1, Equipment$EquipmentSlot.valueOf(var2.name()), var3, var4));
            } catch (RuntimeException var7) {
               var5.completeExceptionally(var7);
            }
         });
         return var5;
      } else {
         return this.a(new IllegalArgumentException(alq));
      }
   }

   @Override
   public CompletableFuture<Boolean> d(NPC var1, String var2) {
      if (var1 == null) {
         return this.a(new IllegalArgumentException(alr));
      } else {
         CompletableFuture var3 = new CompletableFuture();
         this.c(var1, () -> {
            try {
               if (var2 != null && !var2.trim().isEmpty()) {
                  var3.complete(this.alh.f(var1, var2));
               } else {
                  this.alh.n(var1);
                  var3.complete(Boolean.TRUE);
               }
            } catch (RuntimeException var5) {
               var3.completeExceptionally(var5);
            }
         });
         return var3;
      }
   }

   @Override
   public void d(UUID var1, NPC var2, String var3, String var4) {
      this.b(var1, var2, var3);
      this.alg.b(var1, var2, var3, var4);
   }

   @Override
   public CompletableFuture<Boolean> e(NPC var1, String var2) {
      if (var1 != null && var2 != null && var2.matches(alj)) {
         CompletableFuture var3 = new CompletableFuture();
         this.c(var1, () -> var3.complete(this.alf.h(var1, var2)));
         return var3;
      } else {
         return this.a(new IllegalArgumentException(als));
      }
   }

   private <T> CompletableFuture<T> a(Throwable var1) {
      CompletableFuture var2 = new CompletableFuture();
      var2.completeExceptionally(var1);
      return var2;
   }

   private void b(UUID var1, NPC var2, String var3) {
      if (var1 == null || var2 == null || var3 == null || !this.alg.bc(var3)) {
         throw new IllegalArgumentException(alt);
      }
   }

   private void c(NPC var1, Runnable var2) {
      Entity var3 = var1.jw();
      if (var3 == null) {
         NexusCoreAPI.in().i(var2);
      } else {
         NexusCoreAPI.in().b(var3, var2);
      }
   }
}
