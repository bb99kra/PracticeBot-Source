package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Locale;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;

public class sU implements Listener {
   private final PracticeBotPlugin deB;
   private final te deC;
   private final sW deD;
   private static final long deE = 250L;

   public sU(PracticeBotPlugin var1) {
      this.deB = var1;
      this.deC = var1.BH();
      this.deD = var1.Bt();
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onInventoryClick(InventoryClickEvent var1) {
      if (var1.getWhoClicked() instanceof Player var2) {
         Inventory var7 = var1.getInventory();
         InventoryHolder var4 = var7.getHolder();
         boolean var5 = var4 instanceof to || var4 instanceof tm || var4 instanceof tn || var4 instanceof tl || var4 instanceof tk;
         if (var5 && this.deC.b(var2, var7)) {
            var1.setCancelled(true);
         } else if (var5 && !this.deB.Bj()) {
            var1.setCancelled(true);
            var2.closeInventory();
            var2.sendMessage(this.deB.Bo());
         } else if (this.deB.Br()) {
            if (var5 && this.b(var1) && this.aA(var2)) {
               var1.setCancelled(true);
            } else {
               if (var4 instanceof tm || var4 instanceof tl || var4 instanceof tk || var4 instanceof tn) {
                  this.deB.BD().c(var2, () -> {
                     try {
                        var2.clearActiveItem();
                     } catch (Exception var2x) {
                     }
                  });
               }

               if (var4 instanceof to var11) {
                  this.a(var1, var2, var11);
               } else if (var4 instanceof tm var10) {
                  this.a(var1, var2, var10);
               } else if (var4 instanceof tn var9) {
                  this.a(var1, var2, var9);
               } else if (var4 instanceof tl var8) {
                  this.a(var1, var2, var8);
               } else {
                  if (var4 instanceof tk var6) {
                     this.a(var1, var2, var7, var6);
                  }
               }
            }
         }
      }
   }

   private void a(InventoryClickEvent var1, Player var2, to var3) {
      var1.setCancelled(true);
      int var4 = var1.getRawSlot();
      if (var4 >= 0 && var4 < var1.getInventory().getSize()) {
         sV var5 = this.deD.LO();
         tc var6 = var5 == null ? null : var5.cZ(var4);
         if (var3.Nd() || this.deC.b(var2, var6)) {
            String var7 = this.cX(var4);
            if (var7 != null) {
               this.a(var2, var6);
               switch (var7) {
                  case deF:
                  case deG:
                  case deH:
                     this.a(var2, var3, nN.NORMAL, deV);
                     break;
                  case deI:
                  case deJ:
                  case deK:
                     this.a(var2, var3, nN.CPVP, deW);
                     break;
                  case deL:
                  case deM:
                  case deN:
                     this.a(var2, var3, nN.MACE, deX);
                     break;
                  case deO:
                  case deP:
                  case deQ:
                     this.a(var2, var3, nN.CART, deY);
                     break;
                  case deR:
                  case deS:
                  case deT:
                     this.a(var2, var3, nN.UHC, deZ);
                     break;
                  case deU:
                     var2.closeInventory();
               }
            }
         }
      }
   }

   private void a(Player var1, to var2, nN var3, String var4) {
      if (var2.Nd()) {
         this.deC.e(var1, var3);
      } else {
         this.a(var1, var3, var4);
      }
   }

   private String cX(int var1) {
      sV var2 = this.deD.LO();
      if (var2 != null) {
         tc var3 = var2.cZ(var1);
         if (var3 != null) {
            String var4 = var3.Mu();
            if (var4 != null && !var4.isBlank() && !dfa.equalsIgnoreCase(var4)) {
               return var4;
            }

            return var3.getKey();
         }
      }
      return switch (var1) {
         case 10 -> deO;
         case 11 -> deF;
         default -> null;
         case 13 -> deL;
         case 15 -> deI;
         case 16 -> deR;
         case 22 -> deU;
      };
   }

   private void a(Player var1, nN var2, String var3) {
      if (!var1.hasPermission(var3) && !var1.hasPermission(this.deB.Bs().yK())) {
         var1.sendMessage(nY.cK(dfb));
      } else {
         this.deC.aI(var1);
         this.deB.BE().a(var1, var2);
      }
   }

   private void a(InventoryClickEvent var1, Player var2, tm var3) {
      var1.setCancelled(true);
      ud var4 = uk.Oa().getById(var3.Fq());
      if (var4 == null) {
         var2.closeInventory();
      } else {
         nM var5 = var4.ah(nM.class);
         if (var5 == null) {
            var2.closeInventory();
         } else {
            int var6 = var1.getRawSlot();
            if (var6 >= 0 && var6 < var1.getInventory().getSize()) {
               sV var7 = this.deD.LP();
               tc var8 = null;
               if (var7 != null) {
                  var8 = var7.cZ(var6);
               }

               if (var8 != null && this.deC.b(var2, var8)) {
                  String var9 = this.a(var8);
                  if (!var5.us() || var9.equals(deU) || var9.equals(dfc) || var9.equals(dfd) || var9.equals(dfe) || var9.equals(dff)) {
                     boolean var10 = false;
                     switch (var9) {
                        case deU:
                           var2.closeInventory();
                           return;
                        case dfc:
                           this.a(var2, var8);
                           this.deB.BE().a(var4, oi.MANUAL);
                           var2.closeInventory();
                           var2.playSound(var2.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.3F, 1.5F);
                           var2.sendMessage(this.deB.BE().j(var5));
                           return;
                        case dfd:
                        case dfe:
                           this.deC.c(var2, var4, var5, true);
                           return;
                        case dfg:
                        case dfh:
                           this.deC.b(var2, var4, var5, true);
                           return;
                        case dfi:
                        case dfj:
                           var5.bb(!var5.tN());
                           if (var5.tN()) {
                              var5.bd(false);
                              var5.be(false);
                           }

                           var10 = true;
                           break;
                        case dfk:
                        case dfl:
                           var5.bd(!var5.tX());
                           if (var5.tX()) {
                              var5.bb(false);
                              var5.be(false);
                              var5.bc(false);
                           }

                           var10 = true;
                           break;
                        case dfm:
                        case dfn:
                           var5.be(!var5.tY());
                           if (var5.tY()) {
                              var5.bb(false);
                              var5.bd(false);
                              var5.bc(false);
                           }

                           var10 = true;
                           break;
                        case dfo:
                        case dfp:
                           if (var1.isRightClick()) {
                              if (var5.tZ()) {
                                 var5.bk(!var5.ue());
                              }
                           } else {
                              var5.bf(!var5.tZ());
                              if (!var5.tZ()) {
                                 var5.bg(false);
                                 var5.bk(false);
                              }
                           }

                           var10 = true;
                           break;
                        case dfq:
                        case dfr:
                           if (var1.isRightClick()) {
                              var5.bn(!var5.uj());
                           } else {
                              var5.bg(!var5.ua());
                              if (var5.ua()) {
                                 var5.bf(true);
                              }
                           }

                           var10 = true;
                           break;
                        case dfs:
                        case dft:
                           var5.bh(!var5.ub());
                           var10 = true;
                        case dff:
                     }

                     if (var10) {
                        this.deB.BE().Cn().a(var4, var5);
                        this.deB.BE().b(var4, var5);
                        this.deC.a(var2, var4, var5, false);
                        this.deC.a(var2, var8, this.deB.Bs().yQ());
                     }
                  }
               }
            }
         }
      }
   }

   private void a(InventoryClickEvent var1, Player var2, tn var3) {
      var1.setCancelled(true);
      ud var4 = uk.Oa().getById(var3.Fq());
      if (var4 == null) {
         var2.closeInventory();
      } else {
         nM var5 = var4.ah(nM.class);
         if (var5 == null) {
            var2.closeInventory();
         } else {
            int var6 = var1.getRawSlot();
            if (var6 >= 0 && var6 < var1.getInventory().getSize()) {
               sV var7 = this.deD.LQ();
               tc var8 = null;
               if (var7 != null) {
                  var8 = var7.cZ(var6);
               }

               if (var8 != null && this.deC.b(var2, var8)) {
                  String var9 = this.a(var8);
                  boolean var10 = false;
                  switch (var9) {
                     case dfu:
                        this.deC.a(var2, var4, var5, true);
                        return;
                     case dfv:
                     case dfw:
                        var5.bc(!var5.tO());
                        if (var5.tO()) {
                           var5.bb(false);
                           var5.bd(false);
                           var5.be(false);
                        }

                        var10 = true;
                        break;
                     case dfx:
                     case dfy:
                        var5.t0(!var5.wu());
                        var10 = true;
                        break;
                     case dfz:
                     case dfA:
                        var5.t1(!var5.wv());
                        var10 = true;
                        break;
                     case dfB:
                     case dfC:
                        var5.u0(!var5.ww());
                        var5.cdV = false;
                        var5.cdY = null;
                        var10 = true;
                        break;
                     case dfD:
                     case dfE:
                        var5.u1(!var5.wx());
                        var10 = true;
                        break;
                     case dfF:
                     case dfG:
                        var5.v0(!var5.wy());
                        var10 = true;
                        break;
                     case dfH:
                     case dfI:
                        var5.v1(!var5.wz());
                        var10 = true;
                        break;
                     case dfJ:
                     case dfK:
                        this.deB.Bw().a(var2, var4, var5);
                        return;
                     case dfL:
                     case dfM:
                        var5.ce((var5.wL() + 1) % 4);
                        var10 = true;
                        break;
                     case dfN:
                     case dfO:
                        var5.cg((var5.wN() + 1) % 4);
                        var10 = true;
                        break;
                     case dfP:
                     case dfQ:
                        var5.ch((var5.wO() + 1) % 3);
                        var10 = true;
                        break;
                     case dfR:
                     case dfS:
                        var5.cf((var5.wM() + 1) % 3);
                        var10 = true;
                        break;
                     case dfT:
                     case dfU:
                        var5.w0(!var5.wA());
                        var10 = true;
                        break;
                     case dfV:
                     case dfW:
                        double var13 = var1.isShiftClick() ? 4.5 : var5.wC() + (var1.isRightClick() ? -0.5 : 0.5);
                        var5.t(var13);
                        var10 = true;
                        break;
                     case dfX:
                     case dfY:
                     case dfZ:
                     case dga:
                     case dgb:
                     case dgc:
                     case dgd:
                     case dge:
                        var5.cd((var5.wD() + 1) % 4);
                        var10 = true;
                     case dff:
                        break;
                     default:
                        if (var9.startsWith(dgf)) {
                        }
                  }

                  if (var10) {
                     this.deB.BE().b(var4, var5);
                     this.deC.b(var2, var4, var5, false);
                     this.deC.a(var2, var8, this.deB.Bs().yQ());
                  }
               }
            }
         }
      }
   }

   private void a(InventoryClickEvent var1, Player var2, tl var3) {
      int var4 = var1.getRawSlot();
      Inventory var5 = var1.getInventory();
      if (var4 >= var5.getSize()) {
         if (var1.isShiftClick()) {
            var1.setCancelled(true);
         }
      } else {
         var1.setCancelled(true);
         ud var6 = uk.Oa().getById(var3.Fq());
         if (var6 == null) {
            var2.closeInventory();
         } else {
            nM var7 = var6.ah(nM.class);
            if (var7 == null) {
               var2.closeInventory();
            } else if (var4 >= 0) {
               sV var8 = this.deD.LR();
               tc var9 = null;
               String var10 = null;
               if (var8 != null) {
                  var9 = var8.cZ(var4);
                  if (var9 != null) {
                     var10 = this.a(var9);
                  }
               }

               if (var10 == null) {
                  var10 = switch (var4) {
                     case 13 -> dgm;
                     default -> null;
                     case 20 -> dgk;
                     case 22 -> dgn;
                     case 24 -> dgg;
                     case 29 -> dgl;
                     case 31 -> dgh;
                     case 33 -> dgi;
                     case 35 -> dgj;
                     case 40 -> dgo;
                     case 44 -> dgp;
                     case 48 -> dfu;
                     case 50 -> deU;
                  };
               }

               if (var10 != null && this.deC.b(var2, var9)) {
                  boolean var11 = false;
                  boolean var12 = false;
                  tg var13 = null;
                  switch (var10) {
                     case deU:
                        qU var26 = this.deB.Bw();
                        if (var26 != null) {
                           var26.af(var2.getUniqueId());
                        }

                        if (this.deB.By() != null) {
                           this.deB.By().af(var2.getUniqueId());
                        }

                        if (this.deB.BA() != null) {
                           this.deB.BA().af(var2.getUniqueId());
                        }

                        if (this.deB.BC() != null) {
                           this.deB.BC().af(var2.getUniqueId());
                        }

                        var2.closeInventory();
                        return;
                     case dfu:
                        qU var25 = this.deB.Bw();
                        if (var25 != null) {
                           var25.af(var2.getUniqueId());
                        }

                        if (this.deB.By() != null) {
                           this.deB.By().af(var2.getUniqueId());
                        }

                        if (this.deB.BA() != null) {
                           this.deB.BA().af(var2.getUniqueId());
                        }

                        if (this.deB.BC() != null) {
                           this.deB.BC().af(var2.getUniqueId());
                        }

                        if (var7.tp() == nN.CPVP) {
                           this.deB.Bw().a(var2, var6, var7);
                        } else if (var7.tp() == nN.MACE && this.deB.By() != null) {
                           this.deB.By().a(var2, var6, var7);
                        } else if (var7.tp() == nN.CART && this.deB.BA() != null) {
                           this.deB.BA().a(var2, var6, var7);
                        } else if (var7.tp() == nN.UHC && this.deB.BC() != null) {
                           this.deB.BC().a(var2, var6, var7);
                        } else {
                           this.deC.a(var2, var6, var7, true);
                        }

                        return;
                     case dgq:
                     case dgg:
                        if (var7.uu()) {
                           if (var1.isLeftClick() || var1.isRightClick()) {
                              String var23 = vm.fu(var7.wa());
                              var7.bP(var23);
                              var7.bQ(var23);
                              var7.bW(var23);
                              var11 = true;
                              var13 = tg.MATERIAL;
                           }
                        } else {
                           var7.bO(var7.vY().equals(dgB) ? dgC : dgB);
                           var11 = true;
                           var13 = tg.MATERIAL;
                        }
                        break;
                     case dgr:
                     case dgm:
                        if (var7.uu()) {
                           if (var1.isRightClick()) {
                              var7.bP(vm.fu(var7.vZ()));
                              var11 = true;
                              var13 = tg.MATERIAL;
                           } else if (var1.isLeftClick()) {
                              var7.bR(vm.fr(var7.wb()));
                              var11 = true;
                              var13 = tg.ENCHANTMENT;
                           }
                        } else if (!var7.us() && !var7.ut()) {
                           var7.bR(var7.wb().equals(dgD) ? dgE : dgD);
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        } else {
                           var7.bR(ob.d(var7.tp(), var7.wb()));
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        }
                        break;
                     case dgs:
                     case dgn:
                        if (var7.uu()) {
                           if (var1.isRightClick()) {
                              var7.bQ(vm.fu(var7.wa()));
                              var11 = true;
                              var13 = tg.MATERIAL;
                           } else if (var1.isLeftClick()) {
                              var7.bS(vm.fr(var7.wc()));
                              var11 = true;
                              var13 = tg.ENCHANTMENT;
                           }
                        } else if (!var7.us() && !var7.ut()) {
                           var7.bS(var7.wc().equals(dgD) ? dgE : dgD);
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        } else {
                           var7.bS(ob.d(var7.tp(), var7.wc()));
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        }
                        break;
                     case dgt:
                     case dgh:
                        if (var7.uu()) {
                           if (var1.isRightClick()) {
                              var7.bV(vm.fu(var7.wf()));
                              var11 = true;
                              var13 = tg.MATERIAL;
                           } else if (var1.isLeftClick()) {
                              var7.bT(vm.fr(var7.wd()));
                              var11 = true;
                              var13 = tg.ENCHANTMENT;
                           }
                        } else if (!var7.us() && !var7.ut()) {
                           var7.bT(var7.wd().equals(dgD) ? dgE : dgD);
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        } else {
                           var7.bT(ob.d(var7.tp(), var7.wd()));
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        }
                        break;
                     case dgu:
                     case dgo:
                        if (var7.uu()) {
                           if (var1.isRightClick()) {
                              var7.bW(vm.fu(var7.wg()));
                              var11 = true;
                              var13 = tg.MATERIAL;
                           } else if (var1.isLeftClick()) {
                              var7.bU(vm.fr(var7.we()));
                              var11 = true;
                              var13 = tg.ENCHANTMENT;
                           }
                        } else if (!var7.us() && !var7.ut()) {
                           var7.bU(var7.we().equals(dgD) ? dgE : dgD);
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        } else {
                           var7.bU(ob.d(var7.tp(), var7.we()));
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        }
                        break;
                     case dgv:
                     case dgi:
                        if (var7.uu()) {
                           if (var1.isLeftClick() || var1.isRightClick()) {
                              var7.bV(vm.fu(var7.wf()));
                              var11 = true;
                              var13 = tg.MATERIAL;
                           }
                        } else {
                           var7.bV(var7.wf().equals(dgB) ? dgC : dgB);
                           var11 = true;
                           var13 = tg.MATERIAL;
                        }
                        break;
                     case dgw:
                     case dgj:
                        if (var7.us()) {
                           var7.br(!var7.uw());
                           var11 = true;
                           var13 = tg.ENCHANTMENT;
                        }
                        break;
                     case dgk:
                        ItemStack var22 = this.a(var1, var2);
                        if (var22 != null) {
                           var7.r(var22);
                           if (var7.uu() && var6.nv() && var6.jw() instanceof Player var27) {
                              this.deB.BE().Cn().f(var27, var7);
                              if (this.deB.BB() != null) {
                                 this.deB.BB().as(var27, var7);
                              }
                           } else if (var6.nv() && var6.jw() instanceof Player var18) {
                              this.deB.BE().Cn().b(var18, var7);
                           }

                           this.deC.c(var2, var6, var7, false);
                           this.deC.a(var2, tg.SWORD);
                        }

                        return;
                     case dgl:
                        if (!var7.uu()) {
                           if (var7.tp() == nN.NORMAL && var1.isShiftClick() && var1.isLeftClick()) {
                              boolean var21 = dgF.equalsIgnoreCase(var7.wi()) || !var7.ue() && (var7.tZ() || var7.ua());
                              if (var21) {
                                 int var17 = Math.max(1, this.deB.a(nN.NORMAL, dgG, 99));
                                 var7.bY(dgH);
                                 var7.cc(var17);
                                 var7.bf(false);
                                 var7.bg(false);
                                 var7.bk(false);
                              } else {
                                 var7.bY(dgF);
                                 var7.cc(0);
                                 var7.bk(false);
                              }

                              var11 = true;
                           } else if (!dgF.equalsIgnoreCase(var7.wi())) {
                              int var16 = this.deC.dh(var7.wj());
                              var7.cc(var16);
                              var7.bY(var16 > 0 ? dgH : dfa);
                              var11 = true;
                           }
                        }
                        break;
                     case dgp:
                     case dgx:
                     case dgy:
                     case dgz:
                     case dgA:
                        if (var7.uu()) {
                           this.r(var7);
                           var11 = true;
                           var12 = true;
                        } else if (var7.ut()) {
                           this.s(var7);
                           var11 = true;
                        }
                     case dff:
                  }

                  if (var11) {
                     if (var7.wP() && var6.nv() && var6.jw() instanceof Player var14) {
                        this.deB.Bv().r(var14, var7);
                     } else if (var7.us() && var6.nv() && var6.jw() instanceof Player var20 && this.deB.Bx() != null) {
                        this.deB.Bx().u(var20, var7);
                     } else if (var7.ut() && var6.nv() && var6.jw() instanceof Player var24) {
                        this.deB.BE().Cn().d(var24, var7);
                        if (this.deB.Bz() != null) {
                           this.deB.Bz().i(var24, var7);
                        }
                     } else if (var7.uu() && var6.nv() && var6.jw() instanceof Player var28) {
                        if (var12) {
                           this.deB.BE().Cn().e(var28, var7);
                        } else {
                           this.deB.BE().Cn().f(var28, var7);
                        }

                        if (this.deB.BB() != null) {
                           this.deB.BB().as(var28, var7);
                        }
                     } else {
                        this.deB.BE().Cn().a(var6, var7);
                     }

                     this.deC.c(var2, var6, var7, false);
                     if (var13 != null) {
                        this.deC.a(var2, var13);
                     } else {
                        this.deC.a(var2, var9, this.deB.Bs().yQ());
                     }
                  }
               }
            }
         }
      }
   }

   private String a(tc var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.Mu();
         if (var2 == null || var2.isBlank() || dfa.equalsIgnoreCase(var2)) {
            var2 = var1.getKey();
         }

         return var2 == null ? null : var2.toLowerCase(Locale.ROOT);
      }
   }

