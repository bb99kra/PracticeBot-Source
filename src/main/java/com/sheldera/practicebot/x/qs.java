package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.generator.WorldInfo;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

final class qs {
   private static final int cIH = 8;
   private static final double cII = 20.0;
   private static final double cIJ = 512.0;
   private static final int cIK = 60;
   private static final int cIL = 1000000;
   private static final List<String> cIM = List.of(
      "list",
      "nearby",
      "total",
      "info",
      "debug",
      "inventory",
      "move",
      "move_here",
      "teleport",
      "stop",
      "continue",
      "freeze",
      "unfreeze",
      "heal",
      "restart",
      "kill",
      "target",
      "target_clear",
      "give_effect",
      "remove_effect",
      "despawn"
   );
   private static final Set<String> cIN = Set.of(
      "move",
      "move_here",
      "stop",
      "continue",
      "freeze",
      "unfreeze",
      "heal",
      "restart",
      "kill",
      "target",
      "target_clear",
      "give_effect",
      "remove_effect",
      "despawn"
   );
   private static final List<String> cIO = List.of("--type", "--template", "--world", "--state", "--target", "--page");
   private final PracticeBotPlugin cIP;

   qs(PracticeBotPlugin var1) {
      this.cIP = var1;
   }

   boolean f(CommandSender var1, String[] var2) {
      if (var2.length >= 2 && !var2[1].equalsIgnoreCase("help")) {
         String var3 = var2[1].toLowerCase(Locale.ROOT);

         return switch (var3) {
            case "list" -> this.g(var1, var2);
            case "nearby" -> this.h(var1, var2);
            case "total" -> this.i(var1, var2);
            case "info" -> this.j(var1, var2);
            case "debug" -> this.k(var1, var2);
            case "inventory" -> this.l(var1, var2);
            case "move" -> this.m(var1, var2);
            case "move_here" -> this.n(var1, var2);
            case "teleport" -> this.o(var1, var2);
            case "stop" -> this.p(var1, var2);
            case "continue" -> this.q(var1, var2);
            case "freeze" -> this.a(var1, var2, true);
            case "unfreeze" -> this.a(var1, var2, false);
            case "heal" -> this.r(var1, var2);
            case "restart" -> this.s(var1, var2);
            case "kill" -> this.t(var1, var2);
            case "target" -> this.u(var1, var2);
            case "target_clear" -> this.v(var1, var2);
            case "give_effect" -> this.w(var1, var2);
            case "remove_effect" -> this.x(var1, var2);
            case "despawn" -> this.y(var1, var2);
            default -> {
               this.n(var1, nY.cK("invalid-usage.bot-admin"));
               yield true;
            }
         };
      } else {
         this.y(var1);
         return true;
      }
   }

   List<String> h(String[] var1) {
      if (var1.length == 2) {
         return this.a(cIM, var1[1]);
      } else if (var1.length < 3) {
         return List.of();
      } else {
         String var2 = var1[1].toLowerCase(Locale.ROOT);
         if (var2.equals("list")) {
            return this.i(var1);
         } else if (var1.length == 3) {
            if (var2.equals("nearby")) {
               return this.a(List.of("10", "20", "50", "100"), var1[2]);
            } else {
               return this.dq(var2) ? this.f(var1[2], cIN.contains(var2)) : List.of();
            }
         } else {
            if (var2.equals("move")) {
               if (var1.length >= 4 && var1.length <= 6) {
                  return this.a(List.of("~", "~1", "~-1", "0"), var1[var1.length - 1]);
               }

               if (var1.length == 7) {
                  return this.doWorldLookup(var1[6]);
               }
            }

            if (var2.equals("target") && var1.length == 4) {
               return this.dp(var1[3]);
            } else {
               if (var2.equals("give_effect")) {
                  if (var1.length == 4) {
                     return this.g(var1[3], false);
                  }

                  if (var1.length == 5) {
                     return this.a(List.of("30", "60", "300", "infinite"), var1[4]);
                  }

                  if (var1.length == 6) {
                     return this.a(List.of("1", "2", "3"), var1[5]);
                  }
               }

               return var2.equals("remove_effect") && var1.length == 4 ? this.g(var1[3], true) : List.of();
            }
         }
      }
   }

   private List<String> i(String[] var1) {
      if (var1.length == 3) {
         ArrayList var7 = new ArrayList<>(List.of("1", "2", "3"));
         var7.addAll(cIO);
         return this.a(var7, var1[2]);
      } else {
         String var2 = var1[var1.length - 2].toLowerCase(Locale.ROOT);
         String var3 = var1[var1.length - 1];

         return switch (var2) {
            case "--type" -> this.a(List.of("normal", "crystal", "mace", "cart", "uhc"), var3);
            case "--template" -> this.a(this.cIP.BJ().Qy(), var3);
            case "--world" -> this.doWorldLookup(var3);
            case "--state" -> this.a(
               List.of("idle", "navigating", "follow", "random_walk", "pvp", "crystal_pvp", "mace", "cart", "uhc", "stopped", "frozen"), var3
            );
            case "--target" -> {
               ArrayList var6 = new ArrayList<>(List.of("none"));
               var6.addAll(Bukkit.getOnlinePlayers().stream().map(Player::getName).toList());
               yield this.a(var6, var3);
            }
            case "--page" -> this.a(List.of("1", "2", "3"), var3);
            default -> this.a(cIO, var3);
         };
      }
   }

