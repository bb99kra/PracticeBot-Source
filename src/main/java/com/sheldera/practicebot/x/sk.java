package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class sk {
   private final so cVN;
   private final rl cVO;

   sk(so var1) {
      this.cVN = var1;
      this.cVO = var1.HZ();
   }

   private boolean ah(Block var1) {
      if (var1 == null) {
         return false;
      } else {
         Material var2 = var1.getType();
         return var2.isAir()
            || var2 == Material.FIRE
            || var2 == Material.SOUL_FIRE
            || var2 == Material.SHORT_GRASS
            || var2 == Material.TALL_GRASS
            || var2 == Material.SNOW;
      }
   }

   Vector f(Player var1, Player var2, sR var3) {
      if (var1 == null) {
         return new Vector(1, 0, 0);
      } else {
         if (var2 != null) {
            Vector var4 = var2.getLocation().toVector().subtract(var1.getLocation().toVector()).setY(0);
            if (var4.lengthSquared() > 0.01) {
               return var4.normalize();
            }
         }

         if (var3 != null && var3.deu != null) {
            Vector var5 = var3.deu.clone().setY(0);
            if (var5.lengthSquared() > 0.01) {
               return var5.normalize();
            }
         }

         Vector var6 = var1.getLocation().getDirection().setY(0);
         return var6.lengthSquared() > 0.01 ? var6.normalize() : new Vector(1, 0, 0);
      }
   }

   Location e(Player var1, Player var2, sR var3) {
      rl var4 = this.cVN.HZ();
      if (var1 != null && var2 != null) {
         Location var5 = var1.getLocation();
         Location var6 = var2.getLocation();
         long var7 = System.currentTimeMillis();
         double var9 = var6.getY() - var5.getY();
         double var11 = var4.h(var5, var6);
         if (var9 <= 1.15) {
            if (var3 != null) {
               var3.cft = 0L;
            }

            return null;
         } else {
            boolean var13 = var3 != null && var7 < var3.cft;
            if (!(var11 >= 1.55) || var13 && var11 <= 2.55) {
               if (var3 != null) {
                  if (!var13) {
                     var3.cfs = var3.dam;
                  }

                  var3.cft = var7 + 900L;
               }

               Vector var14 = var5.toVector().subtract(var6.toVector()).setY(0.0);
               double var15 = Math.sqrt(var14.getX() * var14.getX() + var14.getZ() * var14.getZ());
               if (var15 < 1.0E-4) {
                  var14 = this.a(var5, var6, var3);
               } else {
                  var14.normalize();
               }

               double var17 = var15 < 1.47 ? 2.2800000000000002 : 2.1;
               if (!(var15 >= var17 - 0.12)) {
                  return var6.clone().add(var14.clone().multiply(var17));
               } else {
                  Vector var19 = var3 != null && !var3.cfs ? new Vector(var14.getZ(), 0.0, -var14.getX()) : new Vector(-var14.getZ(), 0.0, var14.getX());
                  if (var19.lengthSquared() < 1.0E-4) {
                     var19 = this.a(var5, var6, var3);
                  } else {
                     var19.normalize();
                  }

                  return var5.clone().add(var19.multiply(1.15));
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   Vector b(Location var1, Location var2, Vector var3) {
      if (var1 != null && var2 != null) {
         Vector var4 = var2.toVector().subtract(var1.toVector()).setY(0.0);
         if (var4.lengthSquared() > 0.01) {
            return var4.normalize();
         }
      }

      return var3 != null && var3.lengthSquared() > 0.01 ? var3.clone().setY(0.0).normalize() : new Vector(1.0, 0.0, 0.0);
   }

   boolean a(ud var1, Player var2, Player var3, sR var4, Location var5, double var6) {
      rl var8 = this.cVN.HZ();
      if (var1 != null && var2 != null && var5 != null) {
         Vector var9 = var5.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
         if (var9.lengthSquared() < 1.0E-6) {
            return false;
         } else {
            long var10 = System.currentTimeMillis();
            this.cVN.a(var1, var4, sS.OVERHEAD, var10);
            boolean var12 = var8.C(var2);
            if (var4 != null && this.cVN.a(var2, var9, var2.getWorld()) && var10 >= var4.cft - 120L) {
               var4.cfs = !var4.cfs;
               var4.cft = var10 + 900L;
               Location var13 = this.e(var2, var3, var4);
               if (var13 != null) {
                  var9 = var13.toVector().subtract(var2.getLocation().toVector()).setY(0.0);
                  if (var9.lengthSquared() < 1.0E-6) {
                     return false;
                  }
               }
            }

            if (var12 && !this.cVN.KT().b(var2, var9, 1.25, false)) {
               Vector var15 = this.cVN.a(var2, var9, var4);
               if (var15 == null || var15.lengthSquared() < 1.0E-4) {
                  Vector var17 = var2.getVelocity();
                  var17.setX(var17.getX() * 0.45);
                  var17.setZ(var17.getZ() * 0.45);
                  var2.setVelocity(var17);
                  return true;
               }

               var9 = var15;
            }

            Vector var16 = var9.normalize().multiply(var6);
            Vector var14 = var2.getVelocity();
            if (var12) {
               var14.setX(var14.getX() * 0.55 + var16.getX() * 0.82);
               var14.setZ(var14.getZ() * 0.55 + var16.getZ() * 0.82);
            } else {
               var14.setX(var14.getX() * 0.88 + var16.getX() * 0.26);
               var14.setZ(var14.getZ() * 0.88 + var16.getZ() * 0.26);
            }

            var2.setVelocity(var14);
            if (var4 != null) {
               var4.cZA = System.currentTimeMillis();
               var4.deu = var9.clone().setY(0.0).normalize();
               var4.dev = System.currentTimeMillis() + 700L;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   Vector a(Location var1, Location var2, sR var3) {
      if (var3 != null && var3.deu != null) {
         Vector var4 = var3.deu.clone().setY(0.0);
         if (var4.lengthSquared() > 1.0E-4) {
            return var4.normalize();
         }
      }

      Vector var6 = var2.getDirection().clone().setY(0.0);
      if (var6.lengthSquared() < 1.0E-4) {
         var6 = var1.getDirection().clone().setY(0.0);
      }

      if (var6.lengthSquared() < 1.0E-4) {
         var6 = new Vector(1.0, 0.0, 0.0);
      }

      var6.normalize();
      boolean var5 = var3 == null || var3.cfs;
      return var5 ? new Vector(-var6.getZ(), 0.0, var6.getX()) : new Vector(var6.getZ(), 0.0, -var6.getX());
   }

   boolean q(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cVN.HZ();
      PracticeBotPlugin var9 = this.cVN.Ia();
      if (var8.l(var5)) {
         return false;
      } else if (var8.r(var5, var6) && !var8.aa(var2, var3)) {
         return false;
      } else if (!var8.k(var2, Material.OBSIDIAN)) {
         return false;
      } else if (!var8.k(var2, Material.END_CRYSTAL)) {
         return false;
      } else if (!var8.d(var5, var4, var6)) {
         return false;
      } else if (var8.q(var5, var6)) {
         return false;
      } else if (var5.daH) {
         return false;
      } else {
         Location var10 = var2.getLocation();
         Location var11 = var3.getLocation();
         double var12 = var11.getY() - var10.getY();
         if (var12 < 0.8) {
            return false;
         } else if (!var8.C(var2)) {
            return false;
         } else {
            double var14 = var8.h(var10, var11);
            if (var14 > 12.0) {
               return false;
            } else {
               Block var16 = null;
               double var17 = -999.0;
               double var19 = var11.getY();
               int var21 = (int)Math.floor(var10.getY());
               int var22 = Math.min(var21 + 1, (int)Math.floor(var19) - 1);
               int var23 = Math.max(var2.getWorld().getMinHeight(), var21 - 1);
               if (var22 < var23) {
                  return false;
               } else {
                  for (int var24 = var23; var24 <= var22; var24++) {
                     for (int var25 = -2; var25 <= 2; var25++) {
                        for (int var26 = -2; var26 <= 2; var26++) {
                           Block var27 = var8.c(var2.getWorld(), var11.getBlockX() + var25, var24, var11.getBlockZ() + var26);
                           if (this.ah(var27)
                              && var8.a(var27, var2, var3, var4, true)
                              && var8.k(var2, var27)
                              && var8.a(var2, var3, var4, var27, 0.5, false, true, true)) {
                              double var28 = var2.getEyeLocation().distance(var27.getLocation().add(0.5, 0.5, 0.5));
                              if (!(var28 > 4.5) && !(var28 < 0.5)) {
                                 Block var30 = var8.a(var27, BlockFace.UP);
                                 Block var31 = var8.a(var30, BlockFace.UP);
                                 if (var30.getType().isAir() && var31.getType().isAir()) {
                                    Location var32 = var27.getLocation().add(0.5, 1.0, 0.5);
                                    double var33 = var27.getY() + 1.0;
                                    if (var8.a(var2, var3, var27, var5, var6) || var8.e(var33, var19)) {
                                       double var35 = var8.c(var32, var3);
                                       double var37 = var8.c(var32, var2);
                                       if (!(var35 < (var8.aa(var2, var3) ? 0.01 : 0.5))
                                          && var8.j(var37, var2.getHealth() + Math.max(0.0, var2.getAbsorptionAmount()), var35)) {
                                          double var39 = Math.sqrt(
                                             Math.pow(var27.getX() + 0.5 - var11.getX(), 2.0) + Math.pow(var27.getZ() + 0.5 - var11.getZ(), 2.0)
                                          );
                                          double var41 = var35 * 4.0 - var37 * 3.0 - var39 * 2.0 - Math.max(0, var27.getY() - var21) * 1.25;
                                          if (var39 < 1.0) {
                                             var41 += 10.0;
                                          }

                                          if (var41 > var17) {
                                             var17 = var41;
                                             var16 = var27;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (var16 != null && !(var17 < (var8.aa(var2, var3) ? -50.0 : 2.0))) {
                     var8.a(var5, var4, var3, var6);
                     var8.o(var5, var6);
                     var5.dbH = var6 + 600L;
                     var5.dbI = var16.getLocation().add(0.5, 0.5, 0.5);
                     var8.c(var5, var16, var6);
                     var8.a(var2, Material.OBSIDIAN);
                     if (this.ah(var16)
                        && var8.k(var2, var16)
                        && var8.a(var16, var2, var3, var4, true)
                        && var8.a(var2, var3, var4, var16, 0.5, false, true, true)) {
                        var8.c(var1, var2, var16.getLocation().add(0.5, 0.5, 0.5), var5);
                        var16.setType(Material.OBSIDIAN);
                        var8.IH();
                        var2.swingMainHand();
                        var8.m(var2, Material.OBSIDIAN);
                        var9.BD().b(var2, () -> {
                           var8.v0(var2);
                           var5.daB = false;
                        }, 1L);
                        return true;
                     } else {
                        var5.dbH = 0L;
                        var5.dbI = null;
                        var8.n(var5);
                        var5.daB = false;
                        return false;
                     }
                  } else {
                     return false;
                  }
               }
            }
         }
      }
   }

   boolean r(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      rl var8 = this.cVN.HZ();
      PracticeBotPlugin var9 = this.cVN.Ia();
      if (var8.l(var5)) {
         return false;
      } else if (var8.r(var5, var6) && !var8.aa(var2, var3)) {
         return false;
      } else if (!var8.k(var2, Material.OBSIDIAN)) {
         return false;
      } else if (!var8.k(var2, Material.END_CRYSTAL)) {
         return false;
      } else if (!var8.d(var5, var4, var6)) {
         return false;
      } else if (var8.q(var5, var6)) {
         return false;
      } else if (var5.daH) {
         return false;
      } else {
         Location var10 = var3.getLocation();
         Location var11 = var2.getLocation();
         double var12 = var11.distance(var10);
         if (!(var12 > 4.5) && !(var12 < 1.0)) {
            if (var8.a(var2, var3, var4, var5, var6, var10)) {
               return false;
            } else {
               Block var14 = null;
               double var15 = -999.0;
               double var17 = var10.getY();
               int var19 = (int)Math.floor(var11.getY());
               int var20 = (int)Math.floor(var17);
               int var21 = var3.isOnGround() && Math.abs(var20 - var19) <= 1 ? 0 : -1;

               for (int var22 = var21; var22 <= 0; var22++) {
                  for (int var23 = -1; var23 <= 1; var23++) {
                     for (int var24 = -1; var24 <= 1; var24++) {
                        Location var25 = var10.clone().add(var23, var22, var24);
                        Block var26 = var8.ak(var25);
                        if (this.ah(var26)
                           && var8.k(var2, var26)
                           && var8.a(var26, var2, var3, var4, false)
                           && var8.a(var2, var3, var4, var26, 1.0, false, false, true)) {
                           double var27 = var2.getEyeLocation().distance(var26.getLocation().add(0.5, 0.5, 0.5));
                           if (!(var27 > 4.5) && !(var27 < 0.5)) {
                              Block var29 = var8.a(var26, BlockFace.UP);
                              Block var30 = var8.a(var29, BlockFace.UP);
                              if (var29.getType().isAir() && var30.getType().isAir()) {
                                 Location var31 = var26.getLocation().add(0.5, 1.0, 0.5);
                                 double var32 = var26.getY() + 1.0;
                                 if (var8.a(var2, var3, var26, var5, var6) || var8.e(var32, var17)) {
                                    double var34 = var8.c(var31, var3);
                                    double var36 = var8.c(var31, var2);
                                    if (!(var34 < 1.0) && var8.j(var36, var2.getHealth() + Math.max(0.0, var2.getAbsorptionAmount()), var34)) {
                                       double var38 = Math.sqrt(var23 * var23 + var24 * var24);
                                       double var40 = var34 * 3.0 - var36 * 2.0 - var38;
                                       if (var40 > var15) {
                                          var15 = var40;
                                          var14 = var26;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               if (var14 != null && !(var15 < 1.0)) {
                  var8.a(var5, var4, var3, var6);
                  var8.o(var5, var6);
                  var5.dbH = var6 + 600L;
                  var5.dbI = var14.getLocation().add(0.5, 0.5, 0.5);
                  var8.c(var5, var14, var6);
                  var8.a(var2, Material.OBSIDIAN);
                  if (this.ah(var14)
                     && var8.k(var2, var14)
                     && var8.a(var14, var2, var3, var4, false)
                     && var8.a(var2, var3, var4, var14, 1.0, false, false, true)) {
                     var8.c(var1, var2, var14.getLocation().add(0.5, 0.5, 0.5), var5);
                     var14.setType(Material.OBSIDIAN);
                     var8.IH();
                     var2.swingMainHand();
                     var8.m(var2, Material.OBSIDIAN);
                     var9.BD().b(var2, () -> {
                        var8.v0(var2);
                        var5.daB = false;
                     }, 1L);
                     return true;
                  } else {
                     var5.dbH = 0L;
                     var5.dbI = null;
                     var8.n(var5);
                     var5.daB = false;
                     return false;
                  }
               } else {
                  return false;
               }
            }
         } else {
            return false;
         }
      }
   }

   boolean b(Player var1, Player var2, Vector var3) {
      rl var4 = this.cVN.HZ();
      if (var2 != null && var1 != null && var3 != null) {
         if (var3.lengthSquared() < 0.01) {
            return false;
         } else {
            Location var5 = var1.getLocation();
            Location var6 = var2.getLocation();
            if (var5 != null && var6 != null) {
               if (var6.getY() >= var5.getY() - 0.5) {
                  return false;
               } else {
                  Vector var7 = var6.toVector().subtract(var5.toVector());
                  var7.setY(0);
                  if (var7.lengthSquared() < 0.01) {
                     return false;
                  } else {
                     Vector var8 = var3.clone().setY(0).normalize();
                     Vector var9 = var7.clone().normalize();
                     double var10 = var8.dot(var9);
                     if (var10 < 0.5) {
                        return false;
                     } else {
                        double var12 = var4.h(var5, var6);
                        return var12 < 5.0;
                     }
                  }
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }
}