   private boolean a(Player var1, tc var2) {
      if (var2 != null && var2.Mw() != null && !var2.Mw().isBlank()) {
         this.deC.a(var1, var2, null);
         return true;
      } else {
         return false;
      }
   }

   private boolean b(InventoryClickEvent var1) {
      int var2 = var1.getRawSlot();
      return var2 >= 0 && var2 < var1.getView().getTopInventory().getSize();
   }

   private boolean aA(Player var1) {
      long var2 = System.currentTimeMillis();
      Long var4 = this.deB.BS().get(var1.getUniqueId());
      if (var4 != null && var2 - var4 < 250L) {
         return true;
      } else {
         this.deB.BS().put(var1.getUniqueId(), var2);
         return false;
      }
   }

   private boolean r(nM var1) {
      boolean var2 = false;
      String var3 = vm.fv(this.deB.a(nN.UHC, dgI, dgC));
      String var4 = vm.fv(this.deB.a(nN.UHC, dgJ, dgC));
      String var5 = vm.fv(this.deB.a(nN.UHC, dgK, dgC));
      String var6 = vm.fv(this.deB.a(nN.UHC, dgL, dgC));
      String var7 = vm.ft(this.deB.a(nN.UHC, dgM, dgN));
      String var8 = vm.ft(this.deB.a(nN.UHC, dgO, dgN));
      String var9 = vm.ft(this.deB.a(nN.UHC, dgP, dgN));
      String var10 = vm.ft(this.deB.a(nN.UHC, dgQ, dgN));
      String var11 = this.deB.a(nN.UHC, dgR, dgF);
      int var12 = Math.max(0, this.deB.a(nN.UHC, dgG, 0));
      if (!var3.equalsIgnoreCase(var1.vZ())) {
         var1.bP(var3);
         var2 = true;
      }

      if (!var4.equalsIgnoreCase(var1.wa())) {
         var1.bQ(var4);
         var2 = true;
      }

      if (!var5.equalsIgnoreCase(var1.wf())) {
         var1.bV(var5);
         var2 = true;
      }

      if (!var6.equalsIgnoreCase(var1.wg())) {
         var1.bW(var6);
         var2 = true;
      }

      if (!var7.equalsIgnoreCase(var1.wb())) {
         var1.bR(var7);
         var2 = true;
      }

      if (!var8.equalsIgnoreCase(var1.wc())) {
         var1.bS(var8);
         var2 = true;
      }

      if (!var9.equalsIgnoreCase(var1.wd())) {
         var1.bT(var9);
         var2 = true;
      }

      if (!var10.equalsIgnoreCase(var1.we())) {
         var1.bU(var10);
         var2 = true;
      }

      if (!var11.equalsIgnoreCase(var1.wi())) {
         var1.bY(var11);
         var2 = true;
      }

      if (var1.wj() != var12) {
         var1.cc(var12);
         var2 = true;
      }

      if (var1.wl() != null) {
         var1.r(null);
         var2 = true;
      }

      return var2;
   }