   private boolean g(CommandSender var1, String[] var2) {
      qv var3;
      try {
         var3 = j(var2);
      } catch (IllegalArgumentException var16) {
         return this.m(
            var1,
            "&c"
               + var16.getMessage()
               + " &7Use: &6/pbadmin bot list [page] [--type value] [--template key] [--world world] [--state state] [--target player|none]"
         );
      }

      UUID var4 = null;
      if (var3.GX() != null && !var3.GX().equals("none")) {
         Player var5 = this.dm(var3.GX());
         if (var5 == null) {
            return this.m(var1, "&cTarget filter must be an online player or 'none'.");
         }

         var4 = var5.getUniqueId();
      }

      UUID var17 = var4;
      List var6 = this.GC().stream().filter(var3x -> this.a(var3x, var3, var17)).toList();
      int var7 = Math.max(1, (var6.size() + 8 - 1) / 8);
      int var8 = Math.min(var3.gB(), var7);
      int var9 = Math.min((var8 - 1) * 8, var6.size());
      int var10 = Math.min(var9 + 8, var6.size());
      ArrayList var11 = new ArrayList();
      var11.add(nY.d("bot-admin.list-header", "{page}", String.valueOf(var8), "{pages}", String.valueOf(var7), "{total}", String.valueOf(var6.size())));
      if (var6.isEmpty()) {
         var11.add(nY.cL("bot-admin.none"));
      } else {
         for (ud var13 : var6.subList(var9, var10)) {
            String var14 = this.cIP.BE().y(var13);
            nM var15 = var13.ah(nM.class);
            var11.add(
               nY.e(
                  "bot-admin.list-entry",
                  "{bot}",
                  this.al(var13),
                  "{type}",
                  var15 == null ? "UNKNOWN" : var15.tp().name(),
                  "{template}",
                  var14 == null ? "-" : var14
               )
            );
         }
      }

      this.a(var1, var11);
      return true;
   }

