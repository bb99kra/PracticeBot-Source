package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.Statistic;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class qb {
   private static final double cGv = 3.0;
   private static final double cGw = 0.65;
   private static final long cGx = 250L;
   private static final double cGy = 1.9;
   private static final double cGz = 2.25;
   private static final double cGA = 1.25;
   private static final double cGB = 0.9;
   private static final long cGC = 650L;
   private static final long cGD = 2500L;
   private static final float cGE = 0.4F;
   private static final int cGF = 0;
   private static final int cGG = 1;
   private static final int cGH = 2;
   private static final int cGI = 3;
   private static final long cGJ = 1600L;
   private static final long cGK = 400L;
   private static final long cGL = 200L;
   private static final long cGM = 2500L;
   private static final long cGN = 4000L;
   private static final long cGO = 650L;
   private static final long cGP = 120L;
   private static final long cGQ = 350L;
   private static final int cGR = 5;
   private static final float cGS = 34.0F;
   private static final float cGT = 32.0F;
   private final PracticeBotPlugin cGU;
   private final nO cGV;
   private final qq cGW;
   private final qh cGX;

   public qb(PracticeBotPlugin var1, qq var2) {
      this.cGU = var1;
      this.cGV = var1.Bs();
      this.cGW = var2;
      this.cGX = new qh(var1);
   }

   public void d(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (!nM.am(var3)) {
         this.j(var2, var4);
         var1.NX().cancelNavigation();
         this.aj(var1);
      } else {
         InventoryView var7 = var3.getOpenInventory();
         if (var7 != null && var7.getTopInventory() != null) {
            InventoryHolder var8 = var7.getTopInventory().getHolder();
            int var9 = -1;
            if (var8 instanceof tm) {
               var9 = ((tm)var8).Fq();
            } else if (var8 instanceof tl) {
               var9 = ((tl)var8).Fq();
            } else if (var8 instanceof tn) {
               var9 = ((tn)var8).Fq();
            }

            if (var9 == var1.mY()) {
               this.j(var2, var4);
               var1.NX().cancelNavigation();
               this.aj(var1);
               return;
            }
         }

         if (!nM.al(var3)) {
            this.j(var2, var4);
            var1.NX().cancelNavigation();
            this.aj(var1);
         } else if (!var2.getWorld().equals(var3.getWorld())) {
            this.j(var2, var4);
            var1.NX().cancelNavigation();
            this.aj(var1);
         } else {
            Location var29 = var2.getLocation();
            Location var30 = var3.getLocation();
            double var10 = var29.distance(var30);
            double var12 = this.m(var4);
            uf var14 = var1.NX();
            boolean var15 = qh.am(var2);
            boolean var16 = !var4.cee && this.cGX.b(var1, var2, var4, var5);
            if (!this.a(var1, var2, var3, var4, var5, var10, var15)) {
               if (var4.at(var5)) {
                  this.h(var1, var2, var3, var4, var5);
               } else if (qi.g1(var2)) {
                  if (!var4.cfc) {
                     var4.wT();
                  }

                  var4.cfc = true;
                  var4.wU();
                  if (var4.ceg) {
                     var4.z0(false);
                  }

                  var4.cdV = false;
                  var14.cancelNavigation();
                  this.aj(var1);
                  this.d(var2, var3, var4, var5, false);
                  this.a(var2, var3, var4, var5, var10, var12);
               } else {
                  var4.cfc = false;
                  boolean var17 = var4.cee;
                  double var18 = var12 - 0.3;
                  double var20 = var12 - 0.8;
                  double var22 = Math.max(var18, 3.0);
                  double var24 = var4.wz() ? this.b(var2, var3, var4, var5, var10, var18) : 0.0;

                  float var26 = switch (var4.wM()) {
                     case 0 -> this.cGV.yi();
                     case 2 -> this.cGV.yk();
                     default -> this.cGV.yj();
                  };
                  if (var4.cdG) {
                     var26 *= 0.4F;
                  }

                  var2.setSprinting(false);
                  boolean var27 = var4.wz() && var4.au(var5);
                  if (var4.cdV && var5 < var4.cdW) {
                     var14.cancelNavigation();
                     this.aj(var1);
                     this.d(var2, var3, var4, var5, false);
                     this.b(var2, var3, var4, var5, var10, var12, var15);
                  } else if (var17) {
                     var14.cancelNavigation();
                     this.aj(var1);
                     var2.setGravity(true);
                     this.a(var1, var2, var3);
                     boolean var28 = qh.am(var2);
                     if (!var27 && var4.wz() && var28 && this.a(var4, var5, var24)) {
                        var4.av(this.a(var4, var24));
                        var27 = var4.au(var5);
                     }

                     if (var27) {
                        this.cGX.a(var2, var3, var4, var14, var5, var10, this.ac(var18));
                     } else {
                        this.cGX.a(var2, var3, (double)var26, var5 - var4.cef);
                     }

                     this.b(var2, var3, var4, var5, var10, var12, false);
                  } else {
                     if (var27) {
                        if (!this.a(var2, var3, var4, var5, var10, var18, var24)) {
                           this.a(var1, var2, var3);
                           this.cGX.a(var2, var3, var4, var14, var5, var10, this.ac(var18));
                           this.b(var2, var3, var4, var5, var10, var12, var15);
                           return;
                        }

                        var4.wY();
                     }

                     if (var4.wz() && var15 && this.a(var4, var5, var24)) {
                        var4.av(this.a(var4, var24));
                        if (var4.au(var5)) {
                           this.a(var1, var2, var3);
                           this.cGX.a(var2, var3, var4, var14, var5, var10, this.ac(var18));
                           this.b(var2, var3, var4, var5, var10, var12, var15);
                           return;
                        }
                     }

                     if (this.b(var2, var3, var4, var5)) {
                        this.a(var1, var2, var3);
                        this.cGX.a(var2, var3, var4, 1.25, var10 > var18 ? 0.19 : 0.15);
                        this.b(var2, var3, var4, var5, var10, var12, var15);
                     } else {
                        if (a(var4.wJ(), var10, var22)) {
                           if (!var16) {
                              this.a(var1, var2, var3, var4, var26);
                           } else {
                              this.aj(var1);
                              this.d(var2, var3, var4, var5, false);
                           }
                        } else {
                           this.a(var1, var2, var3);
                           var14.cancelNavigation();
                           this.aj(var1);
                           if (var15 && !var4.cdG && !var4.an(var5)) {
                              if (var10 > var18) {
                                 if (var4.wu()) {
                                    this.cGX.e(var2, var3, var4, var5);
                                 } else {
                                    this.cGX.a(var2, var3, var10, var20);
                                 }
                              } else if (var4.wu()) {
                                 this.cGX.c(var2, var3, var4, var5, var10, var20);
                              } else {
                                 this.cGX.a(var2, var3, var10, var20);
                              }
                           }
                        }

                        if (this.a(var2, var3, var4, var5, var10, var12, var15)) {
                           if (var4.wx() && var15 && var10 <= var12 && !var4.ceg) {
                              var14.cancelNavigation();
                              this.aj(var1);
                           }

                           this.b(var2, var3, var4, var5, var10, var12, var15);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, long var5, double var7, boolean var9) {
      if (var4.wH()) {
         return this.a(var1, var2, var3, var4, var5, var7);
      } else if (var9 && !var4.cee && !qi.g1(var2)) {
         if (!qm.a(var4.wA(), var2.getHealth(), var2.getAbsorptionAmount(), var4.wC(), var5, var4.ceL) || var4.tU() && this.c(var2, Material.GOLDEN_APPLE) < 0) {
            if (var5 < var4.ceM) {
               return false;
            } else {
               int var10 = qm.a(var2, var4.wE(), var4.wF(), var4.wG());
               if (var4.tU()) {
                  var10 &= this.c1(var2);
               }

               if (var10 == 0) {
                  return false;
               } else {
                  this.a(var1, var2, var4, var10, var5);
                  this.b(var1, var2, var3, var4, var5, var7);
                  return true;
               }
            }
         } else {
            this.a(var1, var2, var4, var5);
            this.e(var1, var2, var3, var4, var5);
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean a(ud var1, Player var2, Player var3, nM var4, long var5, double var7) {
      return switch (var4.ceH) {
         case 1 -> {
            this.e(var1, var2, var3, var4, var5);
            yield true;
         }
         case 2 -> {
            this.b(var1, var2, var3, var4, var5, var7);
            yield true;
         }
         case 3 -> {
            this.f(var1, var2, var3, var4, var5);
            yield true;
         }
         default -> {
            this.j(var2, var4);
            yield false;
         }
      };
   }

   private void a(ud var1, Player var2, nM var3, long var4) {
      this.j(var1, var2, var3);
      var3.ceT = qm.b(var2.getFoodLevel(), var2.getSaturation());
      this.b(var2, var3, var4);
   }

   private boolean b(Player var1, nM var2, long var3) {
      try {
         var1.clearActiveItem();
      } catch (RuntimeException var7) {
      }

      if (var2.tU()) {
         int var5 = this.c(var1, Material.GOLDEN_APPLE);
         if (var5 < 0) {
            return false;
         }

         var1.getInventory().setHeldItemSlot(var5);
      } else {
         var1.getInventory().setItemInMainHand(new ItemStack(Material.GOLDEN_APPLE));
      }

      var2.ceH = 1;
      var2.ceJ = var3;
      var2.ceI = var3 + 1600L;
      var2.ceK = var3;
      var2.ceR = this.j(var1, Material.GOLDEN_APPLE);
      var2.ceS = var1.getAbsorptionAmount();
      var2.ceN = this.bl(var1);
      var2.ceO = this.bm(var1);
      var2.ceP = var3;

      try {
         var1.updateInventory();
      } catch (RuntimeException var6) {
      }

      return true;
   }

   private void e(ud var1, Player var2, Player var3, nM var4, long var5) {
      this.k(var1, var2, var4);
      this.m(var2, var3);
      var2.setSprinting(false);
      if (!this.c(var2, var4, var5)) {
         this.cGX.o(var2, var3);
      }

      if (var5 < var4.ceI) {
         if (!this.f(var2, Material.GOLDEN_APPLE) && var5 - var4.ceJ >= 120L && var5 - var4.ceK >= 160L) {
            var4.ceK = var5;
            var4.ceN = var4.ceN | this.bl(var2);
         }

         int var12 = this.bm(var2);
         if (var12 > var4.ceO) {
            var4.ceP = var5;
         }

         var4.ceO = Math.max(var4.ceO, var12);
         if (var5 - var4.ceJ >= 400L && var5 - var4.ceP >= 250L && var5 - var4.ceQ >= 200L) {
            var4.ceQ = var5;
            this.bz(var2);
         }
      } else {
         boolean var7 = this.j(var2, Material.GOLDEN_APPLE) < var4.ceR || var2.getAbsorptionAmount() > var4.ceS + 0.25;
         boolean var8 = false;
         if (!var7 && var4.ceN && this.f(var2, Material.GOLDEN_APPLE)) {
            var8 = true;

            try {
               var2.completeUsingActiveItem();
               var7 = this.j(var2, Material.GOLDEN_APPLE) < var4.ceR || var2.getAbsorptionAmount() > var4.ceS + 0.25;
            } catch (RuntimeException var11) {
               var4.ceN = false;
               var8 = false;
            }
         } else if (var4.ceN) {
            var4.ceN = false;
         }

         if (!var7 && !var4.ceN && !var8) {
            var7 = this.c0(var2);
         }

         if (var7 && var4.ceT > 0) {
            var4.ceT--;
         }

         if (!var7 || var4.ceT <= 0 || !this.b(var2, var4, var5)) {
            long var9 = var4.ceM;
            this.k(var2, var4);
            var4.wK();
            var4.wI().reset();
            this.m(var2, var3);
            var4.ceM = var9;
            var4.ceL = var5 + (var7 ? 4000L : 2500L);
         }
      }
   }

   private void a(ud var1, Player var2, nM var3, int var4, long var5) {
      this.j(var1, var2, var3);
      var3.ceH = 2;
      var3.ceJ = var5;
      var3.ceI = var5 + 650L;
      var3.ceU = var4;
      var3.ceV = 0;
   }

   private void b(ud var1, Player var2, Player var3, nM var4, long var5, double var7) {
      this.k(var1, var2, var4);
      if (!this.c(var2, var4, var5)) {
         this.cGX.a(var2, var3, var4, var1.NX(), var5, var7, Math.max(5.5, var7 + 1.4));
      }

      this.j(var2, var3);
      var2.setSprinting(true);
      if (var5 >= var4.ceI) {
         this.d(var2, var4, var5);
         var2.setSprinting(false);
         var4.ceH = 3;
         var4.ceI = var5 + 80L;
         this.a(var2, var2.getLocation().getYaw(), 88.0F, 34.0F, 32.0F);
      }
   }

   private void f(ud var1, Player var2, Player var3, nM var4, long var5) {
      this.k(var1, var2, var4);
      this.d(var2, var4, var5);
      var2.setSprinting(false);
      this.a(var2, var2.getLocation().getYaw(), 88.0F, 34.0F, 32.0F);
      if (var5 >= var4.ceI) {
         if (var4.ceU != 0) {
            int var7 = Integer.lowestOneBit(var4.ceU);
            PotionEffectType var8 = this.cE(var7);
            ItemStack var9 = var4.tU() ? this.b(var2, var8) : this.c(var8);
            if (var8 != null && var9 != null && this.a(var2, var9)) {
               if (var4.tU()) {
                  this.b(var2, Material.SPLASH_POTION);
               }

               var4.ceU &= ~var7;
               var4.ceV |= var7;
               var4.ceI = var5 + (var4.ceU == 0 ? 350L : 120L);
            } else {
               this.a(var2, var3, var4, var5, false);
            }
         } else {
            this.m(var2, var4.ceV);
            this.a(var2, var3, var4, var5, true);
         }
      }
   }

   private void a(Player var1, Player var2, nM var3, long var4, boolean var6) {
      long var7 = var3.ceL;
      this.k(var1, var3);
      var3.wK();
      var3.wI().reset();
      this.d(var1, var2, var3, var4, false);
      var3.ceL = var7;
      var3.ceM = var4 + (var6 ? 1000L : 2500L);
   }

   private void j(ud var1, Player var2, nM var3) {
      var3.wT();
      var3.z0(false);
      var3.wU();
      var3.cdV = false;
      var3.cdY = null;
      var3.cdG = false;
      var3.cdH = false;
      this.cGW.i1(var2);
      this.aj(var1);
      var1.NX().cancelNavigation();
      var3.ceW = var2.getInventory().getHeldItemSlot();
      ItemStack var4 = var2.getInventory().getItemInMainHand();
      var3.ceX = var4 == null ? null : var4.clone();
   }

   private void k(ud var1, Player var2, nM var3) {
      this.aj(var1);
      var1.NX().cancelNavigation();
      var3.cdG = false;
      var3.cdH = false;
   }

   public void j(Player var1, nM var2) {
      if (var2 != null && var2.wH()) {
         if (var1 != null && var1.isValid()) {
            this.k(var1, var2);
         }

         var2.wK();
      }
   }

   private void k(Player var1, nM var2) {
      try {
         var1.clearActiveItem();
      } catch (RuntimeException var5) {
      }

      int var3 = var2.ceW;
      if (var3 >= 0 && var3 < 9) {
         var1.getInventory().setHeldItemSlot(var3);
         if (!var2.tU()) {
            ItemStack var4 = var2.ceX;
            var1.getInventory().setItem(var3, var4 == null ? null : var4.clone());
         }
      }
   }

   private boolean bl(Player var1) {
      try {
         var1.startUsingItem(EquipmentSlot.HAND);
         if (this.f(var1, Material.GOLDEN_APPLE)) {
            return true;
         }
      } catch (LinkageError | RuntimeException var5) {
      }

      Method var2 = this.cGU.BT();
      if (var2 == null) {
         return false;
      } else {
         try {
            var2.invoke(var1, EquipmentSlot.HAND);
            return this.f(var1, Material.GOLDEN_APPLE);
         } catch (RuntimeException | ReflectiveOperationException var4) {
            return false;
         }
      }
   }

   private int bm(Player var1) {
      try {
         return Math.max(0, var1.getActiveItemUsedTime());
      } catch (LinkageError | RuntimeException var5) {
         try {
            return Math.max(0, var1.getHandRaisedTime());
         } catch (LinkageError | RuntimeException var4) {
            return 0;
         }
      }
   }

   private void bz(Player var1) {
      float var2 = 0.94F + ThreadLocalRandom.current().nextFloat() * 0.12F;
      var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_GENERIC_EAT, SoundCategory.PLAYERS, 0.48F, var2);
      Location var3 = var1.getEyeLocation().add(var1.getEyeLocation().getDirection().multiply(0.28));
      var1.getWorld().spawnParticle(Particle.ITEM, var3, 4, 0.1, 0.08, 0.1, 0.02, new ItemStack(Material.GOLDEN_APPLE));
   }

   private boolean f(Player var1, Material var2) {
      try {
         ItemStack var3 = var1.getActiveItem();
         return var1.isHandRaised() && var3 != null && var3.getType() == var2;
      } catch (RuntimeException var4) {
         return false;
      }
   }

   private boolean c0(Player var1) {
      PlayerItemConsumeEvent var2 = new PlayerItemConsumeEvent(var1, new ItemStack(Material.GOLDEN_APPLE), EquipmentSlot.HAND);
      Bukkit.getPluginManager().callEvent(var2);
      if (var2.isCancelled()) {
         return false;
      } else {
         ud var3 = uk.Oa().at(var1);
         nM var4 = var3 == null ? null : var3.ah(nM.class);
         if (var4 != null && var4.tU() && !this.b(var1, Material.GOLDEN_APPLE)) {
            return false;
         } else {
            var1.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true), true);
            var1.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true), true);
            pZ.bv(var1);
            var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_PLAYER_BURP, SoundCategory.PLAYERS, 0.55F, 1.0F);
            return true;
         }
      }
   }

   private int j(Player var1, Material var2) {
      int var3 = 0;

      for (ItemStack var7 : var1.getInventory().getContents()) {
         if (var7 != null && var7.getType() == var2) {
            var3 += var7.getAmount();
         }
      }

      return var3;
   }

   private ItemStack c(PotionEffectType var1) {
      if (var1 == null) {
         return null;
      } else {
         ItemStack var2 = new ItemStack(Material.SPLASH_POTION);
         if (var2.getItemMeta() instanceof PotionMeta var3) {
            PotionEffect var5 = this.d(var1);
            var3.addCustomEffect(var5, true);
            var2.setItemMeta(var3);
            return var2;
         } else {
            return null;
         }
      }
   }

   private int c1(Player var1) {
      byte var2 = 0;
      if (this.c(var1, PotionEffectType.STRENGTH) >= 0) {
         var2 |= 1;
      }

      if (this.c(var1, PotionEffectType.SPEED) >= 0) {
         var2 |= 2;
      }

      if (this.c(var1, PotionEffectType.FIRE_RESISTANCE) >= 0) {
         var2 |= 4;
      }

      return var2;
   }

   private ItemStack b(Player var1, PotionEffectType var2) {
      int var3 = this.c(var1, var2);
      if (var3 < 0) {
         return null;
      } else {
         var1.getInventory().setHeldItemSlot(var3);
         ItemStack var4 = var1.getInventory().getItem(var3);
         return var4 == null ? null : var4.clone();
      }
   }

   private int c(Player var1, PotionEffectType var2) {
      if (var2 == null) {
         return -1;
      } else {
         for (int var3 = 0; var3 < 9; var3++) {
            ItemStack var4 = var1.getInventory().getItem(var3);
            if (var4 != null
               && var4.getType() == Material.SPLASH_POTION
               && var4.getItemMeta() instanceof PotionMeta var5
               && var5.getCustomEffects().stream().anyMatch(var1x -> var1x.getType().equals(var2))) {
               return var3;
            }
         }

         return -1;
      }
   }

   private int c(Player var1, Material var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
            return var3;
         }
      }

      return -1;
   }

   private boolean b(Player var1, Material var2) {
      int var3 = var1.getInventory().getHeldItemSlot();
      ItemStack var4 = var1.getInventory().getItem(var3);
      if (var4 != null && var4.getType() == var2 && var4.getAmount() > 0) {
         if (var4.getAmount() == 1) {
            var1.getInventory().setItem(var3, null);
         } else {
            var4.setAmount(var4.getAmount() - 1);
            var1.getInventory().setItem(var3, var4);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean a(Player var1, ItemStack var2) {
      var1.getInventory().setItemInMainHand(var2.clone());

      try {
         ThrownPotion var3 = var1.launchProjectile(ThrownPotion.class, new Vector(0.0, -0.55, 0.0));
         if (var3 != null && var3.isValid()) {
            var3.setItem(var2.clone());
            var1.swingMainHand();
            float var4 = 0.4F / (ThreadLocalRandom.current().nextFloat() * 0.4F + 0.8F);
            var1.getWorld().playSound(var1.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW, SoundCategory.PLAYERS, 0.5F, var4);
            return true;
         } else {
            if (var3 != null) {
               var3.remove();
            }

            return false;
         }
      } catch (RuntimeException var5) {
         return false;
      }
   }

   private void m(Player var1, int var2) {
      if ((var2 & 1) != 0) {
         var1.addPotionEffect(this.d(PotionEffectType.STRENGTH), true);
      }

      if ((var2 & 2) != 0) {
         var1.addPotionEffect(this.d(PotionEffectType.SPEED), true);
      }

      if ((var2 & 4) != 0) {
         var1.addPotionEffect(this.d(PotionEffectType.FIRE_RESISTANCE), true);
      }
   }

   private PotionEffect d(PotionEffectType var1) {
      boolean var2 = var1.equals(PotionEffectType.FIRE_RESISTANCE);
      int var3 = var2 ? 0 : 1;
      int var4 = var2 ? 9600 : 1800;
      return new PotionEffect(var1, var4, var3, false, true, true);
   }

   private PotionEffectType cE(int var1) {
      return switch (var1) {
         case 1 -> PotionEffectType.STRENGTH;
         case 2 -> PotionEffectType.SPEED;
         default -> null;
         case 4 -> PotionEffectType.FIRE_RESISTANCE;
      };
   }

   private void j(Player var1, Player var2) {
      Vector var3 = var1.getLocation().toVector().subtract(var2.getLocation().toVector()).setY(0.0);
      if (var3.lengthSquared() < 1.0E-6) {
         var3 = var1.getLocation().getDirection().multiply(-1.0).setY(0.0);
      }

      if (!(var3.lengthSquared() < 1.0E-6)) {
         var3.normalize();
         float var4 = (float)Math.toDegrees(Math.atan2(-var3.getX(), var3.getZ()));
         this.a(var1, var4, 0.0F, 34.0F, 32.0F);
      }
   }

   private void a(Player var1, float var2, float var3, float var4, float var5) {
      Location var6 = var1.getLocation();
      float var7 = s(var2 - var6.getYaw());
      float var8 = var3 - var6.getPitch();
      float var9 = var6.getYaw() + c(var7, var4);
      float var10 = Math.max(-90.0F, Math.min(90.0F, var6.getPitch() + c(var8, var5)));
      uk.applyPlayerRotation(var1, var9, var10);
   }

   private static float c(float var0, float var1) {
      return Math.max(-var1, Math.min(var1, var0));
   }

   private static float s(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 >= 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   private boolean c(Player var1, nM var2, long var3) {
      Vector var5 = var1.getVelocity();
      double var6 = Math.sqrt(var5.getX() * var5.getX() + var5.getZ() * var5.getZ());
      boolean var8 = qm.a(var2.cee, var3 - var2.cef, qh.am(var1), var6);
      if (var8) {
         var1.setGravity(true);
      }

      return var8;
   }

   private void d(Player var1, nM var2, long var3) {
      if (!this.c(var1, var2, var3)) {
         Vector var5 = var1.getVelocity();
         var5.setX(0.0);
         var5.setZ(0.0);
         var1.setVelocity(var5);
      }
   }

   public boolean g(ud var1, Player var2, Player var3, nM var4, long var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var4.ut() && var4.uQ() && nM.am(var3) && var2.getWorld().equals(var3.getWorld())) {
         double var7 = var2.getLocation().distance(var3.getLocation());
         double var9 = this.m(var4);
         boolean var11 = var4.cee && var5 - var4.cef >= 0L && var5 - var4.cef < 75L;
         if (!var11 && !(var7 > var9) && pq.i(var2, var3) && var3.getGameMode() != GameMode.SPECTATOR) {
            float var12;
            try {
               var12 = var2.getCooledAttackStrength(0.0F);
            } catch (Throwable var14) {
               var12 = var2.getAttackCooldown();
            }

            if (var12 < 0.91F) {
               return false;
            } else {
               boolean var13 = this.k(var2, var3);
               var4.cdG = false;
               var4.cdH = false;
               var4.cau = var5 + 180L;
               this.cGW.i1(var2);
               var2.setSprinting(var13);
               var2.swingMainHand();
               this.l(var2, var3);
               var4.cdA = var5;
               this.cGU.ar(var3);
               var2.setSprinting(false);
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean k(Player var1, Player var2) {
      if (var1.isSprinting() && qh.am(var1)) {
         Vector var3 = var1.getVelocity().clone().setY(0.0);
         Vector var4 = var2.getLocation().toVector().subtract(var1.getLocation().toVector()).setY(0.0);
         return !(var3.lengthSquared() < 0.012) && !(var4.lengthSquared() < 1.0E-6) ? var3.normalize().dot(var4.normalize()) >= 0.55 : false;
      } else {
         return false;
      }
   }

   private boolean a(Player var1, Player var2, nM var3, long var4, double var6, double var8, boolean var10) {
      return !var3.at(var4) && !(var6 > var8) && var1.hasLineOfSight(var2) ? !var3.cdG || this.a(var1, var3, var10, var4) : false;
   }

   private void b(Player var1, Player var2, nM var3, long var4, double var6, double var8, boolean var10) {
      if (!var3.at(var4) && !(var6 > var8) && var1.hasLineOfSight(var2)) {
         if (var3.cdG) {
            if (!this.a(var1, var3, var10, var4)) {
               return;
            }

            this.e(var1, var3, var4);
         } else if (var3.cdH && this.a(var1, var3, var10, var4)) {
            this.e(var1, var3, var4);
         }

         this.c(var1, var2, var3, var4, var6, var8, var10);
      }
   }

   private boolean a(Player var1, nM var2, boolean var3, long var4) {
      if (var2.at(var4)) {
         return false;
      } else if (var4 < var2.cdL) {
         return true;
      } else if (this.a(var1, var2, var3)) {
         return true;
      } else if (!var2.wx() || var2.cdB) {
         return false;
      } else {
         return !var2.cet && !var2.ceg && !var2.ceu ? var3 : true;
      }
   }

   private void e(Player var1, nM var2, long var3) {
      var2.cdG = false;
      var2.cdH = false;
      var2.cau = Math.max(var2.cau, var3 + 250L);
      this.cGW.i1(var1);
   }

   private void c(Player var1, Player var2, nM var3, long var4, double var6, double var8, boolean var10) {
      if (!(var6 > var8)) {
         if (var2.getGameMode() != GameMode.SPECTATOR) {
            boolean var11 = this.d0(var2);
            if (var3.wy()) {
               this.b(var1, var2, var3, var4, var11);
            }

            if (!var3.cdB) {
               boolean var12 = this.f(var1, var3, var4);
               if (this.a(var1, var3, var10)) {
                  if (var12) {
                     this.a(var1, var2, var3, false, var4, false);
                  }
               } else if (!var3.wx() || !(var1.getVelocity().getY() > 0.08)) {
                  if (!var3.wx()) {
                     if (var3.ceg) {
                        var3.z0(false);
                     }

                     var3.wU();
                     if (var12) {
                        this.c(var1, var2, var3, var4, false);
                     }
                  } else if (var3.ceg) {
                     if (var10) {
                        if (var4 - var3.ceh > 150L) {
                           var3.z0(true);
                           if (var12) {
                              this.c(var1, var2, var3, var4, false);
                           }
                        }
                     } else {
                        if (var12 && this.a(var1, var2, var3, var6, var4)) {
                           this.c(var1, var2, var3, var4, true);
                        } else if (var4 - var3.ceh > 1000L) {
                           var3.z0(true);
                        }
                     }
                  } else if (var10) {
                     if (var3.cet) {
                        if (var12) {
                           this.c(var1, var2, var3, var4, false);
                        }
                     } else {
                        if (!var3.ceu) {
                           double var13 = Math.max(0.0, Math.min(1.0, var3.wZ()));
                           if (Math.random() >= var13) {
                              var3.cet = true;
                              if (var12) {
                                 this.c(var1, var2, var3, var4, false);
                              }

                              return;
                           }

                           var3.ceu = true;
                        }

                        if (var3.wO() != 2 || qn.v(this.d1(var1), var4 - var3.cdA)) {
                           long var15 = var3.xa();
                           if (var4 - var3.cei >= var15) {
                              if (!this.a(var1, var2, var3)) {
                                 var3.cet = true;
                                 if (var12) {
                                    this.c(var1, var2, var3, var4, false);
                                 }
                              } else {
                                 var1.setSprinting(false);
                                 this.cGX.g0(var1);
                                 var3.a(var4, var1.getLocation().getY());
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void a(Player var1, Player var2, nM var3, long var4, double var6, double var8) {
      if (!(var6 > var8) && var1.hasLineOfSight(var2) && var2.getGameMode() != GameMode.SPECTATOR) {
         boolean var10 = this.d0(var2);
         if (var3.wy()) {
            this.b(var1, var2, var3, var4, var10);
         }

         if (!var3.cdB && this.f(var1, var3, var4)) {
            if (var3.cdG || var3.cdH) {
               this.e(var1, var3, var4);
            }

            this.c(var1, var2, var3, var4, false);
         }
      }
   }

   private void b(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var3.cfh && var2.getCooldown(Material.SHIELD) == 0) {
         var3.cfh = false;
      }

      if (var3.cfh && var2.getCooldown(Material.SHIELD) > 0 && var3.cfd) {
         this.l(var1, var3);
         var3.cfd = false;
      }

      if (var6 && !var3.cfd && !var3.cfh) {
         ItemStack var7 = var1.getInventory().getItemInMainHand();
         if (var7 == null || var7.getType() == Material.AIR || !var7.getType().name().endsWith("_AXE")) {
            int var8 = var1.getInventory().getHeldItemSlot();
            var3.cfe = var7 != null && var7.getType() != Material.AIR ? var7.clone() : (var3.wl() != null ? var3.wl().clone() : this.cGU.BE().Cn().BV());
            if (var3.tU()) {
               int var9 = this.j(var1, "_AXE");
               if (var9 < 0) {
                  var3.cfe = null;
                  return;
               }

               var3.cff = var8;
               var1.getInventory().setHeldItemSlot(var9);
            } else {
               var1.getInventory().setItemInMainHand(new ItemStack(Material.NETHERITE_AXE));
            }

            var3.cfd = true;
            var3.cfg = var4 + 5000L;
         }
      }

      if (var3.cfd && var4 >= var3.cfg) {
         this.l(var1, var3);
         var3.cfd = false;
         var3.cfe = null;
         var3.cff = -1;
         var3.cfh = false;
      }
   }

   private void l(Player var1, nM var2) {
      if (var2.tU()) {
         if (var2.cff >= 0 && var2.cff < 9) {
            var1.getInventory().setHeldItemSlot(var2.cff);
         }

         var2.cff = -1;
         var2.cfe = null;
      } else {
         var1.getInventory().setItemInMainHand(var2.cfe != null ? var2.cfe : (var2.wl() != null ? var2.wl().clone() : this.cGU.BE().Cn().BV()));
      }
   }

   private int j(Player var1, String var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4 != null && var4.getAmount() > 0 && var4.getType().name().endsWith(var2)) {
            return var3;
         }
      }

      return -1;
   }

   private void c(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var2.getGameMode() != GameMode.SPECTATOR) {
         if (var6 || !var3.wx() || !(var1.getVelocity().getY() > 0.08)) {
            if (var3.wv() && !var6) {
               long var7 = var3.wS();
               Runnable var9 = () -> {
                  if (var1.isValid() && Bukkit.isOwnedByCurrentRegion(var2) && nM.am(var2) && var3.ar(var7)) {
                     if (var2.getGameMode() == GameMode.SPECTATOR) {
                        var3.as(var7);
                     } else {
                        long var7x = System.currentTimeMillis();
                        if (!var3.at(var7x) && this.f(var1, var3, var7x)) {
                           if (!var6 && var3.wx() && var1.getVelocity().getY() > 0.08) {
                              var3.as(var7);
                           } else {
                              this.a(var1, var2, var3, var6, var7x, true);
                              var3.as(var7);
                              if (!var3.ut() && var3.ww() && !var3.cdV && qh.am(var1) && nM.am(var2)) {
                                 this.cGX.d(var1, var2, var3, var7x);
                              }
                           }
                        } else {
                           var3.as(var7);
                        }
                     }
                  } else {
                     var3.as(var7);
                  }
               };
               long var10 = this.a(var3, var6);
               if (var10 <= 0L) {
                  var9.run();
               } else {
                  this.cGU.BD().b(var1, var9, var10);
               }
            } else {
               this.a(var1, var2, var3, var6, var4, false);
               if (!var3.ut() && var3.ww() && !var3.cdV && qh.am(var1)) {
                  this.cGX.d(var1, var2, var3, var4);
               }
            }
         }
      }
   }

   private void a(Player var1, Player var2, nM var3, boolean var4, long var5, boolean var7) {
      if (Bukkit.isOwnedByCurrentRegion(var2) && var2.getGameMode() != GameMode.SPECTATOR) {
         if (var4 || !var3.wx() || !(var1.getVelocity().getY() > 0.08)) {
            if (!var4 || this.h(var1, var3, var5)) {
               if (!(var3.wI().a(var1, var2, var5, true) > 10.0)) {
                  double var8 = this.m(var3);
                  if (!(var1.getLocation().distanceSquared(var2.getLocation()) > var8 * var8) && var1.hasLineOfSight(var2)) {
                     ItemStack var10 = var1.getInventory().getItemInMainHand();
                     boolean var11 = var10 != null && var10.getType().name().endsWith("_AXE");
                     boolean var12 = this.d0(var2);
                     int var13 = var2.getCooldown(Material.SHIELD);
                     int var14 = var2.getStatistic(Statistic.DEATHS);
                     if (var4) {
                        var1.setSprinting(false);
                     } else if (var7) {
                        var1.setSprinting(true);
                     }

                     var3.cdG = false;
                     var3.cdH = false;
                     var3.cau = var5 + 350L;
                     this.cGW.i1(var1);
                     var1.swingMainHand();
                     this.l(var1, var2);
                     var3.cdA = var5;
                     if (var4) {
                        var3.z0(false);
                     }

                     var3.wU();
                     if (var7) {
                        var1.setSprinting(false);
                     }

                     if (var11 && var12 && var13 == 0 && var2.getCooldown(Material.SHIELD) > 0) {
                        var3.cfh = true;
                        var3.cfi = var5;
                     }

                     this.cGU.BD().b(var2, () -> {
                        if (var2.isValid()) {
                           int var2x = var2.getStatistic(Statistic.DEATHS);
                           if (var2x > var14) {
                              var2.setStatistic(Statistic.DEATHS, var14);
                           }
                        }
                     }, 1L);
                     this.cGU.ar(var2);
                  }
               }
            }
         }
      }
   }

   public void l(Player var1, Player var2) {
      if (var1 != null && var2 != null) {
         boolean var3 = this.d0(var2) && this.cGW.a(var2, var1);
         int var4 = var2.getCooldown(Material.SHIELD);
         var1.attack(var2);
         this.a(var2, var3, var4);
      }
   }

   private void a(Player var1, boolean var2, int var3) {
      if (var1 != null && var2 && var3 == 0 && var1.getCooldown(Material.SHIELD) == 0) {
         float var4 = 0.8F + ThreadLocalRandom.current().nextFloat() * 0.4F;
         var1.getWorld().playSound(var1.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0F, var4);
      }
   }

   private double d(Player var1, Player var2, nM var3, long var4, boolean var6) {
      if (var3 == null) {
         this.m(var1, var2);
         return 0.0;
      } else {
         return var3.wI().a(var1, var2, var4, var6);
      }
   }

   private void m(Player var1, Player var2) {
      Location var3 = var1.getEyeLocation();
      Location var4 = qd.f0(var2);
      double var5 = var4.getX() - var3.getX();
      double var7 = var4.getY() - var3.getY();
      double var9 = var4.getZ() - var3.getZ();
      double var11 = Math.sqrt(var5 * var5 + var9 * var9);
      if (var11 < 0.001) {
         var11 = 0.001;
      }

      float var13 = (float)Math.toDegrees(Math.atan2(-var5, var9));
      float var14 = (float)(-Math.toDegrees(Math.atan2(var7, var11)));
      var14 = Math.max(-90.0F, Math.min(90.0F, var14));
      uk.applyPlayerRotation(var1, var13, var14);
   }

   public void a(ud var1, Player var2, Player var3) {
      if (var1 != null && var2 != null) {
         var1.NX().cancelNavigation();
         this.aj(var1);
         if (this.n(var2, var3)) {
            nM var4 = var1.ah(nM.class);
            this.d(var2, var3, var4, System.currentTimeMillis(), false);
         }
      }
   }

   private void h(ud var1, Player var2, Player var3, nM var4, long var5) {
      var4.wT();
      var4.z0(false);
      var4.wU();
      var4.cdL = Math.min(var4.cdL, var5);
      var1.NX().cancelNavigation();
      this.aj(var1);
      var2.setGravity(true);
      var2.setSprinting(false);
      if (this.n(var2, var3)) {
         this.d(var2, var3, var4, var5, false);
         this.cGW.a(var2, var4, var3.getLocation(), var5);
      }

      if (!var4.cdG) {
         var4.cdI = var5;
      }

      var4.cdG = true;
      var4.cdH = true;
      this.cGW.q(var2, var4);
   }

   public boolean a(Player var1, Player var2, nM var3, long var4) {
      return this.b(var1, var2, var3, var4);
   }

   public boolean d0(Player var1) {
      return this.cGW.j0(var1);
   }

   private boolean f(Player var1, nM var2, long var3) {
      if (this.g(var1, var2, var3) < 0.999) {
         return false;
      } else {
         try {
            return var1.getCooledAttackStrength(0.0F) >= 0.91F;
         } catch (Throwable var6) {
            return var1.getAttackCooldown() >= 0.91F;
         }
      }
   }

   private boolean n(Player var1, Player var2) {
      return nM.al(var2) && var1.getWorld().equals(var2.getWorld());
   }

   private boolean b(Player var1, Player var2, nM var3, long var4) {
      if (!this.n(var1, var2)) {
         return false;
      } else {
         Location var6 = var1.getLocation();
         Location var7 = var2.getLocation();
         double var8 = var7.getY() - var6.getY();
         if (var8 <= 0.9) {
            if (var3 != null) {
               var3.cft = 0L;
            }

            return false;
         } else {
            double var10 = this.h(var6, var7);
            if (var10 <= 1.9) {
               if (var3 != null) {
                  var3.cft = Math.max(var3.cft, var4 + 650L);
               }

               return true;
            } else {
               return var3 != null && var4 < var3.cft && var10 <= 2.25;
            }
         }
      }
   }

   private double g(Player var1, nM var2, long var3) {
      long var5 = this.d1(var1);
      return var5 <= 0L ? 1.0 : Math.max(0.0, Math.min(1.0, (double)(var3 - var2.cdA) / var5));
   }

   private long d1(Player var1) {
      return Math.max(50L, Math.round(1000.0 / this.e0(var1)));
   }

   private double e0(Player var1) {
      AttributeInstance var2 = var1.getAttribute(Attribute.ATTACK_SPEED);
      double var3 = var2 != null ? var2.getValue() : 4.0;
      return var3 > 0.01 ? var3 : 4.0;
   }

   public double m(nM var1) {
      return switch (var1.wL()) {
         case 0 -> this.cGV.ye();
         case 1 -> this.cGV.yf();
         case 2 -> this.cGV.yg();
         default -> this.cGV.yh();
      };
   }

   public double n(Material var1) {
      if (var1 == null) {
         return 1.0;
      } else {
         return switch (var1) {
            case WOODEN_SWORD, GOLDEN_SWORD -> 4.0;
            case STONE_SWORD -> 5.0;
            case IRON_SWORD -> 6.0;
            case DIAMOND_SWORD -> 7.0;
            case NETHERITE_SWORD -> 8.0;
            case WOODEN_AXE, GOLDEN_AXE -> 7.0;
            case STONE_AXE, IRON_AXE, DIAMOND_AXE -> 9.0;
            case NETHERITE_AXE -> 10.0;
            case WOODEN_PICKAXE, GOLDEN_PICKAXE -> 2.0;
            case STONE_PICKAXE -> 3.0;
            case IRON_PICKAXE -> 4.0;
            case DIAMOND_PICKAXE, NETHERITE_PICKAXE -> 5.0;
            case WOODEN_SHOVEL, GOLDEN_SHOVEL -> 2.5;
            case STONE_SHOVEL -> 3.5;
            case IRON_SHOVEL -> 4.5;
            case DIAMOND_SHOVEL, NETHERITE_SHOVEL -> 5.5;
            case WOODEN_HOE, STONE_HOE, GOLDEN_HOE -> 1.0;
            case IRON_HOE -> 2.0;
            case DIAMOND_HOE -> 3.0;
            case NETHERITE_HOE, TRIDENT -> 4.0;
            default -> 1.0;
         };
      }
   }

   private boolean a(Player var1, Player var2, nM var3) {
      if (!qh.am(var1)) {
         return false;
      } else if (var1.getVelocity().getY() > 0.08) {
         return false;
      } else if (!var1.hasLineOfSight(var2)) {
         return false;
      } else {
         return !this.b(var1, var2, var3) ? false : this.e1(var1);
      }
   }

   private boolean a(Player var1, nM var2, boolean var3) {
      return qn.b(var2.cee, var3, var2.ceY, var1.isInsideVehicle(), var1.getVelocity().getY());
   }

   private boolean a(Player var1, Player var2, nM var3, double var4, long var6) {
      return this.h(var1, var3, var6) && var4 <= this.m(var3) && var1.hasLineOfSight(var2) && this.c(var1, var2, var3);
   }

   private boolean h(Player var1, nM var2, long var3) {
      return qn.a(
         var2.ceg,
         qh.am(var1),
         var3 - var2.ceh,
         var2.cek,
         var2.cer,
         var2.ces,
         var2.ceq,
         var2.ceo - var2.cel,
         var1.getLocation().getY() - var2.cel,
         var2.ceo - var1.getLocation().getY(),
         var1.getFallDistance(),
         var1.getVelocity().getY(),
         var2.cen
      );
   }

   private boolean b(Player var1, Player var2, nM var3) {
      Location var4 = var1.getLocation();
      Location var5 = var2.getLocation();
      double var6 = this.h(var4, var5);
      double var8 = Math.abs(var5.getY() - var4.getY());
      return var6 <= this.n(var3) && var8 <= 1.45;
   }

   private boolean c(Player var1, Player var2, nM var3) {
      Location var4 = var1.getLocation();
      Location var5 = var2.getLocation();
      double var6 = this.h(var4, var5);
      double var8 = Math.abs(var5.getY() - var4.getY());
      return qn.i(var6, var8, this.m(var3));
   }

   private double n(nM var1) {
      double var2 = Math.min(this.m(var1) - 0.12, 2.95);
      return Math.max(2.3, var2);
   }

   private boolean e1(Player var1) {
      Location var2 = var1.getLocation();
      Block var3 = var2.clone().add(0.0, 1.0, 0.0).getBlock();
      Block var4 = var2.clone().add(0.0, 2.0, 0.0).getBlock();
      return !var3.getType().isSolid() && !var4.getType().isSolid();
   }

   private long a(nM var1, boolean var2) {
      if (!var2) {
         return 1L;
      } else {
         return switch (var1.wO()) {
            case 0 -> 2L;
            case 1 -> 1L;
            default -> 0L;
         };
      }
   }

   private double h(Location var1, Location var2) {
      double var3 = var1.getX() - var2.getX();
      double var5 = var1.getZ() - var2.getZ();
      return Math.sqrt(var3 * var3 + var5 * var5);
   }

   private double b(Player var1, Player var2, nM var3, long var4, double var6, double var8) {
      double var10 = 0.0;
      int var12 = var3.n(var4, 2500L);
      var10 += Math.min(3.6, var12 * 0.85);
      if (var4 - var3.ceC <= 500L) {
         var10 += 0.9;
      }

      if (var3.ceB >= 2) {
         var10 += Math.min(2.4, (var3.ceB - 1) * 0.7);
      }

      double var13 = var1.getHealth() + var1.getAbsorptionAmount();
      double var15 = var2.getHealth() + var2.getAbsorptionAmount();
      if (var15 > var13) {
         var10 += Math.min(3.5, (var15 - var13) * 0.3);
      }

      if (var6 < var8 * 0.75) {
         var10++;
      } else if (var6 < var8) {
         var10 += 0.9;
      } else if (var6 < var8 + 0.6) {
         var10 += 0.35;
      }

      double var17 = 1.0 - this.g(var1, var3, var4);
      if (var17 > 0.05 && var6 < var8 + 0.35) {
         var10 += Math.min(1.5, var17 * 1.6);
      }

      if (var3.am(var4)) {
         var10++;
      }

      if (var3.ua() && var6 < var8 + 0.35 && var2.isSprinting()) {
         var10 += 0.7;
      }

      if (var3.cdG && var6 < var8 + 0.15) {
         var10 += 0.25;
      }
      var10 += switch (var3.wM()) {
         case 0 -> 0.75;
         case 2 -> -0.45;
         default -> 0.2;
      };
      return Math.max(0.0, var10);
   }

   private boolean a(nM var1, long var2, double var4) {
      if (var1.au(var2)) {
         return false;
      } else {
         double var6 = switch (var1.wM()) {
            case 0 -> 3.6;
            case 2 -> 5.0;
            default -> 4.2;
         };
         return var4 >= var6;
      }
   }

   private boolean a(Player var1, Player var2, nM var3, long var4, double var6, double var8, double var10) {
      if (!var3.au(var4)) {
         return true;
      } else {
         double var12 = this.ac(var8);
         if (var6 >= var12 && this.g(var1, var3, var4) >= 0.9) {
            return true;
         } else {
            double var14 = switch (var3.wM()) {
               case 0 -> 2.2;
               case 2 -> 3.0;
               default -> 2.6;
            };
            return var10 < var14 && var6 >= var8 + 0.35;
         }
      }
   }

   private double ac(double var1) {
      return Math.max(var1 + 1.25, 3.35);
   }

   private long a(nM var1, double var2) {
      long var4 = switch (var1.wM()) {
         case 0 -> 750L;
         case 2 -> 500L;
         default -> 620L;
      };
      long var6 = (long)Math.min(350.0, Math.max(0.0, (var2 - 3.0) * 85.0));
      return var4 + var6;
   }

   static boolean a(boolean var0, double var1, double var3) {
      if (Double.isFinite(var1) && Double.isFinite(var3)) {
         double var5 = Math.max(0.0, var3);
         double var7 = var5 + 0.65;
         return var0 ? var1 > var5 : var1 > var7;
      } else {
         return false;
      }
   }

   private void a(ud var1, Player var2, Player var3, nM var4, float var5) {
      ub var6 = var1.ag(ub.class);
      if (var6.getFollowing() != var3) {
         Supplier var7 = () -> {
            if (!this.n(var2, var3)) {
               return var2.getEyeLocation().add(var2.getLocation().getDirection());
            } else {
               Location var4x = var4.wI().b(var2, var3, System.currentTimeMillis());
               return var4x != null ? var4x : qd.f0(var3);
            }
         };
         var1.NX().getDefaultParameters().lookAt(var7);
         var6.follow(var3);

         try {
            var6.getClass().getMethod("setFollowingMargin", double.class).invoke(var6, 0.5);
         } catch (Exception var10) {
         }
      }

      var4.y0(true);

      try {
         var1.NX().getLocalParameters().updatePathRate(5);
      } catch (Exception var9) {
      }

      this.a(var1, var5);
   }

   private void a(ud var1, float var2) {
      uf var3 = var1.NX();
      var3.getDefaultParameters().speedModifier(var2);

      try {
         var3.getLocalParameters().speedModifier(var2);
      } catch (Exception var5) {
      }
   }

   private void aj(ud var1) {
      uf var2 = var1.NX();
      nM var3 = var1.ah(nM.class);
      boolean var4 = var2.isNavigating() || var3 != null && var3.wJ();
      var2.getDefaultParameters().clearLookAt();
      if (var4) {
         var2.getLocalParameters().clearLookAt();
      }

      ub var5 = var1.ah(ub.class);
      if (var5 != null && var5.getFollowing() != null) {
         var4 = true;
         var5.follow(null);
      }

      if (var4) {
         var1.NZ();
      }

      if (var3 != null) {
         var3.y0(false);
      }
   }
}