   private boolean s(nM var1) {
      boolean var2 = false;
      String var3 = this.deB.a(nN.CART, dgI, dgB);
      String var4 = this.deB.a(nN.CART, dgJ, dgB);
      String var5 = this.deB.a(nN.CART, dgK, dgB);
      String var6 = this.deB.a(nN.CART, dgL, dgB);
      String var7 = ob.e(nN.CART, this.deB.a(nN.CART, dgM, dgD));
      String var8 = ob.e(nN.CART, this.deB.a(nN.CART, dgO, dgD));
      String var9 = ob.e(nN.CART, this.deB.a(nN.CART, dgP, dgE));
      String var10 = ob.e(nN.CART, this.deB.a(nN.CART, dgQ, dgD));
      String var11 = this.deB.a(nN.CART, dgR, dgH);
      int var12 = Math.max(0, this.deB.a(nN.CART, dgG, 2));
      if (!var3.equalsIgnoreCase(var1.vZ())) {
         var1.bP(var3);
         var2 = true;
      }

      if (!var4.equalsIgnoreCase(var1.wa())) {
         var1.bQ(var4);
         var2 = true;
      }

      if (!var5.equalsIgnoreCase(var1.wf())) {
         var1.bV(var5);
         var2 = true;
      }

      if (!var6.equalsIgnoreCase(var1.wg())) {
         var1.bW(var6);
         var2 = true;
      }

      if (!var7.equalsIgnoreCase(var1.wb())) {
         var1.bR(var7);
         var2 = true;
      }

      if (!var8.equalsIgnoreCase(var1.wc())) {
         var1.bS(var8);
         var2 = true;
      }

      if (!var9.equalsIgnoreCase(var1.wd())) {
         var1.bT(var9);
         var2 = true;
      }

      if (!var10.equalsIgnoreCase(var1.we())) {
         var1.bU(var10);
         var2 = true;
      }

      if (!var11.equalsIgnoreCase(var1.wi())) {
         var1.bY(var11);
         var2 = true;
      }

      if (var1.wj() != var12) {
         var1.cc(var12);
         var2 = true;
      }

      if (var1.wl() != null) {
         var1.r(null);
         var2 = true;
      }

      return var2;
   }