   private boolean a(ud var1, qv var2, UUID var3) {
      nM var4 = var1.ah(nM.class);
      if (var2.GW() == null || var4 != null && var4.tp() == var2.GW()) {
         String var5 = this.cIP.BE().y(var1);
         if (var2.GF() == null || var5 != null && var5.equalsIgnoreCase(var2.GF())) {
            if (var2.GV() != null) {
               UUID var6 = this.cIP.BE().i(var1);
               World var7 = var6 == null ? null : Bukkit.getWorld(var6);
               if (var7 == null || !var7.getName().equalsIgnoreCase(var2.GV())) {
                  return false;
               }
            }

            if (var2.GE() != null && !this.a(var4, var1).equalsIgnoreCase(var2.GE())) {
               return false;
            } else if (var2.GX() != null) {
               UUID var8 = var4 == null ? null : var4.tG();
               return var2.GX().equals("none") ? var8 == null : var3 != null && var3.equals(var8);
            } else {
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean h(CommandSender var1, String[] var2) {
      if (var1 instanceof Player var3) {
         if (var2.length > 3) {
            return this.m(var1, "&eUsage: &6/pbadmin bot nearby [radius]");
         } else {
            Double var4 = var2.length == 3 ? this.du(var2[2]) : 20.0;
            if (var4 != null && !(var4 <= 0.0) && !(var4 > 512.0)) {
               Location var5 = var3.getLocation().clone();
               List var6 = this.GC();
               if (var6.isEmpty()) {
                  this.n(var1, nY.d("bot-admin.nearby-none", "{radius}", this.ah(var4)));
                  return true;
               } else {
                  List var7 = Collections.synchronizedList(new ArrayList());
                  AtomicInteger var8 = new AtomicInteger(var6.size());

                  for (ud var10 : var6) {
                     Player var11 = this.ak(var10);
                     if (var11 == null) {
                        this.a(var1, var4.doubleValue(), var7, var8);
                     } else {
                        Runnable var12 = () -> this.a(var1, var4.doubleValue(), var7, var8);
                        this.cIP.BD().b(var11, () -> {
                           try {
                              if (this.h(var10, var11) && var11.getWorld().getUID().equals(var5.getWorld().getUID())) {
                                 double var7x = var11.getLocation().distanceSquared(var5);
                                 if (var7x <= var4 * var4) {
                                    var7.add(new qx(var10.mY(), this.al(var10), Math.sqrt(var7x)));
                                 }
                              }
                           } finally {
                              var12.run();
                           }
                        }, var12);
                     }
                  }

                  return true;
               }
            } else {
               return this.m(var1, "&cRadius must be between 0 and 512 blocks.");
            }
         }
      } else {
         return this.z(var1);
      }
   }

   private void a(CommandSender var1, double var2, List<qx> var4, AtomicInteger var5) {
      if (var5.decrementAndGet() == 0) {
         List var6;
         synchronized (var4) {
            var6 = var4.stream().sorted(Comparator.comparingDouble(qx::cZ)).toList();
         }

         ArrayList var7 = new ArrayList();
         var7.add(nY.d("bot-admin.nearby-header", "{radius}", this.ah(var2), "{count}", String.valueOf(var6.size())));
         if (var6.isEmpty()) {
            var7.add(nY.cL("bot-admin.none"));
         } else {
            for (qx var9 : var6) {
               var7.add(nY.e("bot-admin.nearby-entry", "{bot}", var9.GD(), "{distance}", this.ah(var9.cZ())));
            }
         }

         this.a(var1, var7);
      }
   }

   private boolean i(CommandSender var1, String[] var2) {
      if (var2.length != 2) {
         return this.m(var1, "&eUsage: &6/pbadmin bot total");
      } else {
         this.n(var1, nY.d("bot-admin.total", "{count}", String.valueOf(this.cIP.BE().Cp().size())));
         return true;
      }
   }

   private boolean j(CommandSender var1, String[] var2) {
      ud var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot info <id>");
      if (var3 == null) {
         return true;
      } else {
         Player var4 = this.a(var1, var3);
         if (var4 == null) {
            return true;
         } else {
            this.cIP
               .BD()
               .b(
                  var4,
                  () -> {
                     if (!this.h(var3, var4)) {
                        this.c(var1, var3.mY());
                     } else {
                        nM var4x = var3.ah(nM.class);
                        Location var5 = var4.getLocation();
                        AttributeInstance var6 = var4.getAttribute(Attribute.MAX_HEALTH);
                        qu var7 = new qu(
                           this.al(var3),
                           var4x == null ? "UNKNOWN" : var4x.tp().name(),
                           this.cIP.BE().y(var3),
                           var4x == null ? null : var4x.tE(),
                           var4x == null ? null : var4x.tG(),
                           var4.getHealth(),
                           var6 == null ? var4.getMaxHealth() : var6.getValue(),
                           var5.getWorld().getName(),
                           var5.getX(),
                           var5.getY(),
                           var5.getZ(),
                           this.a(var4x, var3),
                           var4x != null && var4x.uc()
                        );
                        this.a(var1, var7);
                     }
                  },
                  () -> this.c(var1, var3.mY())
               );
            return true;
         }
      }
   }

   private void a(CommandSender var1, qu var2) {
      ArrayList var3 = new ArrayList();
      var3.add(nY.d("bot-admin.info-header", "{bot}", var2.GD()));
      var3.add(nY.e("bot-admin.info-type", "{type}", var2.fX(), "{template}", this.dk(var2.GF())));
      var3.add(nY.e("bot-admin.info-owner", "{owner}", this.ai(var2.GT()), "{target}", this.ai(var2.GI())));
      var3.add(nY.e("bot-admin.info-health", "{health}", this.ah(var2.En()), "{max}", this.ah(var2.GU())));
      var3.add(nY.e("bot-admin.info-location", "{world}", var2.GV(), "{x}", this.ah(var2.x()), "{y}", this.ah(var2.y()), "{z}", this.ah(var2.z())));
      var3.add(nY.e("bot-admin.info-state", "{state}", var2.GE(), "{frozen}", var2.frozen() ? "yes" : "no"));
      this.a(var1, var3);
   }

   private boolean k(CommandSender var1, String[] var2) {
      ud var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot debug <id>");
      if (var3 == null) {
         return true;
      } else {
         Player var4 = this.a(var1, var3);
         if (var4 == null) {
            return true;
         } else {
            this.cIP
               .BD()
               .b(
                  var4,
                  () -> {
                     if (!this.h(var3, var4)) {
                        this.c(var1, var3.mY());
                     } else {
                        nM var4x = var3.ah(nM.class);
                        if (var4x == null) {
                           this.c(var1, var3.mY());
                        } else {
                           long var5 = System.currentTimeMillis();
                           Location var7 = var4.getLocation().clone();
                           qt var8 = new qt(
                              this.al(var3),
                              this.a(var4x, var3),
                              var4x.tp().name(),
                              this.cIP.BE().y(var3),
                              var3.NX().isNavigating(),
                              var4x.ud(),
                              var4x.uc(),
                              var4x.tG(),
                              var7,
                              var4.isOnGround(),
                              var4.isInWater(),
                              var4.isSwimming(),
                              var4.isGliding(),
                              var4.getVelocity().length(),
                              var4x.cdG,
                              var4x.an(var5),
                              var4x.ceg,
                              var4x.wH(),
                              var4x.cfn,
                              Math.max(0L, var5 - var4x.cdA),
                              var4x.ag(var5)
                           );
                           Player var9 = var8.GI() == null ? null : Bukkit.getPlayer(var8.GI());
                           if (var9 == null) {
                              this.a(var1, var8, "-");
                           } else {
                              this.cIP
                                 .BD()
                                 .b(
                                    var9,
                                    () -> {
                                       Location var5x = var9.getLocation();
                                       String var6 = var5x.getWorld().getUID().equals(var7.getWorld().getUID())
                                          ? this.ah(Math.sqrt(var5x.distanceSquared(var7)))
                                          : "different world";
                                       this.a(var1, var8, var9.getName() + " / " + var6 + " blocks");
                                    },
                                    () -> this.a(var1, var8, var9.getName() + " / unavailable")
                                 );
                           }
                        }
                     }
                  },
                  () -> this.c(var1, var3.mY())
               );
            return true;
         }
      }
   }

   private void a(CommandSender var1, qt var2, String var3) {
      ArrayList var4 = new ArrayList();
      var4.add(nY.d("bot-admin.debug-header", "{bot}", var2.GD()));
      var4.add(nY.e("bot-admin.debug-mode", "{type}", var2.fX(), "{template}", this.dk(var2.GF()), "{state}", var2.GE()));
      var4.add(nY.e("bot-admin.debug-control", "{navigating}", this.F(var2.GG()), "{stopped}", this.F(var2.GH()), "{frozen}", this.F(var2.frozen())));
      var4.add(nY.e("bot-admin.debug-target", "{target}", var3));
      var4.add(
         nY.e(
            "bot-admin.debug-physics",
            "{ground}",
            this.F(var2.Ga()),
            "{water}",
            this.F(var2.GJ()),
            "{swimming}",
            this.F(var2.GK()),
            "{gliding}",
            this.F(var2.GL()),
            "{speed}",
            this.ah(var2.GM())
         )
      );
      var4.add(
         nY.e(
            "bot-admin.debug-combat",
            "{blocking}",
            this.F(var2.GN()),
            "{knockback}",
            this.F(var2.GO()),
            "{crit}",
            this.F(var2.GP()),
            "{consumable}",
            this.F(var2.GQ())
         )
      );
      var4.add(
         nY.e(
            "bot-admin.debug-timing",
            "{attack_ms}",
            String.valueOf(var2.GS()),
            "{warmup}",
            String.valueOf(var2.warmupTicks()),
            "{stuck}",
            String.valueOf(var2.GR())
         )
      );
      this.a(var1, var4);
   }

   private boolean l(CommandSender var1, String[] var2) {
      if (var1 instanceof Player var3) {
         ud var4 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot inventory <id>");
         if (var4 == null) {
            return true;
         } else {
            Player var5 = this.a(var1, var4);
            if (var5 == null) {
               return true;
            } else {
               this.cIP
                  .BD()
                  .b(
                     var5,
                     () -> {
                        if (!this.h(var4, var5)) {
                           this.c(var1, var4.mY());
                        } else {
                           qw var5x = new qw(
                              var4.mY(),
                              this.cIP.BE().k(var4),
                              this.d(var5.getInventory().getStorageContents()),
                              this.d(var5.getInventory().getArmorContents()),
                              this.x(var5.getInventory().getItemInOffHand())
                           );
                           this.cIP.BD().c(var3, () -> this.a(var3, var5x));
                        }
                     },
                     () -> this.c(var1, var4.mY())
                  );
               return true;
            }
         }
      } else {
         return this.z(var1);
      }
   }

   private void a(Player var1, qw var2) {
      if (var1.isOnline()) {
         String var3 = wc.K(var2.name());
         String var4 = wc.cO("&8Bot Inventory: &f#" + var2.id() + " " + var3);
         Inventory var5 = Bukkit.createInventory(new tj(var2.id()), 54, var4);
         ItemStack[] var6 = var2.GY();

         for (int var7 = 0; var7 < Math.min(36, var6.length); var7++) {
            var5.setItem(var7, this.x(var6[var7]));
         }

         ItemStack var10 = this.b(Material.GRAY_STAINED_GLASS_PANE, "&8Armor / Offhand");

         for (int var8 = 36; var8 < 45; var8++) {
            var5.setItem(var8, var10.clone());
         }

         ItemStack[] var11 = var2.GZ();

         for (int var9 = 0; var9 < Math.min(4, var11.length); var9++) {
            var5.setItem(45 + var9, this.x(var11[var9]));
         }

         var5.setItem(50, this.x(var2.Ha()));
         var5.setItem(53, this.b(Material.PAPER, "&aRead-only inventory snapshot"));
         var1.openInventory(var5);
      }
   }

   private boolean m(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, -1, "&eUsage: &6/pbadmin bot move <id|*> <x> <y> <z> [world]", true);
      if (var3 == null) {
         return true;
      } else if (var2.length != 6 && var2.length != 7) {
         return this.m(var1, "&eUsage: &6/pbadmin bot move <id|*> <x> <y> <z> [world]");
      } else {
         World var4 = var2.length == 7 ? this.dl(var2[6]) : null;
         if (var2.length == 7 && var4 == null) {
            this.n(var1, nY.d("bot-admin.world-not-found", "{world}", var2[6]));
            return true;
         } else {
            for (ud var6 : var3) {
               Player var7 = this.a(var1, var6);
               if (var7 != null) {
                  this.cIP.BD().b(var7, () -> {
                     if (!this.h(var6, var7)) {
                        this.c(var1, var6.mY());
                     } else {
                        Location var6x = var7.getLocation();
                        Double var7x = i(var2[3], var6x.getX());
                        Double var8 = i(var2[4], var6x.getY());
                        Double var9 = i(var2[5], var6x.getZ());
                        if (var7x != null && var8 != null && var9 != null) {
                           World var10 = var4 == null ? var6x.getWorld() : var4;
                           Location var11 = new Location(var10, var7x, var8, var9, var6x.getYaw(), var6x.getPitch());
                           this.a(var1, var6, var7, var11);
                        } else {
                           this.m(var1, "&cCoordinates must be finite numbers or relative values such as ~ or ~2.5.");
                        }
                     }
                  }, () -> this.c(var1, var6.mY()));
               }
            }

            return true;
         }
      }
   }

   private boolean n(CommandSender var1, String[] var2) {
      if (var1 instanceof Player var3) {
         List var4 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot move_here <id|*>", true);
         if (var4 == null) {
            return true;
         } else {
            Location var5 = var3.getLocation().clone();

            for (ud var7 : var4) {
               Player var8 = this.a(var1, var7);
               if (var8 != null) {
                  this.cIP.BD().b(var8, () -> this.a(var1, var7, var8, var5.clone()), () -> this.c(var1, var7.mY()));
               }
            }

            return true;
         }
      } else {
         return this.z(var1);
      }
   }

   private void a(CommandSender var1, ud var2, Player var3, Location var4) {
      if (!this.h(var2, var3)) {
         this.c(var1, var2.mY());
      } else {
         var2.NX().cancelNavigation();
         var3.setVelocity(new Vector());
         var3.setFallDistance(0.0F);
         nM var5 = var2.ah(nM.class);
         Location var6 = var5 != null && var5.uc() ? var5.wV() : null;
         if (var5 != null && var5.uc()) {
            var5.y(var4);
         }

         var3.teleportAsync(var4)
            .whenComplete(
               (var7, var8) -> {
                  if (var8 == null && Boolean.TRUE.equals(var7)) {
                     this.n(
                        var1,
                        nY.d(
                           "bot-admin.moved",
                           "{bot}",
                           this.al(var2),
                           "{world}",
                           var4.getWorld().getName(),
                           "{x}",
                           this.ah(var4.getX()),
                           "{y}",
                           this.ah(var4.getY()),
                           "{z}",
                           this.ah(var4.getZ())
                        )
                     );
                  } else {
                     if (var5 != null && var5.uc()) {
                        this.cIP.BD().c(var3, () -> {
                           if (var6 == null) {
                              var5.wW();
                           } else {
                              var5.y(var6);
                           }
                        });
                     }

                     this.n(var1, nY.d("bot-admin.teleport-failed", "{bot}", this.al(var2)));
                  }
               }
            );
      }
   }

   private boolean o(CommandSender var1, String[] var2) {
      if (var1 instanceof Player var3) {
         ud var4 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot teleport <id>");
         if (var4 == null) {
            return true;
         } else {
            Player var5 = this.a(var1, var4);
            if (var5 == null) {
               return true;
            } else {
               float var6 = var3.getLocation().getYaw();
               float var7 = var3.getLocation().getPitch();
               this.cIP.BD().b(var5, () -> {
                  if (!this.h(var4, var5)) {
                     this.c(var1, var4.mY());
                  } else {
                     Location var7x = var5.getLocation().clone();
                     var7x.setYaw(var6);
                     var7x.setPitch(var7);
                     this.cIP.BD().c(var3, () -> var3.teleportAsync(var7x).whenComplete((var3xxx, var4xxx) -> {
                        if (var4xxx == null && Boolean.TRUE.equals(var3xxx)) {
                           this.n(var1, nY.d("bot-admin.teleported", "{bot}", this.al(var4)));
                        } else {
                           this.n(var1, nY.d("bot-admin.teleport-failed", "{bot}", this.al(var4)));
                        }
                     }));
                  }
               }, () -> this.c(var1, var4.mY()));
               return true;
            }
         }
      } else {
         return this.z(var1);
      }
   }

   private boolean p(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot stop <id|*>", true);
      if (var3 == null) {
         return true;
      } else {
         for (ud var5 : var3) {
            this.a(var1, var5, var3x -> {
               nM var4 = var5.ah(nM.class);
               if (var4 == null) {
                  this.c(var1, var5.mY());
               } else {
                  var4.bj(true);
                  this.cIP.BF().e(var5, var3x, var4);
                  this.n(var1, nY.d("bot-admin.stopped", "{bot}", this.al(var5), "{id}", String.valueOf(var5.mY())));
               }
            });
         }

         return true;
      }
   }

   private boolean q(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot continue <id|*>", true);
      if (var3 == null) {
         return true;
      } else {
         for (ud var5 : var3) {
            this.a(var1, var5, var3x -> {
               nM var4 = var5.ah(nM.class);
               if (var4 == null) {
                  this.c(var1, var5.mY());
               } else {
                  var4.bj(false);
                  this.cIP.BE().b(var5, var4);
                  this.cIP.BF().ag(var5);
                  this.n(var1, nY.d("bot-admin.continued", "{bot}", this.al(var5)));
               }
            });
         }

         return true;
      }
   }

   private boolean a(CommandSender var1, String[] var2, boolean var3) {
      List var4 = this.a(var1, var2, 3, var3 ? "&eUsage: &6/pbadmin bot freeze <id|*>" : "&eUsage: &6/pbadmin bot unfreeze <id|*>", true);
      if (var4 == null) {
         return true;
      } else {
         for (ud var6 : var4) {
            this.a(var1, var6, var4x -> {
               nM var5 = var6.ah(nM.class);
               if (var5 == null) {
                  this.c(var1, var6.mY());
               } else {
                  var5.bi(var3);
                  if (var3) {
                     var5.y(var4x.getLocation());
                     this.cIP.BF().e(var6, var4x, var5);
                     var4x.setGravity(false);
                     var4x.setVelocity(new Vector());
                  } else {
                     var4x.setGravity(true);
                     this.cIP.BE().b(var6, var5);
                  }

                  this.n(var1, nY.d(var3 ? "bot-admin.frozen" : "bot-admin.unfrozen", "{bot}", this.al(var6)));
               }
            });
         }

         return true;
      }
   }

   private boolean r(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot heal <id|*>", true);
      if (var3 == null) {
         return true;
      } else {
         for (ud var5 : var3) {
            this.a(var1, var5, var3x -> {
               AttributeInstance var4 = var3x.getAttribute(Attribute.MAX_HEALTH);
               var3x.setHealth(var4 == null ? var3x.getMaxHealth() : var4.getValue());
               var3x.setFireTicks(0);
               this.n(var1, nY.d("bot-admin.healed", "{bot}", this.al(var5)));
            });
         }

         return true;
      }
   }

   private boolean s(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot restart <id|*>", true);
      if (var3 == null) {
         return true;
      } else {
         for (ud var5 : var3) {
            this.a(var1, var5, var3x -> {
               if (this.cIP.BE().j(var5)) {
                  this.n(var1, nY.d("bot-admin.restarted", "{bot}", this.al(var5)));
               } else {
                  this.c(var1, var5.mY());
               }
            });
         }

         return true;
      }
   }

   private boolean t(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot kill <id|*>", true);
      if (var3 == null) {
         return true;
      } else {
         for (ud var5 : var3) {
            this.a(var1, var5, var3x -> {
               String var4 = this.al(var5);
               var3x.setHealth(0.0);
               this.n(var1, nY.d("bot-admin.killed", "{bot}", var4));
            });
         }

         return true;
      }
   }

   private boolean u(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 4, "&eUsage: &6/pbadmin bot target <id|*> <player>", true);
      if (var3 == null) {
         return true;
      } else {
         Player var4 = this.dm(var2[3]);
         if (var4 == null) {
            this.n(var1, nY.d("bot-admin.player-not-found", "{player}", var2[3]));
            return true;
         } else {
            for (ud var6 : var3) {
               Player var7 = this.a(var1, var6);
               if (var7 != null) {
                  if (var7.getUniqueId().equals(var4.getUniqueId())) {
                     this.m(var1, "&c" + this.al(var6) + " cannot target itself.");
                  } else {
                     boolean var8 = this.cIP.BE().a(var6, var4.getUniqueId(), PracticeBotTargetChangeCause.API);
                     if (var8) {
                        this.n(var1, nY.d("bot-admin.target-set", "{bot}", this.al(var6), "{target}", var4.getName()));
                     } else {
                        this.c(var1, var6.mY());
                     }
                  }
               }
            }

            return true;
         }
      }
   }

   private boolean v(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot target_clear <id|*>", true);
      if (var3 == null) {
         return true;
      } else {
         for (ud var5 : var3) {
            if (this.cIP.BE().a(var5, null, PracticeBotTargetChangeCause.API)) {
               this.n(var1, nY.d("bot-admin.target-cleared", "{bot}", this.al(var5)));
            } else {
               this.c(var1, var5.mY());
            }
         }

         return true;
      }
   }

   private boolean w(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, -1, "&eUsage: &6/pbadmin bot give_effect <id|*> <effect> [seconds|infinite] [level]", true);
      if (var3 == null) {
         return true;
      } else if (var2.length >= 4 && var2.length <= 6) {
         PotionEffectType var4 = this.dn(var2[3]);
         if (var4 == null) {
            this.n(var1, nY.d("bot-admin.effect-not-found", "{effect}", var2[3]));
            return true;
         } else {
            Integer var5 = var2.length >= 5 ? dv(var2[4]) : 1200;
            Integer var6 = var2.length >= 6 ? dt(var2[5]) : 1;
            if (var5 != null && var6 != null && var6 <= 256) {
               for (ud var8 : var3) {
                  this.a(var1, var8, var6x -> {
                     var6x.addPotionEffect(new PotionEffect(var4, var5, var6 - 1, false, true, true), true);
                     this.n(var1, nY.d("bot-admin.effect-given", "{bot}", this.al(var8), "{effect}", this.e(var4), "{level}", String.valueOf(var6)));
                  });
               }

               return true;
            } else {
               return this.m(var1, "&cUse a duration of 1-1000000 seconds (or infinite) and a level of 1-256.");
            }
         }
      } else {
         return this.m(var1, "&eUsage: &6/pbadmin bot give_effect <id|*> <effect> [seconds|infinite] [level]");
      }
   }

   private boolean x(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 4, "&eUsage: &6/pbadmin bot remove_effect <id|*> <effect|all>", true);
      if (var3 == null) {
         return true;
      } else {
         boolean var4 = var2[3].equalsIgnoreCase("all");
         PotionEffectType var5 = var4 ? null : this.dn(var2[3]);
         if (!var4 && var5 == null) {
            this.n(var1, nY.d("bot-admin.effect-not-found", "{effect}", var2[3]));
            return true;
         } else {
            for (ud var7 : var3) {
               this.a(var1, var7, var5x -> {
                  if (var4) {
                     List var6 = List.copyOf(var5x.getActivePotionEffects());
                     var6.forEach(var1xx -> var5x.removePotionEffect(var1xx.getType()));
                  } else {
                     var5x.removePotionEffect(var5);
                  }

                  this.n(var1, nY.d("bot-admin.effect-removed", "{bot}", this.al(var7), "{effect}", var4 ? "all" : this.e(var5)));
               });
            }

            return true;
         }
      }
   }

