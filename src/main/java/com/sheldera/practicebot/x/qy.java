package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.generator.WorldInfo;

final class qy {
   private static final long cJM = 30000L;
   private final PracticeBotPlugin cJN;
   private final Map<String, qA> cJO = new ConcurrentHashMap<>();

   qy(PracticeBotPlugin var1) {
      this.cJN = var1;
   }

   boolean f(CommandSender var1, String[] var2) {
      if (var2.length > 3) {
         return this.ab(var1);
      } else {
         boolean var3 = false;
         String var4 = null;

         for (int var5 = 1; var5 < var2.length; var5++) {
            if (var2[var5].equalsIgnoreCase("confirm")) {
               var3 = true;
            } else {
               if (var4 != null) {
                  return this.ab(var1);
               }

               var4 = var2[var5];
            }
         }

         World var9 = var4 == null ? null : this.dl(var4);
         if (var4 != null && var9 == null) {
            var1.sendMessage(nY.d("cleanup-admin.world-not-found", "{world}", var4));
            return true;
         } else {
            String var6 = var9 == null ? "*" : var9.getUID().toString();
            String var7 = this.aa(var1);
            if (!var3) {
               this.a(
                  var1,
                  var9,
                  false,
                  var5x -> {
                     if (var5x.Hb() > 0) {
                        this.cJO.put(var7, new qA(var6, System.currentTimeMillis() + 30000L));
                     } else {
                        this.cJO.remove(var7);
                     }

                     var1.sendMessage(
                        nY.d("cleanup-admin.scan", "{scope}", this.h(var9), "{npcs}", String.valueOf(var5x.Hc()), "{nameplates}", String.valueOf(var5x.Hd()))
                     );
                     if (var5x.Hb() > 0) {
                        var1.sendMessage(
                           nY.d(
                              "cleanup-admin.confirm",
                              "{command}",
                              var9 == null ? "/pbadmin cleanup confirm" : "/pbadmin cleanup " + var9.getName() + " confirm"
                           )
                        );
                     }
                  }
               );
               return true;
            } else {
               qA var8 = this.cJO.remove(var7);
               if (var8 != null && var8.Fp() >= System.currentTimeMillis() && var8.He().equals(var6)) {
                  this.a(
                     var1,
                     var9,
                     true,
                     var3x -> var1.sendMessage(
                        nY.d("cleanup-admin.cleaned", "{scope}", this.h(var9), "{npcs}", String.valueOf(var3x.Hc()), "{nameplates}", String.valueOf(var3x.Hd()))
                     )
                  );
                  return true;
               } else {
                  var1.sendMessage(nY.cK("cleanup-admin.expired"));
                  return true;
               }
            }
         }
      }
   }

   List<String> h(String[] var1) {
      if (var1.length == 2) {
         ArrayList var2 = new ArrayList<>(List.of("confirm"));
         Bukkit.getWorlds().stream().map(WorldInfo::getName).forEach(var2::add);
         return this.a(var2, var1[1]);
      } else {
         return var1.length == 3 && !var1[1].equalsIgnoreCase("confirm") ? this.a(List.of("confirm"), var1[2]) : List.of();
      }
   }

   private void a(CommandSender var1, World var2, boolean var3, Consumer<qz> var4) {
      var1.sendMessage(nY.d("cleanup-admin.started", "{mode}", var3 ? "cleanup" : "scan", "{scope}", this.h(var2)));
      int var5 = var3 ? this.cJN.BE().e(var2) : this.cJN.BE().d(var2).size();
      this.cJN.BD().m(() -> {
         ArrayList var6 = new ArrayList();

         for (World var9 : var2 == null ? Bukkit.getWorlds() : List.of(var2)) {
            Collections.addAll(var6, var9.getLoadedChunks());
         }

         if (var6.isEmpty()) {
            this.a(var1, var4, new qz(var5, 0));
         } else {
            AtomicInteger var16 = new AtomicInteger(var6.size());
            AtomicInteger var17 = new AtomicInteger();
            AtomicBoolean var10 = new AtomicBoolean();
            Runnable var11 = () -> {
               if (var10.compareAndSet(false, true)) {
                  this.a(var1, var4, new qz(var5, var17.get()));
               }
            };
            this.cJN.BD().c(var11, 100L);

            for (Chunk var13 : var6) {
               World var14 = var13.getWorld();
               Location var15 = new Location(var14, (var13.getX() << 4) + 8, var14.getMinHeight(), (var13.getZ() << 4) + 8);
               this.cJN.BD().c(var15, () -> {
                  try {
                     for (Entity var9x : var13.getEntities()) {
                        if (this.cJN.BE().aa(var9x) && !this.cJN.BE().ab(var9x)) {
                           var17.incrementAndGet();
                           if (var3) {
                              var9x.remove();
                           }
                        }
                     }
                  } finally {
                     if (var16.decrementAndGet() == 0) {
                        var11.run();
                     }
                  }
               });
            }
         }
      });
   }

   private void a(CommandSender var1, Consumer<qz> var2, qz var3) {
      if (var1 instanceof Player var4) {
         this.cJN.BD().c(var4, () -> var2.accept(var3));
      } else {
         var2.accept(var3);
      }
   }

   private World dl(String var1) {
      World var2 = Bukkit.getWorld(var1);
      return var2 != null ? var2 : Bukkit.getWorlds().stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }

   private String h(World var1) {
      return var1 == null ? "all loaded worlds" : var1.getName();
   }

   private String aa(CommandSender var1) {
      return var1 instanceof Player var2 ? var2.getUniqueId().toString() : "console:" + var1.getName().toLowerCase(Locale.ROOT);
   }

   private List<String> a(List<String> var1, String var2) {
      String var3 = var2 == null ? "" : var2.toLowerCase(Locale.ROOT);
      return var1.stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var3)).toList();
   }

   private boolean ab(CommandSender var1) {
      var1.sendMessage(nY.cK("invalid-usage.cleanup-admin"));
      return true;
   }
}