   private ItemStack a(InventoryClickEvent var1, Player var2) {
      ItemStack var3 = var1.getCursor();
      if (var3 != null && !var3.getType().isAir()) {
         return this.z(var3);
      } else {
         int var4 = var1.getHotbarButton();
         if (var4 >= 0 && var4 < 9) {
            ItemStack var5 = var2.getInventory().getItem(var4);
            ItemStack var6 = this.z(var5);
            if (var6 != null) {
               return var6;
            }
         }

         return this.z(var2.getInventory().getItemInMainHand());
      }
   }

   private ItemStack z(ItemStack var1) {
      if (var1 != null && !var1.getType().isAir() && this.deB.BE().Cn().k(var1.getType())) {
         ItemStack var2 = var1.clone();
         var2.setAmount(1);
         return var2;
      } else {
         return null;
      }
   }

   private void a(InventoryClickEvent var1, Player var2, Inventory var3, tk var4) {
      int var5 = var1.getRawSlot();
      if (var5 < var3.getSize() && var5 >= 0) {
         ItemStack var6 = var1.getCursor();
         nN var7 = var4.tp();
         sV var8 = this.deD.LS();
         tc var9 = var8 == null ? null : var8.cZ(var5);
         if (this.deC.b(var2, var9)) {
            String var10 = this.cY(var5);
            if (var10 != null && var10.startsWith(dgS)) {
               var1.setCancelled(true);
               String var15 = this.ea(var10);
               if (var1.isRightClick()) {
                  if (var15 != null) {
                     this.deB.a(var7, var15, dgT, "");
                     this.deB.Bd();
                     this.deC.a(var3, var7);
                     this.deC.a(var2, var9, Sound.BLOCK_NOTE_BLOCK_BASS.name());
                     var2.sendMessage(nY.cK(dgU));
                  }
               } else if (var6 != null && !var6.getType().isAir()) {
                  TrimPattern var17 = this.deC.ab(var6);
                  if (var17 != null && var15 != null) {
                     String var18 = this.deB.BE().Cn().a(var17);
                     if (var18 != null) {
                        this.deB.a(var7, var15, dgT, var18);
                        this.deB.Bd();
                        this.deC.a(var3, var7);
                        this.deC.a(var2, var9, Sound.BLOCK_NOTE_BLOCK_PLING.name());
                        var2.sendMessage(nY.d(dgV, dgW, this.deC.eE(var18)));
                     }
                  } else {
                     var2.sendMessage(nY.cK(dgX));
                  }
               }
            } else if (var10 != null && var10.startsWith(dgY)) {
               var1.setCancelled(true);
               String var14 = this.eb(var10);
               if (var1.isRightClick()) {
                  if (var14 != null) {
                     this.deB.a(var7, var14, dgZ, "");
                     this.deB.Bd();
                     this.deC.a(var3, var7);
                     this.deC.a(var2, var9, Sound.BLOCK_NOTE_BLOCK_BASS.name());
                     var2.sendMessage(nY.cK(dha));
                  }
               } else if (var6 != null && !var6.getType().isAir()) {
                  TrimMaterial var16 = this.deC.ac(var6);
                  if (var16 != null && var14 != null) {
                     String var13 = this.deB.BE().Cn().a(var16);
                     if (var13 != null) {
                        this.deB.a(var7, var14, dgZ, var13);
                        this.deB.Bd();
                        this.deC.a(var3, var7);
                        this.deC.a(var2, var9, Sound.BLOCK_NOTE_BLOCK_PLING.name());
                        var2.sendMessage(nY.d(dhb, dgW, this.deC.eE(var13)));
                     }
                  } else {
                     var2.sendMessage(nY.cK(dhc));
                  }
               }
            } else if (var10 != null && var10.startsWith(dhd) && var10.endsWith(dhe) && var1.isShiftClick() && var1.isRightClick()) {
               var1.setCancelled(true);
               String var11 = this.ec(var10);
               String var12 = this.ed(var10);
               if (var11 != null && var12 != null) {
                  this.deB.a(var7, var11, dgT, "");
                  this.deB.a(var7, var12, dgZ, "");
                  this.deB.Bd();
                  this.deC.a(var3, var7);
                  this.deC.a(var2, var9, Sound.ENTITY_ITEM_BREAK.name());
                  var2.sendMessage(nY.cK(dhf));
               }
            } else if (dfu.equalsIgnoreCase(var10)) {
               var1.setCancelled(true);
               this.deB.Bd();
               this.deC.aL(var2);
            } else if (deU.equalsIgnoreCase(var10)) {
               var1.setCancelled(true);
               this.deB.Bd();
               var2.closeInventory();
               var2.sendMessage(nY.cK(dhg));
            } else {
               var1.setCancelled(true);
            }
         }
      }
   }