   private boolean y(CommandSender var1, String[] var2) {
      List var3 = this.a(var1, var2, 3, "&eUsage: &6/pbadmin bot despawn <id|*>", true);
      if (var3 == null) {
         return true;
      } else {
         for (ud var5 : var3) {
            String var6 = this.al(var5);
            if (this.cIP.BE().a(var5, oi.MANUAL)) {
               this.n(var1, nY.d("bot-admin.despawned", "{bot}", var6));
            } else {
               this.c(var1, var5.mY());
            }
         }

         return true;
      }
   }

   private void a(CommandSender var1, ud var2, Consumer<Player> var3) {
      Player var4 = this.a(var1, var2);
      if (var4 != null) {
         this.cIP.BD().b(var4, () -> {
            if (!this.h(var2, var4)) {
               this.c(var1, var2.mY());
            } else {
               var3.accept(var4);
            }
         }, () -> this.c(var1, var2.mY()));
      }
   }

   private ud a(CommandSender var1, String[] var2, int var3, String var4) {
      if ((var3 < 0 || var2.length == var3) && var2.length >= 3) {
         Integer var5 = ds(var2[2]);
         if (var5 == null) {
            this.m(var1, "&cBot ID must be a whole number. Use &6/pbadmin bot list&c.");
            return null;
         } else {
            ud var6 = this.cIP.BE().cm(var5);
            if (var6 == null) {
               this.c(var1, var5);
               return null;
            } else {
               return var6;
            }
         }
      } else {
         this.m(var1, var4);
         return null;
      }
   }

   private List<ud> a(CommandSender var1, String[] var2, int var3, String var4, boolean var5) {
      if ((var3 < 0 || var2.length == var3) && var2.length >= 3) {
         if (!var2[2].equals("*")) {
            Integer var8 = ds(var2[2]);
            if (var8 == null) {
               this.m(var1, "&cBot ID must be a whole number or * for all supported actions. Use &6/pbadmin bot list&c.");
               return null;
            } else {
               ud var7 = this.cIP.BE().cm(var8);
               if (var7 == null) {
                  this.c(var1, var8);
                  return null;
               } else {
                  return List.of(var7);
               }
            }
         } else if (!var5) {
            this.m(var1, var4);
            return null;
         } else {
            List var6 = this.GC();
            if (var6.isEmpty()) {
               this.n(var1, nY.cK("bot-admin.none"));
            }

            return var6;
         }
      } else {
         this.m(var1, var4);
         return null;
      }
   }

   private Player a(CommandSender var1, ud var2) {
      Player var3 = this.ak(var2);
      if (var3 == null) {
         this.c(var1, var2.mY());
      }

      return var3;
   }

   private Player ak(ud var1) {
      return var1 != null && var1.nv() && var1.jw() instanceof Player var2 ? var2 : null;
   }

   private boolean h(ud var1, Player var2) {
      return var1 != null && var2 != null && var2.isValid() && var1.nv() && var1.jw() == var2 && this.cIP.BE().h(var1);
   }