   private String cY(int var1) {
      sV var2 = this.deD.LS();
      tc var3 = var2 == null ? null : var2.cZ(var1);
      if (var3 != null && var3.Mu() != null && !var3.Mu().isBlank()) {
         return var3.Mu().toLowerCase(Locale.ROOT);
      } else if (var1 == this.deC.MI()) {
         return dhh;
      } else if (var1 == this.deC.MJ()) {
         return dhi;
      } else if (var1 == this.deC.MK()) {
         return dhj;
      } else if (var1 == this.deC.ML()) {
         return dhk;
      } else if (var1 == this.deC.MM()) {
         return dhl;
      } else if (var1 == this.deC.MN()) {
         return dhm;
      } else if (var1 == this.deC.MO()) {
         return dhn;
      } else if (var1 == this.deC.MP()) {
         return dho;
      } else if (var1 == this.deC.MQ()) {
         return dhp;
      } else if (var1 == this.deC.MR()) {
         return dhq;
      } else if (var1 == this.deC.MS()) {
         return dhr;
      } else if (var1 == this.deC.MT()) {
         return dhs;
      } else if (var1 == this.deC.MU()) {
         return dfu;
      } else {
         return var1 == this.deC.MV() ? deU : null;
      }
   }

   private String ea(String var1) {
      return switch (var1) {
         case dhh -> dgm;
         case dhi -> dht;
         case dhj -> dhu;
         case dhk -> dgo;
         default -> null;
      };
   }

   private String eb(String var1) {
      return switch (var1) {
         case dhl -> dgm;
         case dhm -> dht;
         case dhn -> dhu;
         case dho -> dgo;
         default -> null;
      };
   }

   private String ec(String var1) {
      return switch (var1) {
         case dhp -> dgm;
         case dhq -> dht;
         case dhr -> dhu;
         case dhs -> dgo;
         default -> null;
      };
   }

   private String ed(String var1) {
      return switch (var1) {
         case dhp -> dgm;
         case dhq -> dht;
         case dhr -> dhu;
         case dhs -> dgo;
         default -> null;
      };
   }
}