   private void y(CommandSender var1) {
      ArrayList var2 = new ArrayList();
      var2.add(nY.cK("bot-admin.help-header"));
      var2.addAll(nY.cM("bot-admin.help-lines"));
      this.a(var1, var2);
   }

   private boolean m(CommandSender var1, String var2) {
      this.n(var1, wc.cO(nY.Ax() + var2));
      return true;
   }

   private boolean z(CommandSender var1) {
      this.n(var1, nY.cL("player-only"));
      return true;
   }

   private void c(CommandSender var1, int var2) {
      this.n(var1, nY.d("bot-admin.not-found", "{id}", String.valueOf(var2)));
   }

   private void n(CommandSender var1, String var2) {
      this.a(var1, List.of(var2));
   }

   private void a(CommandSender var1, List<String> var2) {
      Runnable var3 = () -> var2.forEach(var1::sendMessage);
      if (var1 instanceof Player var4) {
         this.cIP.BD().c(var4, var3);
      } else {
         var3.run();
      }
   }

   private List<ud> GC() {
      return this.cIP.BE().Cp().stream().sorted(Comparator.comparingInt(ud::mY)).toList();
   }

   private String al(ud var1) {
      return "#" + var1.mY() + " (" + this.cIP.BE().k(var1) + ")";
   }

   private String a(nM var1, ud var2) {
      if (var1 == null) {
         return "UNKNOWN";
      } else if (var1.uc()) {
         return "FROZEN";
      } else if (var1.ud()) {
         return "STOPPED";
      } else if (var1.us()) {
         return "MACE";
      } else if (var1.ut()) {
         return "CART";
      } else if (var1.uu()) {
         return "UHC";
      } else if (var1.wP()) {
         return "CRYSTAL_PVP";
      } else if (var1.tO()) {
         return "PVP";
      } else if (var2.NX().isNavigating()) {
         return "NAVIGATING";
      } else if (var1.tX()) {
         return "FOLLOW";
      } else {
         return var1.tY() ? "RANDOM_WALK" : "IDLE";
      }
   }

   private String ai(UUID var1) {
      if (var1 == null) {
         return "-";
      } else {
         Player var2 = Bukkit.getPlayer(var1);
         return var2 == null ? var1.toString() : var2.getName();
      }
   }

   private String dk(String var1) {
      return var1 != null && !var1.isBlank() ? var1 : "-";
   }

   private World dl(String var1) {
      World var2 = Bukkit.getWorld(var1);
      return var2 != null ? var2 : Bukkit.getWorlds().stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }

   private Player dm(String var1) {
      Player var2 = Bukkit.getPlayerExact(var1);
      return var2 != null ? var2 : Bukkit.getOnlinePlayers().stream().filter(var1x -> var1x.getName().equalsIgnoreCase(var1)).findFirst().orElse(null);
   }

   private PotionEffectType dn(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.toLowerCase(Locale.ROOT).replace("minecraft:", "").replace('-', '_').replace(' ', '_');
         PotionEffectType var3 = PotionEffectType.getByKey(NamespacedKey.minecraft(var2));
         return var3 != null ? var3 : PotionEffectType.getByName(var2.toUpperCase(Locale.ROOT));
      } else {
         return null;
      }
   }

   private String e(PotionEffectType var1) {
      return var1 == null ? "unknown" : var1.getKey().getKey();
   }

   private List<String> f(String var1, boolean var2) {
      ArrayList var3 = new ArrayList();
      if (var2) {
         var3.add("*");
      }

      this.GC().stream().map(this::am).forEach(var3::add);
      return this.a(var3, var1);
   }

   private String am(ud var1) {
      String var2 = wc.K(this.cIP.BE().k(var1));
      if (var2 == null || var2.isBlank()) {
         var2 = "Bot";
      }

      var2 = var2.trim().replaceAll("\\s+", "_");
      return var1.mY() + "(" + var2 + ")";
   }

   private List<String> doWorldLookup(String var1) {
      return this.a(Bukkit.getWorlds().stream().map(WorldInfo::getName).toList(), var1);
   }

   private List<String> dp(String var1) {
      return this.a(Bukkit.getOnlinePlayers().stream().map(Player::getName).toList(), var1);
   }

   private List<String> g(String var1, boolean var2) {
      ArrayList var3 = new ArrayList();
      if (var2) {
         var3.add("all");
      }

      Arrays.stream(PotionEffectType.values()).filter(Objects::nonNull).map(this::e).distinct().sorted().forEach(var3::add);
      return this.a(var3, var1);
   }

   private List<String> a(Collection<String> var1, String var2) {
      String var3 = var2 == null ? "" : var2.toLowerCase(Locale.ROOT);
      return var1.stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).startsWith(var3)).toList();
   }

   private boolean dq(String var1) {
      return !var1.equals("list") && !var1.equals("nearby") && !var1.equals("total") && !var1.equals("help");
   }

   static qv j(String[] var0) {
      int var1 = 1;
      nN var2 = null;
      String var3 = null;
      String var4 = null;
      String var5 = null;
      String var6 = null;
      boolean var7 = false;

      for (int var8 = 2; var8 < var0.length; var8++) {
         String var9 = var0[var8];
         if (!var9.startsWith("--") && !var7) {
            Integer var15 = dt(var9);
            if (var15 == null) {
               throw new IllegalArgumentException("Page must be a positive whole number.");
            }

            var1 = var15;
            var7 = true;
         } else {
            String var10 = var9.toLowerCase(Locale.ROOT);
            if (!cIO.contains(var10) || var8 + 1 >= var0.length) {
               throw new IllegalArgumentException("Unknown or incomplete list filter: " + var9);
            }

            String var11 = var0[++var8].trim();
            if (var11.isEmpty()) {
               throw new IllegalArgumentException("A list filter value cannot be empty.");
            }

            switch (var10) {
               case "--page":
                  Integer var14 = dt(var11);
                  if (var14 == null) {
                     throw new IllegalArgumentException("Page must be a positive whole number.");
                  }

                  var1 = var14;
                  break;
               case "--type":
                  var2 = dr(var11);
                  if (var2 == null) {
                     throw new IllegalArgumentException("Unknown bot type: " + var11);
                  }
                  break;
               case "--template":
                  var3 = var11.toLowerCase(Locale.ROOT);
                  break;
               case "--world":
                  var4 = var11;
                  break;
               case "--state":
                  var5 = var11.toUpperCase(Locale.ROOT);
                  break;
               case "--target":
                  var6 = var11.toLowerCase(Locale.ROOT);
                  break;
               default:
                  throw new IllegalArgumentException("Unknown list filter: " + var9);
            }
         }
      }

      return new qv(var1, var2, var3, var4, var5, var6);
   }

   private static nN dr(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.trim().toLowerCase(Locale.ROOT);

         return switch (var1) {
            case "normal" -> nN.NORMAL;
            case "crystal", "cpvp", "crystal_pvp" -> nN.CPVP;
            case "mace" -> nN.MACE;
            case "cart" -> nN.CART;
            case "uhc" -> nN.UHC;
            case "dummy" -> nN.DUMMY;
            default -> null;
         };
      }
   }

   static Integer ds(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String var1 = var0.trim();
         if (var1.startsWith("#")) {
            var1 = var1.substring(1);
         }

         int var2 = 0;

         while (var2 < var1.length() && Character.isDigit(var1.charAt(var2))) {
            var2++;
         }

         if (var2 == 0) {
            return null;
         } else {
            try {
               int var3 = Integer.parseInt(var1.substring(0, var2));
               return var3 >= 0 ? var3 : null;
            } catch (NumberFormatException var4) {
               return null;
            }
         }
      }
   }

   static Double i(String var0, double var1) {
      if (var0 != null && !var0.isBlank()) {
         try {
            double var3;
            if (var0.charAt(0) == '~') {
               var3 = var1 + (var0.length() == 1 ? 0.0 : Double.parseDouble(var0.substring(1)));
            } else {
               var3 = Double.parseDouble(var0);
            }

            return Double.isFinite(var3) ? var3 : null;
         } catch (NumberFormatException var5) {
            return null;
         }
      } else {
         return null;
      }
   }

   static Integer dt(String var0) {
      try {
         int var1 = Integer.parseInt(var0);
         return var1 > 0 ? var1 : null;
      } catch (NumberFormatException var2) {
         return null;
      }
   }

   private Double du(String var1) {
      try {
         double var2 = Double.parseDouble(var1);
         return Double.isFinite(var2) ? var2 : null;
      } catch (NumberFormatException var4) {
         return null;
      }
   }

   static Integer dv(String var0) {
      if (!var0.equalsIgnoreCase("infinite") && !var0.equalsIgnoreCase("permanent")) {
         Integer var1 = dt(var0);
         return var1 != null && var1 <= 1000000 ? var1 * 20 : null;
      } else {
         return -1;
      }
   }

   private String ah(double var1) {
      return String.format(Locale.US, "%.1f", var1);
   }

   private String F(boolean var1) {
      return var1 ? "yes" : "no";
   }

   private ItemStack[] d(ItemStack[] var1) {
      if (var1 == null) {
         return new ItemStack[0];
      } else {
         ItemStack[] var2 = new ItemStack[var1.length];

         for (int var3 = 0; var3 < var1.length; var3++) {
            var2[var3] = this.x(var1[var3]);
         }

         return var2;
      }
   }

   private ItemStack x(ItemStack var1) {
      return var1 != null && !var1.getType().isAir() ? var1.clone() : null;
   }

   private ItemStack b(Material var1, String var2) {
      ItemStack var3 = new ItemStack(var1);
      ItemMeta var4 = var3.getItemMeta();
      if (var4 != null) {
         var4.setDisplayName(wc.cO(var2));
         var3.setItemMeta(var4);
      }

      return var3;
   }
}
