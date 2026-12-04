package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCCloneEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.npc.templates.Template;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.api.trait.trait.MobType;
import com.sheldera.nexusnpc.api.trait.trait.Owner;
import com.sheldera.nexusnpc.api.trait.trait.PlayerFilter;
import com.sheldera.nexusnpc.api.trait.trait.Spawned;
import com.sheldera.nexusnpc.api.util.MemoryDataKey;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.AttributeTrait;
import com.sheldera.nexusnpc.core.trait.BoundingBoxTrait;
import com.sheldera.nexusnpc.core.trait.CurrentLocation;
import com.sheldera.nexusnpc.core.trait.EntityPoseTrait;
import com.sheldera.nexusnpc.core.trait.FollowTrait;
import com.sheldera.nexusnpc.core.trait.ForcefieldTrait;
import com.sheldera.nexusnpc.core.trait.Gravity;
import com.sheldera.nexusnpc.core.trait.HologramTrait;
import com.sheldera.nexusnpc.core.trait.HomeTrait;
import com.sheldera.nexusnpc.core.trait.LookClose;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import com.sheldera.nexusnpc.core.trait.PacketNPC;
import com.sheldera.nexusnpc.core.trait.ScoreboardTrait;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import com.sheldera.nexusnpc.core.trait.SkinLayers;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.nexusnpc.core.trait.TargetableTrait;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.Registry;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

final class ey {
   private static final DecimalFormat uw = new DecimalFormat(ey.Az);
   private static final Pattern ux = Pattern.compile(ey.LN, 2);
   private static final Pattern uy = Pattern.compile(ey.LO);
   private static final List<String> uz = Collections.unmodifiableList(Arrays.asList(ey.zC, ey.xQ, ey.HP, ey.HS));
   private final eD uA;
   private final eH uB;
   private final ev uC;
   private final eY uD;
   private eR uE;
   private final eK uF;
   private final fl uG;
   private final fn uH;
   private final fu uI;
   private final fI uJ;
   private final fx uK;
   private final fw uL;
   private final fd uM;
   private final fA uN;
   private final fH uO;
   private final Set<UUID> uP = ConcurrentHashMap.newKeySet();
   private final AtomicBoolean uQ = new AtomicBoolean();
   private final AtomicLong uR = new AtomicLong();
   private final AtomicBoolean uS = new AtomicBoolean();

   ey(fw var1, fI var2, eD var3, fx var4, ev var5, fd var6, eY var7, eK var8, fA var9, fl var10, eH var11, fH var12, fn var13, fu var14) {
      this.uL = var1;
      this.uJ = var2;
      this.uA = var3;
      this.uK = var4;
      this.uC = var5;
      this.uM = var6;
      this.uD = var7;
      this.uF = var8;
      this.uN = var9;
      this.uG = var10;
      this.uB = var11;
      this.uO = var12;
      this.uH = var13;
      this.uI = var14;
   }

   void a(eR var1) {
      this.uE = var1;
   }

   List<String> a(CommandSender var1) {
      return !this.c(var1) ? Collections.emptyList() : Arrays.asList(uT, uU, uV, uW, uX, uY, uZ);
   }

   List<String> a(CommandSender var1, String[] var2) {
      if (!this.c(var1) || var2.length < 2 || !var2[0].equalsIgnoreCase(uX)) {
         return Collections.emptyList();
      } else if (var2.length == 2) {
         return Arrays.asList(va, vb, vc, vd, ve, vf);
      } else {
         return var2.length == 3 && var2[1].equalsIgnoreCase(ve) ? Arrays.asList(vg, vh) : Collections.emptyList();
      }
   }

   Boolean b(CommandSender var1, String[] var2) {
      if (!var1.hasPermission(vi) && !var1.hasPermission(vi)) {
         this.a(var1, vj);
         return Boolean.TRUE;
      } else if (var2.length == 0 || var2[0].equalsIgnoreCase(uU) || var2[0].equalsIgnoreCase(uT)) {
         this.uI.g(var1, vk + this.uL.getDescription().getVersion());
         this.uI.g(var1, vl);
         this.uI.g(var1, vm);
         this.uI.g(var1, vn);
         return Boolean.TRUE;
      } else if (var2[0].equalsIgnoreCase(uZ)) {
         if (!this.uS.compareAndSet(false, true)) {
            this.a(var1, vo);
            return Boolean.TRUE;
         } else {
            this.uI.g(var1, this.prefix() + vp);
            this.uL.a(true, () -> {
               this.uS.set(false);
               this.uI.g(var1, this.prefix() + LM);
            });
            return Boolean.TRUE;
         }
      } else if (var2[0].equalsIgnoreCase(uV)) {
         eU var11 = this.uE.gs();
         this.uI.g(var1, this.p(vq));

         for (eS var13 : var11.gy()) {
            String var14 = var13.gw() == eT.PASS ? vr : (var13.gw() == eT.FAIL ? vs : (var13.gw() == eT.WARN ? vt : vu));
            this.uI.g(var1, vv + var14 + var13.name() + vw + this.i(var13.gv()));
         }

         this.uI.g(var1, vx + var11.gx() + vy + var11.gz());
         return Boolean.TRUE;
      } else if (var2[0].equalsIgnoreCase(uW)) {
         this.uI.g(var1, this.p(vz));
         List var10 = this.uB.w0(10);
         if (var10.isEmpty()) {
            this.uI.g(var1, vA);
            return Boolean.TRUE;
         } else {
            int var4 = 1;

            for (eI var6 : var10) {
               NPC var7 = null;

               try {
                  var7 = this.uJ.h(UUID.fromString(var6.gd()));
               } catch (IllegalArgumentException var9) {
               }

               String var8 = var7 == null ? var6.gd() : fI.s(var7);
               this.uI.g(var1, vB + var4++ + vC + this.i(var8) + vD + var6.gh() + vE);
            }

            return Boolean.TRUE;
         }
      } else if (var2[0].equalsIgnoreCase(uX)) {
         if (var2.length < 2) {
            this.uI.g(var1, this.p(vF));
            this.uI.g(var1, vG);
            this.uI.g(var1, vH);
            this.uI.g(var1, vI);
            return Boolean.TRUE;
         } else {
            if (var2[1].equalsIgnoreCase(vf)) {
               this.uH.i(var1);
            } else if (var2[1].equalsIgnoreCase(ve)) {
               if (var2.length < 3) {
                  this.a(var1, vJ);
               } else {
                  this.uH.f(var1, var2[2]);
               }
            } else if (var2[1].equalsIgnoreCase(vd)) {
               if (var1 instanceof Player && this.uH.j((Player)var1) != null) {
                  fr var3 = this.uH.j((Player)var1);
                  this.uI.g(var1, this.p(vK));
                  this.uI.g(var1, vL + var3.hq().name().toLowerCase(Locale.ROOT));
                  this.uI.g(var1, vM + var3.count() + vN + var3.ho() + vO + var3.gz());
                  this.uI.g(var1, vP + var3.hr().name().toLowerCase(Locale.ROOT));
               } else {
                  this.a(var1, vQ);
               }
            } else {
               this.uH.b(var1, var2[1], var2.length > 2 ? this.b(var2, 2) : "");
            }

            return Boolean.TRUE;
         }
      } else if (!var2[0].equalsIgnoreCase(uY)) {
         this.a(var1, vT);
         return Boolean.TRUE;
      } else if (!this.uQ.compareAndSet(false, true)) {
         this.a(var1, vR);
         return Boolean.TRUE;
      } else {
         this.uI.g(var1, this.prefix() + vS);
         this.uL.a(true, () -> this.b(var1));
         return Boolean.TRUE;
      }
   }

   private void b(CommandSender var1) {
      ArrayList var2 = new ArrayList();

      for (NPC var4 : NexusCoreAPI.il()) {
         var2.add(var4);
      }

      AtomicInteger var7 = new AtomicInteger(var2.size());
      Runnable var8 = () -> NexusCoreAPI.in().i(() -> {
         try {
            this.uL.hs();
            this.uL.hx();
            this.uI.g(var1, this.prefix() + LJ);
         } catch (Exception var6x) {
            this.uL.getLogger().log(Level.SEVERE, LK, (Throwable)var6x);
            this.a(var1, LL);
         } finally {
            this.uQ.set(false);
         }
      });
      if (var2.isEmpty()) {
         var8.run();
      } else {
         for (NPC var6 : var2) {
            this.b(var6, () -> {
               try {
                  if (var6.jw() != null) {
                     var6.a(DespawnReason.RELOAD);
                  }
               } finally {
                  if (var7.decrementAndGet() == 0) {
                     var8.run();
                  }
               }
            });
         }
      }
   }

   void a(CommandSender var1, ew var2, String[] var3) {
      String var4 = var2.name();
      switch (var4) {
         case vU:
            this.c(var1, var2, var3);
            break;
         case uT:
            this.c(var1, var3);
            break;
         case vV:
            this.d(var1, var3);
            break;
         case vW:
            this.uM.b(var1, 0);
            break;
         case vX:
            this.e(var1, var3);
            break;
         default:
            this.b(var1, var2);
      }
   }

   void a(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var2.name().equals(vY)) {
         this.a(var3, () -> {
            if (this.a(var1, var3, var2, true)) {
               this.uM.b(var1, var3);
            }
         });
      } else {
         this.a(var3, () -> {
            if (this.a(var2, var4)) {
               this.uG.a(var3, var1, LI + var2.name());
            }

            this.b(var1, var2, var3, var4);
         });
      }
   }

   private void b(CommandSender var1, ew var2, NPC var3, String[] var4) {
      String var5 = var2.name();
      switch (var5) {
         case vZ:
            this.h(var1, var2, var3, var4);
            break;
         case uW:
            this.a(var1, var3);
            break;
         case wa:
            this.i(var1, var2, var3, var4);
            break;
         case wb:
            this.j(var1, var2, var3, var4);
            break;
         case wc:
            this.a(var1, var3, var4);
            break;
         case wd:
            this.b(var1, var3, var4);
            break;
         case we:
            this.k(var1, var2, var3, var4);
            break;
         case wf:
            this.l(var1, var2, var3, var4);
            break;
         case wg:
            this.m(var1, var2, var3, var4);
            break;
         case wh:
            this.n(var1, var2, var3, var4);
            break;
         case wi:
            this.c(var1, var3, var4);
            break;
         case wj:
            this.o(var1, var2, var3, var4);
            break;
         case wk:
            this.p(var1, var2, var3, var4);
            break;
         case wl:
            this.d(var1, var3, var4);
            break;
         case wm:
            this.e(var1, var2, var3, var4);
            break;
         case wn:
            this.q(var1, var2, var3, var4);
            break;
         case wo:
            this.r(var1, var2, var3, var4);
            break;
         case wp:
            this.f(var1, var2, var3, var4);
            break;
         case wq:
            this.s(var1, var2, var3, var4);
            break;
         case wr:
            this.t(var1, var2, var3, var4);
            break;
         case ws:
            this.e(var1, var3, var4);
            break;
         case wt:
            this.w(var1, var2, var3, var4);
            break;
         case wu:
            this.u(var1, var2, var3, var4);
            break;
         case wv:
            this.v(var1, var2, var3, var4);
            break;
         case ww:
            this.f(var1, var3, var4);
            break;
         case wx:
            this.x(var1, var2, var3, var4);
            break;
         case wy:
            this.z(var1, var2, var3, var4);
            break;
         case wz:
            this.y(var1, var2, var3, var4);
            break;
         case wA:
            this.aa(var1, var2, var3, var4);
            break;
         case wB:
            this.g(var1, var3, var4);
            break;
         case wC:
            this.ab(var1, var2, var3, var4);
            break;
         case wD:
            this.ac(var1, var2, var3, var4);
            break;
         case wE:
            this.h(var1, var3, var4);
            break;
         case wF:
            this.c(var1, var2, var3, var4);
            break;
         case wG:
            this.ad(var1, var2, var3, var4);
            break;
         case wH:
            this.af(var1, var2, var3, var4);
            break;
         case wI:
            this.g(var1, var2, var3, var4);
            break;
         case wJ:
            this.i(var1, var3, var4);
            break;
         case wK:
            this.j(var1, var3, var4);
            break;
         case wL:
            this.ag(var1, var2, var3, var4);
            break;
         case wM:
            this.ah(var1, var2, var3, var4);
            break;
         case wN:
            this.ai(var1, var2, var3, var4);
            break;
         case wO:
            this.al(var1, var2, var3, var4);
            break;
         case wP:
            this.d(var1, var2, var3, var4);
            break;
         case wQ:
            this.am(var1, var2, var3, var4);
            break;
         case wR:
            this.an(var1, var2, var3, var4);
            break;
         default:
            this.b(var1, var2);
      }
   }

   boolean a(CommandSender var1, ew var2) {
      return this.c(var1) || var1.hasPermission(wS) || var1.hasPermission(var2.fO()) || var1.hasPermission(var2.fN());
   }

   boolean a(ew var1) {
      return var1.name().equals(vU) || var1.name().equals(uT) || var1.name().equals(vV) || var1.name().equals(vW) || var1.name().equals(vX);
   }

   private boolean a(ew var1, String[] var2) {
      String var3 = var1.name();
      if (!var3.equals(uW) && !var3.equals(vY) && !var3.equals(wh) && !var3.equals(wp) && !var3.equals(ws) && !var3.equals(wI) && !var3.equals(wJ)) {
         if (var2.length > 2) {
            String var4 = this.normalize(var2[2]);
            if (var4.equals(vV) || var4.equals(wT) || var4.equals(wU) || var4.equals(wV)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   boolean h(String var1) {
      return this.s(var1) != null;
   }

   List<String> b(CommandSender var1, ew var2, String[] var3) {
      String var4 = var2.name();
      int var5 = var3.length - 1;
      if (var4.equals(uT) && var5 == 1) {
         ArrayList var26 = new ArrayList<>(this.uC.fK());
         var26.addAll(Arrays.asList(wW, wX, wY, wZ, xa, xb, xc));
         return var26;
      } else if (var4.equals(we) && var5 == 2) {
         return Arrays.asList(we, xd, xe);
      } else if (var4.equals(wr) && var5 == 2) {
         return Arrays.asList(xf, xg, xh);
      } else if (var4.equals(wf) && var5 == 2) {
         ArrayList var25 = new ArrayList<>(Arrays.asList(xi, xj, xk));

         for (Player var48 : Bukkit.getOnlinePlayers()) {
            var25.add(var48.getName());
         }

         return var25;
      } else {
         if (var4.equals(wC)) {
            if (var5 == 2) {
               return Arrays.asList(xl, xm, xn, xo);
            }

            if (var5 == 3) {
               return Arrays.asList(xl, xp, xq, xm);
            }
         }

         if (var4.equals(wx)) {
            if (var5 >= 2 && var5 <= 4) {
               return Arrays.asList(xr, xs, xt, xl);
            }

            if (var5 == 5) {
               return this.fV();
            }

            if (var5 == 6 && var1 instanceof Player) {
               return Collections.singletonList(xu);
            }
         }

         if (var4.equals(vZ)) {
            return this.c(var3, var5);
         } else {
            if (var4.equals(wb)) {
               if (var5 == 2) {
                  return Arrays.asList(vV, uZ, xv);
               }

               if (var5 == 3 && var3.length > 2) {
                  if (var3[2].equalsIgnoreCase(uZ)) {
                     return Arrays.asList(xw, xx, xy);
                  }

                  if (var3[2].equalsIgnoreCase(xv)) {
                     ArrayList var24 = new ArrayList();

                     for (Template var47 : this.uL.io().nD()) {
                        var24.add(var47.nC().getKey());
                     }

                     return var24;
                  }
               }
            }

            if (var4.equals(wg)) {
               if (var5 == 2) {
                  return Arrays.asList(vV, xz, xA, wB, xB, xC);
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(xC)) {
                  return Arrays.asList(xD, xE, xF, xG);
               }

               if (var5 == 3 && var3.length > 2 && (var3[2].equalsIgnoreCase(xA) || var3[2].equalsIgnoreCase(wB))) {
                  return Arrays.asList(wW, wX, wY);
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(xz)) {
                  return Arrays.asList(xH, xI, xJ);
               }

               if (var5 == 4 && var3.length > 2 && var3[2].equalsIgnoreCase(xA)) {
                  return Arrays.asList(xH, xI, xJ);
               }
            }

            if (var4.equals(wm)) {
               if (var5 == 2) {
                  return Arrays.asList(wV, vV, xz, xK, wB, xL, wU, xB);
               }

               if (var5 == 3 && var3.length > 2) {
                  String var6 = this.normalize(var3[2]);
                  if (var6.equals(wV) || var6.equals(vV) || var6.equals(xz) || var6.equals(wU) || var6.equals(xB)) {
                     return Arrays.asList(xM, xN, xO);
                  }

                  if (var6.equals(xK) || var6.equals(wB) || var6.equals(xL)) {
                     return Arrays.asList(xM, xN, xO);
                  }
               }

               if (var5 == 4 && var3.length > 3 && var3[2].equalsIgnoreCase(xz)) {
                  ArrayList var23 = new ArrayList();

                  for (eO var55 : eO.values()) {
                     var23.add(var55.name().toLowerCase(Locale.ROOT));
                  }

                  return var23;
               }

               if ((var5 == 4 || var5 == 5)
                  && var3.length > 3
                  && (var3[2].equalsIgnoreCase(xK) || var3[2].equalsIgnoreCase(wB) || var3[2].equalsIgnoreCase(xL))) {
                  eG var11 = eG.parse(var3[3]);
                  NPC var7 = this.uJ.bi(var3[1]).hN();
                  if (var11 != null && var7 != null) {
                     ArrayList var45 = new ArrayList();

                     for (eN var54 : this.uF.d(var7, var11).gk()) {
                        var45.add(var54.id());
                     }

                     return var45;
                  }
               }

               if (var5 == 6 && var3.length > 2 && var3[2].equalsIgnoreCase(xK)) {
                  return Arrays.asList(xP, xQ);
               }
            }

            if (var4.equals(wp)) {
               if (var5 == 2) {
                  return Arrays.asList(vV, xR, xS, xT, xU, xV);
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(xV)) {
                  fJ var12 = this.uJ.bi(var3[1]);
                  if (var12.hN() != null) {
                     ArrayList var34 = new ArrayList();

                     for (fm var50 : this.uG.h(var12.hN())) {
                        var34.add(Long.toString(var50.hl()));
                     }

                     return var34;
                  }
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(xR)) {
                  return Arrays.asList(xW, xX, xY);
               }
            }

            if (var4.equals(wI)) {
               if (var5 == 2) {
                  return Arrays.asList(xZ, xA, xz, xB);
               }

               if (var5 == 3) {
                  ArrayList var22 = new ArrayList();

                  for (Player var43 : Bukkit.getOnlinePlayers()) {
                     var22.add(var43.getName());
                  }

                  return var22;
               }

               if (var5 == 4) {
                  return Arrays.asList(ya, yb, yc, yd, ye);
               }

               if (var5 == 5 && var3.length > 2 && var3[2].equalsIgnoreCase(xz)) {
                  return Arrays.asList(wW, yf, xa, yg);
               }
            }

            if (var4.equals(wj)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, yh, yi, yj, yk);
               }

               if (var5 == 3 && var3.length > 2) {
                  if (var3[2].equalsIgnoreCase(yh)) {
                     ArrayList var21 = new ArrayList<>(Collections.singletonList(yl));

                     for (Player var42 : Bukkit.getOnlinePlayers()) {
                        var21.add(var42.getName());
                     }

                     return var21;
                  }

                  if (var3[2].equalsIgnoreCase(yj)) {
                     return Arrays.asList(ym, yn, wX, wY, xa);
                  }

                  if (var3[2].equalsIgnoreCase(yk)) {
                     return uz;
                  }
               }
            }

            if (var4.equals(wk)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, yo, yp, yq, yr, ys, yt);
               }

               if (var5 == 3 && var3.length > 2) {
                  if (var3[2].equalsIgnoreCase(yq) || var3[2].equalsIgnoreCase(yr)) {
                     return Arrays.asList(ym, wW, wX, wZ, yu);
                  }

                  if (var3[2].equalsIgnoreCase(ys)) {
                     return Arrays.asList(ym, yv, yw, yx, yy);
                  }

                  if (var3[2].equalsIgnoreCase(yt)) {
                     return Arrays.asList(ym, xl, yw, yx);
                  }
               }
            }

            if (var4.equals(wq)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, yo, yp, yz, wD, yq, yr, yA);
               }

               if (var5 == 3 && var3.length > 2) {
                  if (var3[2].equalsIgnoreCase(wD)) {
                     return Arrays.asList(ym, yy, wW, yn, wX);
                  }

                  if (var3[2].equalsIgnoreCase(yq) || var3[2].equalsIgnoreCase(yr)) {
                     return Arrays.asList(ym, yy, wW, wX, wZ);
                  }

                  if (var3[2].equalsIgnoreCase(yA)) {
                     return Arrays.asList(yz, xl);
                  }
               }

               if ((var5 == 4 || var5 == 5) && var3.length > 2 && var3[2].equalsIgnoreCase(yA)) {
                  return Arrays.asList(xl, yx, yB, wW);
               }
            }

            if (var4.equals(wn)) {
               if (var5 == 2) {
                  return Arrays.asList(vV, xz, yC, xA, wB, xB, yD, yE);
               }

               if (var5 == 3 && var3.length > 2) {
                  String var13 = this.normalize(var3[2]);
                  if (var13.equals(wB) || var13.equals(xA) || var13.equals(yC)) {
                     return Arrays.asList(wW, wX, wY);
                  }

                  if (var13.equals(yD)) {
                     return Arrays.asList(ym, yx, yF, yy);
                  }

                  if (var13.equals(yE)) {
                     return Arrays.asList(ym, yG, yH, yI);
                  }

                  if (var13.equals(xz)) {
                     return Arrays.asList(xI, yJ, yK);
                  }
               }

               if (var5 == 4 && var3.length > 2 && (var3[2].equalsIgnoreCase(xA) || var3[2].equalsIgnoreCase(yC))) {
                  return Arrays.asList(xI, yJ, yK);
               }
            }

            if (var4.equals(wo)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, yL, xA, yj, yM, ve, yN, xB);
               }

               if (var5 == 3 && var3.length > 2) {
                  if (var3[2].equalsIgnoreCase(yj)) {
                     return Arrays.asList(yO, wZ, yu, yG, yH);
                  }

                  if (var3[2].equalsIgnoreCase(yM)) {
                     return Arrays.asList(yP, xF, yQ, yR);
                  }

                  if (var3[2].equalsIgnoreCase(ve) || var3[2].equalsIgnoreCase(yN)) {
                     return Arrays.asList(wJ, yS);
                  }

                  if (var3[2].equalsIgnoreCase(xA)) {
                     return Arrays.asList(xr, xs, xt, xl);
                  }
               }

               if (var5 >= 4 && var5 <= 5 && var3.length > 2 && var3[2].equalsIgnoreCase(xA)) {
                  return Arrays.asList(xr, xs, xt, xl);
               }

               if (var5 == 6 && var3.length > 2 && var3[2].equalsIgnoreCase(xA)) {
                  return this.fV();
               }
            }

            if (var4.equals(wu)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, yT);
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(yT)) {
                  return Arrays.asList(xD, xF, yQ, yR);
               }
            }

            if (var4.equals(wv)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, yU, yV, yW, yX, yY, yZ, za, zb, zc, zd, ze, zf, zg, zh);
               }

               if (var5 == 3) {
                  if (var3.length > 2 && var3[2].equalsIgnoreCase(zh)) {
                     return Arrays.asList(ym, yG, yH, yI, zi);
                  }

                  return uz;
               }
            }

            if (var4.equals(wz)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, xA, zj);
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(xA)) {
                  ArrayList var20 = new ArrayList();

                  for (Player var41 : Bukkit.getOnlinePlayers()) {
                     var20.add(var41.getName());
                  }

                  return var20;
               }
            }

            if (var4.equals(wH)) {
               if (var5 == 2) {
                  return Arrays.asList(wT, zg, zk, zl, zm, yz);
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(zg)) {
                  return uz;
               }

               if (var5 == 3 && var3.length > 2 && (var3[2].equalsIgnoreCase(zk) || var3[2].equalsIgnoreCase(zl) || var3[2].equalsIgnoreCase(zm))) {
                  return Arrays.asList(ym, zn, zo, zp, zq);
               }
            }

            if (var4.equals(wy)) {
               if (var5 == 2) {
                  return Arrays.asList(zr, zs, yi, zt, zu, wT);
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(zt)) {
                  return uz;
               }

               if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(zu)) {
                  return Arrays.asList(ym, yy, wW, yn, wX);
               }

               if (var5 >= 3 && var5 <= 5 && var3.length > 2 && var3[2].equalsIgnoreCase(zs)) {
                  return Arrays.asList(xr, xs, xt, xl);
               }

               if (var5 == 6 && var3.length > 2 && var3[2].equalsIgnoreCase(zs)) {
                  return this.fV();
               }
            }

            if (var4.equals(wA) && var5 == 2) {
               return this.a(var3);
            } else if (var4.equals(wF) && var5 == 2) {
               return Arrays.asList(wV, vY, wT);
            } else {
               if (var4.equals(wR)) {
                  if (var5 == 2) {
                     return Arrays.asList(vV, xz, wB, xB, zv, zt);
                  }

                  if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(zv)) {
                     return Arrays.asList(zw, wQ, zx);
                  }

                  if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(zt)) {
                     return uz;
                  }

                  if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(xz)) {
                     return Arrays.asList(zr, xr, xs, xl);
                  }

                  if (var5 >= 4 && var5 <= 5 && var3.length > 2 && var3[2].equalsIgnoreCase(xz) && !var3[3].equalsIgnoreCase(zr)) {
                     return Arrays.asList(xr, xs, xt, xl);
                  }

                  if (var5 == 6 && var3.length > 2 && var3[2].equalsIgnoreCase(xz)) {
                     return this.fV();
                  }

                  if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(wB)) {
                     return Arrays.asList(wW, wX, wY, wZ, xa);
                  }
               }

               if (var4.equals(wQ)) {
                  if (var5 == 2) {
                     return Arrays.asList(wT, yo, yp, zy, yM, yS, zt, wc);
                  }

                  if (var5 == 3 && var3.length > 2) {
                     if (var3[2].equalsIgnoreCase(yS) || var3[2].equalsIgnoreCase(zt)) {
                        return uz;
                     }

                     if (var3[2].equalsIgnoreCase(yM)) {
                        return Arrays.asList(ym, xF, zz, yQ);
                     }

                     if (var3[2].equalsIgnoreCase(wc)) {
                        return Arrays.asList(vV, zA, xB);
                     }

                     if (var3[2].equalsIgnoreCase(yo) || var3[2].equalsIgnoreCase(zy)) {
                        return Arrays.asList(wZ, yu, yG, yH, yI);
                     }
                  }

                  if (var5 == 4 && var3.length > 2 && (var3[2].equalsIgnoreCase(yo) || var3[2].equalsIgnoreCase(zy))) {
                     return Arrays.asList(wX, wZ, yu, yG, yH);
                  }
               }

               if (var4.equals(wa)) {
                  if (var5 == 2) {
                     return Arrays.asList(vV, xA);
                  }

                  if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(xA)) {
                     return this.fT();
                  }

                  if (var5 == 4 && var3.length > 2 && var3[2].equalsIgnoreCase(xA)) {
                     return Arrays.asList(ym, xl, yy, wW, wX, zB);
                  }
               } else {
                  if (var4.equals(wh)) {
                     return Collections.emptyList();
                  }

                  if (!var4.equals(wd) && !var4.equals(wE) && !var4.equals(wK)) {
                     if (var4.equals(wl) && var5 == 2) {
                        ArrayList var19 = new ArrayList<>(Arrays.asList(xD, zC, xQ));

                        for (ChatColor var53 : ChatColor.values()) {
                           if (var53.isColor()) {
                              var19.add(var53.name().toLowerCase(Locale.ROOT));
                           }
                        }

                        return var19;
                     }

                     if (var4.equals(wG) && var5 == 2) {
                        ArrayList var18 = new ArrayList<>(Arrays.asList(xi, zD, zE, zF));

                        for (Player var39 : Bukkit.getOnlinePlayers()) {
                           var18.add(var39.getName());
                        }

                        return var18;
                     }

                     if (var4.equals(wG) && var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(zF)) {
                        return Arrays.asList(wT, zG, zH, zI, zJ, zK, zL);
                     }

                     if (var4.equals(wG) && var5 == 4 && var3.length > 3 && var3[2].equalsIgnoreCase(zF) && !var3[3].equalsIgnoreCase(wT)) {
                        return uz;
                     }

                     if (var4.equals(wM) && var5 == 2) {
                        ArrayList var17 = new ArrayList();

                        for (EntityType var10 : EntityType.values()) {
                           var17.add(var10.name().toLowerCase(Locale.ROOT));
                        }

                        return var17;
                     }

                     if (var4.equals(wN) && var5 == 2) {
                        return Arrays.asList(zG, zM, zN, yh, zO);
                     }

                     if (var4.equals(wN) && var5 == 3 && var3.length > 2 && (var3[2].equalsIgnoreCase(yh) || var3[2].equalsIgnoreCase(zO))) {
                        return Arrays.asList(xz, wB, vV);
                     }

                     if (var4.equals(wN) && var5 == 4 && var3.length > 3 && var3[2].equalsIgnoreCase(yh)) {
                        ArrayList var16 = new ArrayList();

                        for (Player var8 : Bukkit.getOnlinePlayers()) {
                           var16.add(var8.getName());
                        }

                        return var16;
                     }

                     if (var4.equals(wN) && var5 == 4 && var3.length > 3 && var3[2].equalsIgnoreCase(zO)) {
                        return Arrays.asList(zP, zQ, zR);
                     }

                     if (var4.equals(wO) && var5 == 2) {
                        return Arrays.asList(ym, zS, zT, yG, yH, yI, zi);
                     }

                     if (var4.equals(wP)) {
                        if (var5 == 2) {
                           return Arrays.asList(wT, zU, zV, xB);
                        }

                        if (var5 == 3 && var3.length > 2 && var3[2].equalsIgnoreCase(zU)) {
                           return Arrays.asList(zW, xB);
                        }

                        if (var5 == 3 && var3.length > 2 && (var3[2].equalsIgnoreCase(zV) || var3[2].equalsIgnoreCase(xB))) {
                           return Arrays.asList(zX, zY, zZ, Aa, Ab, Ac, Ad, Ae, zU, zG);
                        }

                        if (var5 == 4 && var3.length > 2 && var3[2].equalsIgnoreCase(zV)) {
                           return this.uO.hE();
                        }

                        if (var5 == 5 && var3.length > 2 && var3[2].equalsIgnoreCase(zV)) {
                           return Arrays.asList(Af, Ag);
                        }
                     } else {
                        if (var4.equals(wL) && var5 == 2) {
                           return Arrays.asList(ym, wZ, yu, yG, yH);
                        }

                        if (var4.equals(wt) && var5 == 2) {
                           return Arrays.asList(xD, xF, yQ, yR, Ah);
                        }

                        if (var4.equals(wD) && var5 == 2) {
                           return Arrays.asList(ym, yy, wW, wX);
                        }

                        if (var4.equals(vU)) {
                           if (var5 == 1) {
                              return Arrays.asList(xe, xw, xx);
                           }

                           if (var5 == 2) {
                              return this.fU();
                           }

                           if (var5 == 3 && !(var1 instanceof Player)) {
                              return this.fV();
                           }

                           if (var5 >= 4 && var5 <= 6 && !(var1 instanceof Player)) {
                              return Arrays.asList(xl, xr, xs, xt);
                           }
                        } else if (var4.equals(vV)) {
                           if (var5 == 1) {
                              ArrayList var14 = new ArrayList<>(Arrays.asList(wW, wX, wY));
                              var14.addAll(this.fU());
                              return var14;
                           }

                           if (var5 == 2 && var3.length > 1 && this.q(var3[1]) != null) {
                              return this.fU();
                           }

                           if (var5 == 2 || var5 == 3) {
                              return Arrays.asList(Ai, Aj, wr, Ak);
                           }
                        } else if (var4.equals(vX)) {
                           if (var5 == 1) {
                              ArrayList var15 = new ArrayList<>(Arrays.asList(yu, yG, yH, yI));
                              var15.addAll(this.fU());
                              return var15;
                           }

                           if (var5 == 2 && var3.length > 1 && this.m(var3[1]) != null) {
                              return this.fU();
                           }

                           if (var5 == 2 || var5 == 3) {
                              return Arrays.asList(Al, Am, Ai, Aj);
                           }
                        }
                     }
                  } else if (var5 == 2) {
                     return uz;
                  }
               }

               return Collections.emptyList();
            }
         }
      }
   }

   private boolean a(CommandSender var1, NPC var2, ew var3, boolean var4) {
      if (!this.a(var1, var3)) {
         this.a(var1, An);
         return false;
      } else if (var4 && !this.c(var1)) {
         Owner var5 = var2.n(Owner.class);
         if (var5 != null && var5.isOwnedBy(var1)) {
            return true;
         } else if (!(var1 instanceof ConsoleCommandSender) && !var1.hasPermission(Ao)) {
            this.a(var1, Ap);
            return false;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private boolean c(CommandSender var1) {
      return var1.hasPermission(vi) || var1.hasPermission(vi);
   }

   private void a(CommandSender var1, NPC var2) {
      eI var3 = this.uB.c(var2);
      this.uI.g(var1, this.p(fI.s(var2) + Aq));
      this.uI.g(var1, Ar + var3.gh() + As + var3.gc() + At + var3.ge() + Au);
      this.uI.g(var1, Av + var3.ga());
      this.uI.g(var1, Aw + var3.gf());
      this.uI.g(var1, Ax + var3.gg() + Ay + new DecimalFormat(Az).format(var3.gb()) + AA);
   }

   private void c(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (this.a(var1, var3, var2, true)) {
         ShopTrait var5 = var3.l(ShopTrait.class);
         ja var6 = var5.getDefaultShop();
         String var7 = var4.length > 2 ? this.normalize(var4[2]) : wV;
         if (!var7.equals(wT)) {
            if (!(var1 instanceof Player var11)) {
               this.a(var1, AG);
            } else if (var7.equals(wV)) {
               this.a(var1, () -> var6.display(var11));
            } else if (var7.equals(vY)) {
               if (!var6.c(var3, var1)) {
                  this.a(var1, AH);
               } else {
                  this.a(var1, () -> var6.a(var5, var11));
               }
            } else {
               this.b(var1, var2);
            }
         } else {
            int var8 = 0;

            for (je var10 : var6.qL()) {
               var8 += var10.qW().size();
            }

            this.uI.g(var1, this.p(fI.s(var3) + AB));
            this.a(var1, AC, var6.getTitle().isEmpty() ? ym : var6.getTitle());
            this.a(var1, AD, String.valueOf(var6.qL().size()));
            this.a(var1, AE, String.valueOf(var8));
            this.a(var1, AF, var6.qN().name().toLowerCase(Locale.ROOT));
         }
      }
   }

   private void d(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (this.a(var1, var3, var2, true)) {
         String var5 = var4.length > 2 ? this.normalize(var4[2]) : wT;
         if (var5.equals(wT)) {
            this.uI.g(var1, this.p(fI.s(var3) + AI));
            String var14 = this.uO.o(var3);
            this.uI.g(var1, AJ + (this.uO.bg(AK) ? AL : AM) + (var14.isEmpty() ? "" : AN + this.i(var14)));

            for (String var17 : this.uO.hE()) {
               this.uI.g(var1, vB + var17 + AO + (this.uO.bg(var17) ? AL : AP));
            }

            for (Equipment$EquipmentSlot var10 : Equipment$EquipmentSlot.values()) {
               String var11 = this.uO.b(var3, var10);
               if (!var11.isEmpty()) {
                  this.uI.g(var1, vB + this.a(var10) + AQ + this.i(var11));
               }
            }
         } else if (var5.equals(zU)) {
            if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               if (var4[3].equalsIgnoreCase(xB)) {
                  this.uO.n(var3);
                  this.a(var1, var3, AR);
               } else if (this.uO.f(var3, var4[3])) {
                  this.a(var1, var3, AS + this.i(var4[3]) + AT);
               } else {
                  this.a(var1, AU + this.i(var4[3]) + AV);
               }
            }
         } else if (var5.equals(zV)) {
            if (var4.length < 6) {
               this.b(var1, var2);
            } else {
               Equipment$EquipmentSlot var13 = this.t(var4[3]);
               if (var13 == null) {
                  this.a(var1, AW);
               } else {
                  if (this.uO.a(var3, var13, var4[4], this.b(var4, 5))) {
                     this.a(var1, var3, this.a(var13) + AX + this.i(var4[4]) + AY + this.i(this.b(var4, 5)) + AT);
                  } else {
                     this.a(var1, AZ);
                  }
               }
            }
         } else if (!var5.equals(xB)) {
            this.b(var1, var2);
         } else if (var4.length < 4) {
            this.b(var1, var2);
         } else if (!var4[3].equalsIgnoreCase(zG)) {
            if (var4[3].equalsIgnoreCase(zU)) {
               this.uO.n(var3);
               this.a(var1, var3, AR);
            } else {
               Equipment$EquipmentSlot var12 = this.t(var4[3]);
               if (var12 == null) {
                  this.a(var1, Bb);
               } else {
                  this.uO.a(var3, var12);
                  this.a(var1, var3, this.a(var12) + Bc);
               }
            }
         } else {
            this.uO.n(var3);

            for (Equipment$EquipmentSlot var9 : Equipment$EquipmentSlot.values()) {
               this.uO.a(var3, var9);
            }

            this.a(var1, var3, Ba);
         }
      }
   }

   private void e(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length >= 3 && !var4[2].equalsIgnoreCase(wV)) {
         String var14 = this.normalize(var4[2]);
         eG var6 = var4.length > 3 ? eG.parse(var4[3]) : null;
         if (var6 == null) {
            this.a(var1, Be);
         } else if (this.a(var1, var3, var2, true)) {
            if (var14.equals(vV)) {
               eM var17 = this.uF.d(var3, var6);
               this.uI.g(var1, this.p(fI.s(var3) + Bf + var6.name().toLowerCase(Locale.ROOT) + Bg));
               if (var17.gk().isEmpty()) {
                  this.uI.g(var1, Bh);
               } else {
                  for (eN var23 : var17.gk()) {
                     this.uI
                        .g(
                           var1,
                           Bi
                              + var23.id()
                              + Bj
                              + var23.gp().name().toLowerCase(Locale.ROOT)
                              + (var23.value().isEmpty() ? "" : Bk + this.i(var23.value()))
                              + Bl
                              + (var23.I().isEmpty() ? Bm : var23.I())
                              + (var23.gm().isEmpty() ? "" : Bn + var23.gm())
                        );
                  }
               }
            } else if (var14.equals(wU)) {
               eQ var16 = this.uF.a(this.uF.d(var3, var6));
               if (var16.gq().isEmpty() && var16.gr().isEmpty()) {
                  this.a(var1, var3, Bo);
               } else {
                  for (String var21 : var16.gq()) {
                     this.uI.g(var1, Bp + this.i(var21));
                  }

                  for (String var22 : var16.gr()) {
                     this.uI.g(var1, Bq + this.i(var22));
                  }
               }
            } else if (var14.equals(xB)) {
               this.uF.a(var3, var6);
               this.a(var1, var3, Br + var6.name().toLowerCase(Locale.ROOT) + Bs);
            } else if (var14.equals(xz)) {
               if (var4.length < 5) {
                  this.b(var1, var2);
               } else {
                  eO var15;
                  try {
                     var15 = eO.valueOf(this.normalize(var4[4]).toUpperCase(Locale.ROOT));
                  } catch (IllegalArgumentException var11) {
                     this.a(var1, Bt + this.i(var4[4]) + Bu);
                     return;
                  }

                  String var8 = this.b(var4, 5);
                  if (var8.isEmpty() && var15 != eO.END && var15 != eO.OPEN_SHOP && var15 != eO.LOOP) {
                     this.a(var1, Bv);
                  } else {
                     try {
                        eN var9 = this.uF.a(var3, var6, var15, var8);
                        this.a(var1, var3, Bw + var15.name().toLowerCase(Locale.ROOT) + Bx + var9.id() + AT);
                     } catch (IllegalStateException | IllegalArgumentException var10) {
                        this.a(var1, var10.getMessage());
                     }
                  }
               }
            } else if (!var14.equals(wB) && !var14.equals(xL)) {
               if (!var14.equals(xK)) {
                  this.b(var1, var2);
               } else if (var4.length < 6) {
                  this.b(var1, var2);
               } else {
                  boolean var7 = var4.length > 6 && var4[6].equalsIgnoreCase(xQ);

                  try {
                     this.uF.a(var3, var6, var4[4], var4[5], var7);
                     this.a(var1, var3, BB + this.i(var4[4]) + BC + this.i(var4[5]) + (var7 ? BD : AT));
                  } catch (IllegalArgumentException var12) {
                     this.a(var1, var12.getMessage());
                  }
               }
            } else if (var4.length < 5) {
               this.b(var1, var2);
            } else {
               try {
                  if (var14.equals(wB)) {
                     this.uF.a(var3, var6, var4[4]);
                     this.a(var1, var3, By + this.i(var4[4]) + Bz);
                  } else {
                     this.uF.b(var3, var6, var4[4]);
                     this.a(var1, var3, BA + this.i(var4[4]) + AT);
                  }
               } catch (IllegalArgumentException var13) {
                  this.a(var1, var13.getMessage());
               }
            }
         }
      } else {
         eG var5 = var4.length > 3 ? eG.parse(var4[3]) : eG.RIGHT_CLICK;
         if (var5 == null) {
            this.a(var1, Bd);
         } else if (this.a(var1, var3, var2, true)) {
            this.uM.a(var1, var3, var5);
         }
      }
   }

   private void f(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (this.a(var1, var3, var2, true)) {
         String var5 = var4.length > 2 ? this.normalize(var4[2]) : vV;
         if (!var5.equals(vV)) {
            if (var5.equals(xR)) {
               this.uG.b(var3, var1, var4.length > 3 ? this.b(var4, 3) : BI);
               this.a(var1, var3, BJ);
            } else if (var5.equals(xS)) {
               try {
                  this.uG.a(var3, var1);
                  this.a(var1, var3, BK);
               } catch (IllegalStateException var10) {
                  this.a(var1, var10.getMessage());
               }
            } else if (var5.equals(xT)) {
               fm var14 = this.uG.i(var3);
               if (var14 == null) {
                  this.a(var1, BL);
               } else {
                  this.uJ.q(var3);
                  this.a(var1, var3, BM);
               }
            } else if (var5.equals(xU)) {
               fm var13 = this.uG.b(var3, var1);
               if (var13 == null) {
                  this.a(var1, BN);
               } else {
                  this.uJ.q(var3);
                  this.a(var1, var3, BO + var13.hl() + AT);
               }
            } else if (var5.equals(xV)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  Long var12;
                  try {
                     var12 = Long.valueOf(var4[3]);
                  } catch (NumberFormatException var11) {
                     this.a(var1, BP + fI.s(var3) + BQ);
                     return;
                  }

                  fm var15 = this.uG.a(var3, var12, var1);
                  if (var15 == null) {
                     this.a(var1, BS + var12 + BT);
                  } else {
                     this.uJ.q(var3);
                     this.a(var1, var3, BU + var12 + AT);
                  }
               }
            } else {
               this.b(var1, var2);
            }
         } else {
            List var6 = this.uG.h(var3);
            this.uI.g(var1, this.p(fI.s(var3) + BE + (this.uG.g(var3) ? BF : "")));
            if (var6.isEmpty()) {
               this.uI.g(var1, BG);
            } else {
               int var7 = 0;

               for (fm var9 : var6) {
                  this.uI.g(var1, Bi + var9.hl() + Bk + this.i(var9.hk()) + BH + this.i(var9.hi()));
                  if (++var7 >= 10) {
                     break;
                  }
               }
            }
         }
      }
   }

   private void g(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (this.a(var1, var3, var2, true)) {
         if (var4.length < 4) {
            this.b(var1, var2);
         } else {
            String var5 = this.normalize(var4[2]);
            OfflinePlayer var6 = this.o(var4[3]);
            if (var6 == null) {
               this.a(var1, BV + this.i(var4[3]) + BW);
            } else if (var5.equals(xB) && var4.length == 4) {
               this.uN.a(var6.getUniqueId(), var3, null);
               this.a(var1, var3, BX + this.i(var6.getName()) + AT);
            } else if (var4.length >= 5 && this.uN.bc(var4[4])) {
               String var7 = var4[4];
               if (var5.equals(xZ)) {
                  String var12 = this.uN.a(var6.getUniqueId(), var3, var7, BZ);
                  this.uI.g(var1, this.p(fI.s(var3) + Ca));
                  this.uI.g(var1, vB + this.i(var6.getName()) + Cb + this.i(var7) + Cc + this.i(var12));
               } else if (var5.equals(xB)) {
                  this.uN.a(var6.getUniqueId(), var3, var7);
                  this.a(var1, var3, Cd + this.i(var7) + Ce + this.i(var6.getName()) + AT);
               } else if (var4.length < 6) {
                  this.b(var1, var2);
               } else {
                  String var8 = this.b(var4, 5);
                  if (var8.length() > 512) {
                     this.a(var1, Cf);
                  } else if (var5.equals(xA)) {
                     this.uN.b(var6.getUniqueId(), var3, var7, var8);
                     this.a(var1, var3, Cg + this.i(var7) + Ce + this.i(var6.getName()) + AT);
                  } else if (var5.equals(xz)) {
                     try {
                        long var9 = this.uN.a(var6.getUniqueId(), var3, var7, Long.parseLong(var8));
                        this.a(var1, var3, Ch + this.i(var7) + Ci + var9 + Cj + this.i(var6.getName()) + AT);
                     } catch (NumberFormatException var11) {
                        this.a(var1, Ck);
                     }
                  } else {
                     this.b(var1, var2);
                  }
               }
            } else {
               this.a(var1, BY);
            }
         }
      }
   }

   private void h(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 4) {
         this.b(var1, var2);
      } else {
         eG var5 = eG.parse(var4[2]);
         if (var5 == null) {
            this.a(var1, Cl);
         } else {
            String var6 = this.normalize(var4[3]);
            if (this.a(var1, var2, var3, var6)) {
               List var7 = this.uA.b(var3, var5);
               if (var6.equals(vV)) {
                  if (var7.isEmpty()) {
                     this.a(var1, Cm + var5.name().toLowerCase(Locale.ROOT) + Cn);
                  } else {
                     this.uI.g(var1, this.p(fI.s(var3) + Co));

                     for (int var15 = 0; var15 < var7.size(); var15++) {
                        eE var17 = (eE)var7.get(var15);
                        this.uI.g(var1, vB + (var15 + 1) + vC + var17.fX() + (var17.value().isEmpty() ? "" : Bk + this.i(var17.value())));
                     }
                  }
               } else if (var6.equals(xB)) {
                  this.uA.a(var3, var5);
                  this.a(var1, var3, Cp + var5.name().toLowerCase(Locale.ROOT) + Cq);
               } else if (!var6.equals(wB) && !var6.equals(Cr) && !var6.equals(Cs)) {
                  int var14 = -1;
                  byte var16;
                  if (var6.equals(xz)) {
                     var16 = 4;
                  } else {
                     if (!var6.equals(Cx) && !var6.equals(Cy) && !var6.equals(xA)) {
                        this.a(var1, CA + this.i(var4[3]) + Bu);
                        return;
                     }

                     if (var4.length < 6) {
                        this.b(var1, var2);
                        return;
                     }

                     Integer var10 = this.q(var4[4]);
                     if (var10 == null) {
                        this.a(var1, Cz);
                        return;
                     }

                     var14 = var10;
                     var16 = 5;
                  }

                  if (var4.length <= var16) {
                     this.b(var1, var2);
                  } else {
                     String var18 = this.normalize(var4[var16]);
                     if (!this.uA.z(var18)) {
                        this.a(var1, CB + this.i(var18) + Bu);
                     } else {
                        String var11 = this.b(var4, var16 + 1);
                        if (this.uA.aa(var18) && var11.isEmpty()) {
                           this.a(var1, CC + var18 + CD);
                        } else if (this.c(var18, var11)) {
                           this.a(var1, CE);
                        } else {
                           eE var12 = new eE(var18, var11);
                           if (var6.equals(xz)) {
                              var7.add(var12);
                           } else if (var6.equals(xA)) {
                              if (var14 < 1 || var14 > var7.size()) {
                                 this.a(var1, Ct + var7.size() + AT);
                                 return;
                              }

                              var7.set(var14 - 1, var12);
                           } else {
                              int var13 = var6.equals(Cx) ? var14 - 1 : var14;
                              var13 = Math.max(0, Math.min(var13, var7.size()));
                              var7.add(var13, var12);
                           }

                           this.uA.a(var3, var5, var7);
                           this.a(var1, var3, CF + (var7.indexOf(var12) + 1) + AT);
                        }
                     }
                  }
               } else if (var4.length < 5) {
                  this.b(var1, var2);
               } else {
                  Integer var8 = this.q(var4[4]);
                  if (var8 != null && var8 >= 1 && var8 <= var7.size()) {
                     int var9 = var8 - 1;
                     if (var6.equals(wB)) {
                        var7.remove(var9);
                     } else if (var6.equals(Cr)) {
                        if (var9 == 0) {
                           this.a(var1, Cu);
                           return;
                        }

                        Collections.swap(var7, var9, var9 - 1);
                     } else {
                        if (var9 >= var7.size() - 1) {
                           this.a(var1, Cv);
                           return;
                        }

                        Collections.swap(var7, var9, var9 + 1);
                     }

                     this.uA.a(var3, var5, var7);
                     this.a(var1, var3, Cw);
                  } else {
                     this.a(var1, Ct + var7.size() + AT);
                  }
               }
            }
         }
      }
   }

   private boolean a(CommandSender var1, ew var2, NPC var3, String var4) {
      return !this.a(var1, var3, var2, true) ? false : this.c(var1) || var1.hasPermission(CG) || var1.hasPermission(CH + var4) || var1.hasPermission(CI);
   }

   private void i(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         if (var5.equals(vV)) {
            if (this.a(var1, var3, var2, false)) {
               AttributeTrait var12 = var3.n(AttributeTrait.class);
               this.uI.g(var1, this.p(fI.s(var3) + CJ));
               int var7 = 0;
               if (var12 != null) {
                  for (Attribute var11 : Attribute.values()) {
                     if (var12.hasAttribute(var11)) {
                        this.uI.g(var1, CK + var11.getKey() + CL + var12.getAttributeValue(var11));
                        var7++;
                     }
                  }
               }

               if (var7 == 0) {
                  this.uI.g(var1, CM);
               }
            }
         } else if (var5.equals(xA) && var4.length >= 5) {
            Attribute var6 = this.r(var4[3]);
            if (var6 == null) {
               this.a(var1, CN + this.i(var4[3]) + Bu);
            } else {
               this.b(var3, () -> {
                  if (this.a(var1, var3, var2, true)) {
                     AttributeTrait var6x = var3.l(AttributeTrait.class);
                     if (var4[4].equalsIgnoreCase(ym)) {
                        if (var3.nv() && var3.jw() instanceof LivingEntity && ((LivingEntity)var3.jw()).getAttribute(var6) == null) {
                           this.a(var1, LF);
                        } else {
                           var6x.resetToDefaultValue(var6);
                           this.a(var1, var3, LG + var6.getKey() + Eb);
                        }
                     } else {
                        Double var7x = this.m(var4[4]);
                        if (var7x != null && Double.isFinite(var7x)) {
                           if (!var3.nv() || var3.jw() instanceof LivingEntity && ((LivingEntity)var3.jw()).getAttribute(var6) != null) {
                              var6x.setAttributeValue(var6, var7x);
                              this.a(var1, var3, LG + var6.getKey() + Ec + var7x + AT);
                           } else {
                              this.a(var1, LF);
                           }
                        } else {
                           this.a(var1, LH);
                        }
                     }
                  }
               });
            }
         } else {
            this.b(var1, var2);
         }
      }
   }

   private void j(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else if (this.a(var1, var3, var2, true)) {
         String var5 = this.normalize(var4[2]);
         if (!var5.equals(vV)) {
            if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               String var10 = var4[3].toLowerCase(Locale.ROOT);
               if (!var10.matches(CQ)) {
                  this.a(var1, CR);
               } else {
                  NamespacedKey var11 = new NamespacedKey(this.uL, var10);
                  if (var5.equals(uZ)) {
                     if (this.uL.io().a(var11) != null) {
                        this.a(var1, CS + this.i(var10) + CT);
                     } else {
                        this.uL.io().a(var11, var3);
                        this.a(var1, var3, CU + this.i(var10) + CV);
                     }
                  } else if (var5.equals(xv)) {
                     Template var8 = this.uL.io().a(var11);
                     if (var8 == null) {
                        this.a(var1, CW + this.i(var10) + CX);
                     } else {
                        String var9 = fI.s(var3);
                        var8.al(var3);
                        this.uJ.h(var3, var9);
                        this.uJ.q(var3);
                        this.uK.k(var3);
                        this.a(var1, var3, CU + this.i(var10) + CY);
                     }
                  } else {
                     this.a(var1, CZ + this.i(var4[2]) + Bu);
                  }
               }
            }
         } else {
            this.uI.g(var1, this.p(CO));
            if (this.uL.io().nD().isEmpty()) {
               this.uI.g(var1, CP);
            } else {
               for (Template var7 : this.uL.io().nD()) {
                  this.uI.g(var1, CK + this.i(var7.nC().getKey()));
               }
            }
         }
      }
   }

   private void a(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wc);
      this.b(var2, () -> {
         if (this.a(var1, var2, var4, true)) {
            Location var4x = var2.nr();
            if (var4x != null && var4x.getWorld() != null) {
               Location var5 = var4x.clone();
               var5.setX(var5.getBlockX() + 0.5);
               var5.setZ(var5.getBlockZ() + 0.5);
               this.a(var2, var5);
               this.a(var1, var2, LE + this.a(var5) + AT);
            } else {
               this.a(var1, GV);
            }
         }
      });
   }

   private void b(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wd);
      Boolean var5 = var3.length > 2 ? this.j(var3[2]) : null;
      if (var3.length > 2 && var5 == null) {
         this.a(var1, Da);
      } else {
         this.a(var2, () -> {
            if (this.a(var1, var2, var4, true)) {
               boolean var5x = var5 == null ? !var2.mU().a(NPC$Metadata.COLLIDABLE, !var2.nt()) : var5;
               var2.mU().c(NPC$Metadata.COLLIDABLE, var5x);
               ScoreboardTrait var6 = var2.l(ScoreboardTrait.class);
               if (var2.nv()) {
                  var6.update();
               }

               var2.b(NPC$NPCUpdate.PACKET);
               this.a(var1, var2, LD + this.n(var5x) + AT);
            }
         });
      }
   }

   private void k(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (!(var1 instanceof Player)) {
         this.a(var1, Db);
      } else if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = var4[2];
         if (this.e(var1, var5) && this.uJ.a(var5, null)) {
            Player var6 = (Player)var1;
            this.a(var6, false, var5x -> this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  MemoryDataKey var6x = new MemoryDataKey();
                  var3.save(var6x);
                  var6x.z1(Ly).z1(FK).setBoolean("", false);
                  EntityType var7 = var3.l(MobType.class).getType();
                  String var8 = var3.nc();
                  NexusCoreAPI.in().i(() -> {
                     NPC var8x = null;

                     try {
                        var8x = var3.nb().a(var7, var8);
                        var8x.load(var6x);
                        var8x.l(Spawned.class).setSpawned(true);
                        this.uJ.h(var8x, var5);
                        var8x.s0(var8);
                        var8x.l(Owner.class).setOwner(var1);

                        for (Trait var10 : var8x.nd()) {
                           var10.onCopy();
                        }

                        Bukkit.getPluginManager().callEvent(new NPCCloneEvent(var3, var8x));
                     } catch (RuntimeException var11) {
                        if (var8x != null) {
                           var8x.j(var1);
                        }

                        this.uL.getLogger().log(Level.SEVERE, Lz + fI.s(var3), (Throwable)var11);
                        this.a(var1, LA);
                        return;
                     }

                     NexusCoreAPI.in().b(var5x, () -> {
                        var8x.l(CurrentLocation.class).setLocation(var5x);
                        if (!var8x.a(var5x, SpawnReason.COMMAND)) {
                           var8x.j(var1);
                           this.a(var1, LB);
                        } else {
                           this.uJ.q(var8x);
                           this.a(var1, var8x, LC + fI.s(var3) + AT);
                        }
                     });
                  });
               }
            }));
         } else {
            if (this.uJ.bj(var5) != null) {
               this.a(var1, Dc + this.i(var5) + CT);
            }
         }
      }
   }

   private void c(CommandSender var1, ew var2, String[] var3) {
      if (var3.length < 2) {
         this.b(var1, var2);
      } else {
         String var4 = var3[1];
         if (this.e(var1, var4)) {
            if (!this.uJ.a(var4, null)) {
               this.a(var1, Dc + this.i(var4) + CT);
            } else {
               String var5 = this.b(var3, Dd);
               byte var6 = 2;
               EntityType var7 = this.s(var5);
               if (var5 == null && var3.length > 2 && !var3[2].startsWith(De)) {
                  var7 = this.s(var3[2]);
                  var6 = 3;
               }

               if (var5 == null && var3.length <= 2) {
                  var7 = EntityType.PLAYER;
               }

               if (var7 == null) {
                  this.a(var1, Df);
                  this.b(var1, var2);
               } else {
                  World var8 = null;
                  String var9 = this.b(var3, Dg);
                  if (var9 != null) {
                     var8 = Bukkit.getWorld(var9);
                     if (var8 == null) {
                        this.a(var1, Dh + this.i(var9) + Di);
                        return;
                     }
                  }

                  Location var10 = this.a(var1, var3, var8, var6);
                  if (var10 != null && var10.getWorld() != null) {
                     EntityType var11 = var7;
                     Location var12 = var10.clone();
                     NexusCoreAPI.in().i(() -> {
                        if (!this.uJ.a(var4, null)) {
                           this.a(var1, Dc + this.i(var4) + CT);
                        } else {
                           NPC var5x;
                           try {
                              var5x = NexusCoreAPI.il().a(var11, var4);
                           } catch (IllegalArgumentException var7x) {
                              this.a(var1, Lt + var11.name().toLowerCase(Locale.ROOT) + Lu);
                              return;
                           }

                           this.uJ.h(var5x, var4);
                           var5x.l(Owner.class).setOwner(var1);
                           if (var11 == EntityType.PLAYER) {
                              var5x.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, true);
                              var5x.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, true);
                           }

                           NexusCoreAPI.in().b(var12, () -> {
                              if (var5x.a(var12, SpawnReason.COMMAND)) {
                                 this.a(var1, var5x, Lv + var11.name().toLowerCase(Locale.ROOT) + Lw + this.a(var12) + AT);
                              } else {
                                 var5x.j(var1);
                                 this.a(var1, Lx);
                              }
                           });
                        }
                     });
                  } else {
                     this.a(var1, Dj);
                  }
               }
            }
         }
      }
   }

   private void l(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.b(var4, 2);
         if (this.k(var5)) {
            this.a(var1, Dk);
         } else {
            this.b(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  if (var5.equalsIgnoreCase(xi)) {
                     var3.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, false);
                     var3.b(NPC$NPCUpdate.PACKET);
                     this.a(var1, var3, Lp);
                  } else {
                     EntityType var5x = var3.l(MobType.class).getType();
                     int var6 = SpigotUtil.d(var5x);
                     if (Messaging.K(var5).length() > var6) {
                        this.a(var1, Lq + var6 + Lr);
                     } else {
                        var3.mU().c(NPC$Metadata.NAMEPLATE_VISIBLE, true);
                        var3.s0(var5);
                        this.a(var1, var3, Ls + this.i(var5) + AT);
                     }
                  }
               }
            });
         }
      }
   }

   private void m(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else if (this.a(var1, var3, var2, true)) {
         String var5 = this.normalize(var4[2]);
         List var6 = this.uD.f(var3);
         if (!var5.equals(vV)) {
            if (var5.equals(xB)) {
               this.uD.d(var3);
               this.a(var1, var3, Do);
            } else if (var5.equals(xC)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  Long var12 = this.n(var4[3]);
                  if (var12 == null) {
                     this.a(var1, Dp);
                  } else {
                     this.uD.a(var3, var12);
                     this.a(var1, var3, Dq + this.z(var12) + AT);
                  }
               }
            } else if (var5.equals(xz)) {
               String var11 = this.b(var4, 3);
               if (this.b(var1, var11)) {
                  if (var6.size() >= 64) {
                     this.a(var1, Dr);
                  } else {
                     var6.add(var11);
                     this.uD.a(var3, var6);
                     this.a(var1, var3, Ds + var6.size() + Dt);
                  }
               }
            } else if (!var5.equals(xA) && !var5.equals(wB)) {
               this.a(var1, Dx + this.i(var4[2]) + Bu);
            } else if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               Integer var10 = this.q(var4[3]);
               if (var10 != null && var10 >= 1 && var10 <= var6.size()) {
                  int var8 = var10 - 1;
                  if (var5.equals(wB)) {
                     var6.remove(var8);
                     this.uD.a(var3, var6);
                     this.a(var1, var3, Ds + var10 + Dv);
                  } else {
                     String var9 = this.b(var4, 4);
                     if (this.b(var1, var9)) {
                        var6.set(var8, var9);
                        this.uD.a(var3, var6);
                        this.a(var1, var3, Ds + var10 + Dw);
                     }
                  }
               } else {
                  this.a(var1, Du + var6.size() + AT);
               }
            }
         } else {
            this.uI.g(var1, this.p(fI.s(var3) + Dl));
            if (var6.isEmpty()) {
               this.uI.g(var1, Dm);
            } else {
               for (int var7 = 0; var7 < var6.size(); var7++) {
                  this.uI.g(var1, vB + (var7 + 1) + Dn + this.i((String)var6.get(var7)));
               }
            }
         }
      }
   }

   private void n(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (this.a(var1, var3, var2, true)) {
         this.uM.c(var1, var3);
      }
   }

   private void c(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wi);
      UUID var5 = var2.iE();
      if (!this.uP.add(var5)) {
         this.a(var1, Dy);
      } else {
         this.b(var2, () -> {
            if (!this.a(var1, var2, var4, true)) {
               this.uP.remove(var5);
            } else if (var2.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS)) {
               this.uP.remove(var5);
               this.a(var1, Kc);
            } else {
               Location var5x = var2.nr();
               if (var5x != null && var5x.getWorld() != null) {
                  Entity var6 = var2.jw();

                  try {
                     if (var6 != null && !var2.a(DespawnReason.PENDING_RESPAWN)) {
                        this.uP.remove(var5);
                        this.a(var1, Li);
                        return;
                     }
                  } catch (RuntimeException var8) {
                     this.uP.remove(var5);
                     this.uL.getLogger().log(Level.SEVERE, Lj + fI.s(var2), (Throwable)var8);
                     this.a(var1, Lk);
                     return;
                  }

                  NexusCoreAPI.in().a(var5x, () -> {
                     if (var2.nb().h(var5) != var2) {
                        this.uP.remove(var5);
                     } else if (var2.nv()) {
                        this.uP.remove(var5);
                        this.a(var1, var2, Lm);
                     } else {
                        if (!var2.a(var5x, SpawnReason.RESPAWN, var4xxx -> {
                           this.uP.remove(var5);
                           this.a(var1, var2, Lo);
                        })) {
                           this.uP.remove(var5);
                           this.a(var1, Ln);
                        }
                     }
                  }, 2L);
                  NexusCoreAPI.in().a(var5x, () -> {
                     if (this.uP.remove(var5)) {
                        this.a(var1, Ll);
                     }
                  }, 100L);
               } else {
                  this.uP.remove(var5);
                  this.a(var1, GV);
               }
            }
         });
      }
   }

   private void o(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         FollowTrait var6 = var3.l(FollowTrait.class);
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               this.uI.g(var1, this.p(fI.s(var3) + Dz));
               this.a(var1, DA, String.valueOf(var6.isEnabled()));
               this.a(var1, DB, var6.getFollowingUUID() == null ? zn : var6.getFollowingUUID().toString());
               this.a(var1, DC, var6.getFollowingMargin() > 0.0 ? uw.format(var6.getFollowingMargin()) + DD : ym);
               this.a(var1, DE, String.valueOf(var6.isProtecting()));
            }
         } else if (this.a(var1, var3, var2, true)) {
            if (var5.equals(yi)) {
               var6.follow(null);
               this.a(var1, var3, DF);
            } else if (var5.equals(yh)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  if (!(var4[3].equalsIgnoreCase(yl) && var1 instanceof Player var10)) {
                     var10 = Bukkit.getPlayerExact(var4[3]);
                  }

                  if (var10 == null) {
                     this.a(var1, DG);
                  } else {
                     var6.follow(var10);
                     this.a(var1, var3, DH + this.i(var10.getName()) + AT);
                  }
               }
            } else if (!var5.equals(yj)) {
               if (var5.equals(yk)) {
                  Boolean var9 = var4.length > 3 ? this.j(var4[3]) : null;
                  if (var4.length > 3 && var9 == null) {
                     this.a(var1, Da);
                  } else {
                     boolean var11 = var9 == null ? !var6.isProtecting() : var9;
                     var6.setProtect(var11);
                     this.a(var1, var3, DM + this.n(var11) + AT);
                  }
               } else {
                  this.b(var1, var2);
               }
            } else if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               boolean var7 = var4[3].equalsIgnoreCase(ym);
               Double var8 = var7 ? -1.0 : this.m(var4[3]);
               if (var8 != null && Double.isFinite(var8) && (var7 || !(var8 < 0.5) && !(var8 > 64.0))) {
                  var6.setFollowingMargin(var8);
                  this.a(var1, var3, var7 ? DJ : DK + uw.format(var8) + DL);
               } else {
                  this.a(var1, DI);
               }
            }
         }
      }
   }

   private void p(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         ForcefieldTrait var6 = var3.n(ForcefieldTrait.class);
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               this.uI.g(var1, this.p(fI.s(var3) + DN));
               this.a(var1, DA, String.valueOf(var6 != null));
               if (var6 != null) {
                  this.a(var1, DO, this.a(var6.getConfiguredWidth(), DP));
                  this.a(var1, DQ, this.a(var6.getConfiguredHeight(), DR));
                  this.a(var1, DS, this.a(var6.getConfiguredStrength(), yw));
                  this.a(var1, DT, this.a(var6.getConfiguredVerticalStrength(), xl));
               }
            }
         } else if (this.a(var1, var3, var2, true)) {
            if (var5.equals(yo)) {
               var3.l(ForcefieldTrait.class);
               this.a(var1, var3, DU);
            } else if (var5.equals(yp)) {
               if (var6 != null) {
                  var3.p(ForcefieldTrait.class);
               }

               this.a(var1, var3, DV);
            } else if (!var5.equals(yq) && !var5.equals(yr) && !var5.equals(ys) && !var5.equals(yt)) {
               this.b(var1, var2);
            } else if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               boolean var7 = var4[3].equalsIgnoreCase(ym);
               Double var8 = var7 ? null : this.m(var4[3]);
               if (var7 || var8 != null && Double.isFinite(var8)) {
                  if (var7 || !var5.equals(yq) && !var5.equals(yr) || !(var8 < 0.1) && !(var8 > 64.0)) {
                     if (var7 || !var5.equals(ys) || !(var8 < 0.0) && !(var8 > 10.0)) {
                        if (var7 || !var5.equals(yt) || !(var8 < -10.0) && !(var8 > 10.0)) {
                           ForcefieldTrait var9 = var3.l(ForcefieldTrait.class);
                           if (var5.equals(yq)) {
                              var9.setWidth(var8);
                           } else if (var5.equals(yr)) {
                              var9.setHeight(var8);
                           } else if (var5.equals(ys)) {
                              var9.setStrength(var8);
                           } else {
                              var9.setVerticalStrength(var8);
                           }

                           this.a(var1, var3, var7 ? Ea + var5.replace('_', ' ') + Eb : Ea + var5.replace('_', ' ') + Ec + uw.format(var8) + AT);
                        } else {
                           this.a(var1, DZ);
                        }
                     } else {
                        this.a(var1, DY);
                     }
                  } else {
                     this.a(var1, DX);
                  }
               } else {
                  this.a(var1, DW);
               }
            }
         }
      }
   }

   private void d(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wl);
      String var5 = var3.length > 2 ? var3[2] : null;
      Boolean var6 = this.j(var5);
      ChatColor var7 = null;
      if (var5 != null && var6 == null && !var5.equalsIgnoreCase(xD)) {
         try {
            var7 = ChatColor.valueOf(var5.toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var9) {
         }

         if (var7 == null || !var7.isColor()) {
            this.a(var1, Ed + this.i(var5) + Bu);
            return;
         }
      }

      ChatColor var8 = var7;
      this.a(var2, () -> {
         if (this.a(var1, var2, var4, true)) {
            boolean var7x;
            if (var5 == null) {
               var7x = !var2.mU().a(NPC$Metadata.GLOWING, false);
            } else if (var5.equalsIgnoreCase(xD)) {
               var7x = false;
            } else {
               var7x = var8 != null || var6;
            }

            var2.mU().c(NPC$Metadata.GLOWING, var7x);
            ScoreboardTrait var8x = var2.l(ScoreboardTrait.class);
            if (var8 != null) {
               var8x.setColor(var8);
            }

            if (var2.nv()) {
               var8x.update();
            }

            var2.b(NPC$NPCUpdate.PACKET);
            this.a(var1, var2, Lg + this.n(var7x) + (var8 == null ? "" : Lh + var8.name().toLowerCase(Locale.ROOT)) + AT);
         }
      });
   }

   private void q(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else if (this.a(var1, var3, var2, true)) {
         String var5 = this.normalize(var4[2]);
         HologramTrait var6 = var3.l(HologramTrait.class);
         List var7 = var6.getLines();
         if (!var5.equals(vV)) {
            if (var5.equals(xB)) {
               var6.clear();
               this.a(var1, var3, Eg);
            } else if (var5.equals(yD)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  Double var15 = this.m(var4[3]);
                  if (var15 != null && Double.isFinite(var15) && !(var15 < 0.05) && !(var15 > 4.0)) {
                     var6.setLineHeight(var15);
                     this.a(var1, var3, Ei + var15 + AT);
                  } else {
                     this.a(var1, Eh);
                  }
               }
            } else if (var5.equals(yE)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  Integer var14 = this.q(var4[3]);
                  if (var14 != null && var14 >= 1 && var14 <= 512) {
                     var6.setViewRange(var14);
                     this.a(var1, var3, Ek + var14 + AT);
                  } else {
                     this.a(var1, Ej);
                  }
               }
            } else if (var5.equals(xz)) {
               String var13 = this.b(var4, 3);
               if (this.c(var1, var13)) {
                  if (var7.size() >= 64) {
                     this.a(var1, El);
                  } else {
                     int var16 = var7.size() + 1;
                     var6.addLine(var13);
                     this.a(var1, var3, Em + var16 + Dt);
                  }
               }
            } else if (!var5.equals(yC) && !var5.equals(xA) && !var5.equals(wB)) {
               this.a(var1, Ep + this.i(var4[2]) + Bu);
            } else if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               Integer var12 = this.q(var4[3]);
               int var9 = var5.equals(yC) ? var7.size() + 1 : var7.size();
               if (var12 != null && var12 >= 1 && var12 <= var9) {
                  int var10 = var12 - 1;
                  if (var5.equals(wB)) {
                     var6.removeLine(var10);
                     this.a(var1, var3, Em + var12 + Dv);
                  } else {
                     String var11 = this.b(var4, 4);
                     if (this.c(var1, var11)) {
                        if (var5.equals(yC)) {
                           var6.insertLine(var10, var11);
                        } else {
                           var6.setLine(var10, var11);
                        }

                        this.a(var1, var3, Em + var12 + (var5.equals(yC) ? Eo : Dw));
                     }
                  }
               } else {
                  this.a(var1, En + var9 + AT);
               }
            }
         } else {
            this.uI.g(var1, this.p(fI.s(var3) + Ee));
            if (var7.isEmpty()) {
               this.uI.g(var1, Ef);
            } else {
               for (int var8 = 0; var8 < var7.size(); var8++) {
                  this.uI.g(var1, vB + (var8 + 1) + Dn + this.i((String)var7.get(var8)));
               }
            }
         }
      }
   }

   private void r(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         HomeTrait var6 = var3.n(HomeTrait.class);
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               this.uI.g(var1, this.p(fI.s(var3) + Eq));
               if (var6 != null && var6.getHomeLocation() != null) {
                  Location var14 = var6.getHomeLocation();
                  this.a(var1, Er, var14.getWorld() == null ? Et : var14.getWorld().getName() + Bf + this.a(var14));
                  this.a(var1, Eu, var6.getDistanceBlocks() < 0.0 ? Ev : uw.format(var6.getDistanceBlocks()) + DD);
                  this.a(var1, Ew, var6.getDelayTicks() < 0 ? yP : this.z(var6.getDelayTicks() * 50L));
                  this.a(var1, Ex, var6.getReturnStrategy().name().toLowerCase(Locale.ROOT));
               } else {
                  this.a(var1, Er, Es);
               }
            }
         } else if (this.a(var1, var3, var2, true)) {
            if (var5.equals(yL)) {
               if (!(var1 instanceof Player)) {
                  this.a(var1, Ey);
               } else {
                  this.a((Player)var1, false, var3x -> this.a(var3, () -> {
                     if (this.uJ.h(var3.iE()) == var3) {
                        var3.l(HomeTrait.class).setHomeLocation(var3x);
                        this.a(var1, var3, Lf);
                     }
                  }));
               }
            } else if (var5.equals(xA)) {
               eB var13 = this.a(var1, var3, var4, 3);
               if (var13 == null) {
                  this.b(var1, var2);
               } else {
                  var3.l(HomeTrait.class).setHomeLocation(var13.LR);
                  this.a(var1, var3, Ez + var13.LR.getWorld().getName() + Bf + this.a(var13.LR) + AT);
               }
            } else if (var5.equals(yj)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  boolean var12 = var4[3].equalsIgnoreCase(yO) || var4[3].equalsIgnoreCase(ym);
                  Double var15 = var12 ? -1.0 : this.m(var4[3]);
                  if (var15 != null && Double.isFinite(var15) && (var12 || !(var15 <= 0.0) && !(var15 > 100000.0))) {
                     var3.l(HomeTrait.class).setDistanceBlocks(var15);
                     this.a(var1, var3, var12 ? EB : EC + uw.format(var15) + DL);
                  } else {
                     this.a(var1, EA);
                  }
               }
            } else if (var5.equals(yM)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  boolean var11 = var4[3].equalsIgnoreCase(yP) || var4[3].equalsIgnoreCase(ym);
                  Long var8 = var11 ? -1L : this.n(var4[3]);
                  if (var8 != null && (var11 || var8 > 0L) && var8 <= 107374182350L) {
                     int var9 = var11 ? -1 : (int)Math.max(1L, (var8 + 49L) / 50L);
                     var3.l(HomeTrait.class).setDelayTicks(var9);
                     this.a(var1, var3, var11 ? EE : EF + this.z(var9 * 50L) + AT);
                  } else {
                     this.a(var1, ED);
                  }
               }
            } else if (var5.equals(ve)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  iR var10 = this.w(var4[3]);
                  if (var10 == null) {
                     this.a(var1, EG);
                  } else {
                     var3.l(HomeTrait.class).setReturnStrategy(var10);
                     this.a(var1, var3, EH + var10.name().toLowerCase(Locale.ROOT) + AT);
                  }
               }
            } else if (var5.equals(yN)) {
               if (var6 != null && var6.getHomeLocation() != null) {
                  iR var7 = var4.length > 3 ? this.w(var4[3]) : var6.getReturnStrategy();
                  if (var7 == null) {
                     this.a(var1, EG);
                  } else {
                     this.a(var1, var3, var6.getHomeLocation(), var7);
                  }
               } else {
                  this.a(var1, EI);
               }
            } else if (var5.equals(xB)) {
               if (var6 != null) {
                  var3.p(HomeTrait.class);
               }

               this.a(var1, var3, EJ);
            } else {
               this.b(var1, var2);
            }
         }
      }
   }

   private void s(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         BoundingBoxTrait var6 = var3.n(BoundingBoxTrait.class);
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               this.uI.g(var1, this.p(fI.s(var3) + EK));
               this.a(var1, DA, String.valueOf(var6 != null && var6.isEnabled()));
               this.a(var1, EL, String.valueOf(var6 != null));
               if (var6 != null) {
                  this.a(var1, EN, this.a(var6.getConfiguredScale(), ym));
                  this.a(var1, DO, this.a(var6.getConfiguredWidth(), ym));
                  this.a(var1, DQ, this.a(var6.getConfiguredHeight(), ym));
                  Vector var14 = var6.getConfiguredOffset();
                  this.a(var1, EO, uw.format(var14.getX()) + Bf + uw.format(var14.getY()) + Bf + uw.format(var14.getZ()));
               }
            }
         } else if (this.a(var1, var3, var2, true)) {
            if (var5.equals(yo)) {
               BoundingBoxTrait var13 = var3.l(BoundingBoxTrait.class);
               var13.setEnabled(true);
               var3.b(NPC$NPCUpdate.PACKET);
               this.a(var1, var3, EP);
            } else if (var5.equals(yp)) {
               if (var6 != null) {
                  var6.setEnabled(false);
                  var3.b(NPC$NPCUpdate.PACKET);
               }

               this.a(var1, var3, EQ);
            } else if (var5.equals(yz)) {
               if (var6 != null) {
                  var6.reset();
                  var6.refresh();
                  var3.b(NPC$NPCUpdate.PACKET);
               }

               this.a(var1, var3, ER);
            } else if (var5.equals(yA)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  Vector var12;
                  if (!var4[3].equalsIgnoreCase(yz) && !var4[3].equalsIgnoreCase(ym)) {
                     if (var4.length < 6) {
                        this.b(var1, var2);
                        return;
                     }

                     Double var15 = this.m(var4[3]);
                     Double var17 = this.m(var4[4]);
                     Double var10 = this.m(var4[5]);
                     if (var15 == null
                        || var17 == null
                        || var10 == null
                        || !Double.isFinite(var15)
                        || !Double.isFinite(var17)
                        || !Double.isFinite(var10)
                        || Math.abs(var15) > 64.0
                        || Math.abs(var17) > 64.0
                        || Math.abs(var10) > 64.0) {
                        this.a(var1, ES);
                        return;
                     }

                     var12 = new Vector(var15, var17, var10);
                  } else {
                     var12 = new Vector();
                  }

                  BoundingBoxTrait var16 = var3.l(BoundingBoxTrait.class);
                  var16.setEnabled(true);
                  var16.setOffset(var12);
                  var16.refresh();
                  var3.b(NPC$NPCUpdate.PACKET);
                  this.a(var1, var3, ET);
               }
            } else if (!var5.equals(wD) && !var5.equals(yq) && !var5.equals(yr)) {
               this.b(var1, var2);
            } else if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               boolean var7 = var4[3].equalsIgnoreCase(ym);
               Double var8 = var7 ? -1.0 : this.m(var4[3]);
               double var9 = var5.equals(wD) ? 16.0 : 64.0;
               if (var8 != null && Double.isFinite(var8) && (var7 || !(var8 < 0.1) && !(var8 > var9))) {
                  BoundingBoxTrait var11 = var3.l(BoundingBoxTrait.class);
                  var11.setEnabled(true);
                  if (var5.equals(wD)) {
                     var11.setScale(var8.floatValue());
                  } else if (var5.equals(yq)) {
                     var11.setWidth(var8.floatValue());
                  } else {
                     var11.setHeight(var8.floatValue());
                  }

                  var11.refresh();
                  var3.b(NPC$NPCUpdate.PACKET);
                  this.a(var1, var3, var7 ? EW + var5 + Eb : EW + var5 + Ec + uw.format(var8) + AT);
               } else {
                  this.a(var1, EU + var5 + EV + var9 + AT);
               }
            }
         }
      }
   }

   private void t(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = var4[2];
         if (this.e(var1, var5)) {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  if (!this.uJ.a(var5, var3)) {
                     this.a(var1, Dc + this.i(var5) + CT);
                  } else {
                     String var5x = fI.s(var3);
                     if (var5x.equalsIgnoreCase(var5)) {
                        this.a(var1, var3, Lc + this.i(var5) + AT);
                     } else {
                        PlayerFilter var6 = var3.n(PlayerFilter.class);
                        if (var6 != null && zM.equals(var3.mU().b(FT, zG))) {
                           String var7 = this.x(var5x);
                           if (var6.getPermissions().contains(var7)) {
                              var6.removePermission(var7);
                              var6.addPermission(this.x(var5));
                              var6.recalculate();
                           }
                        }

                        this.uJ.h(var3, var5);
                        this.a(var1, var3, Ld + this.i(var5x) + Le);
                     }
                  }
               }
            });
         }
      }
   }

   private void u(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               int var8 = this.uK.j(var3);
               this.uI.g(var1, this.p(fI.s(var3) + EX));
               this.a(var1, EY, String.valueOf(var3.nv()));
               this.a(var1, EZ, var8 < 0 ? xD : this.z(var8 * 50L));
               this.a(var1, Fa, var3.jw() == null ? zn : var3.jw().getUniqueId().toString());
            }
         } else if (var5.equals(yT) && var4.length >= 4) {
            Long var6 = this.n(var4[3]);
            if (var6 == null) {
               this.a(var1, Fb);
            } else {
               int var7 = var6 <= 0L ? -1 : (int)Math.min(2147483647L, Math.max(1L, (var6 + 49L) / 50L));
               this.a(var3, () -> {
                  if (this.a(var1, var3, var2, true)) {
                     this.uK.a(var3, var7);
                     this.a(var1, var3, var7 < 0 ? KZ : La + this.z(var7 * 50L) + Lb);
                  }
               });
            }
         } else {
            this.b(var1, var2);
         }
      }
   }

   private void v(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         if (this.a(var1, var3, var2, !var5.equals(wT))) {
            Gravity var6 = var3.l(Gravity.class);
            TargetableTrait var7 = var3.l(TargetableTrait.class);
            if (var5.equals(wT)) {
               this.uI.g(var1, this.p(fI.s(var3) + Fc));
               this.a(var1, Fd, String.valueOf(var3.ny()));
               this.a(var1, Fe, String.valueOf(var6.hasGravity()));
               this.a(var1, Ff, String.valueOf(var3.ns()));
               this.a(var1, Fg, String.valueOf(var3.nt()));
               this.a(var1, Fh, String.valueOf(var7.isTargetable()));
               this.a(var1, Fi, String.valueOf(var3.mU().a(NPC$Metadata.DAMAGE_OTHERS, true)));
               this.a(var1, Fj, String.valueOf(var3.mU().a(NPC$Metadata.PICKUP_ITEMS, !var3.nt())));
               this.a(var1, Fk, String.valueOf(var3.mU().a(NPC$Metadata.SWIM, true)));
               this.a(var1, Fl, String.valueOf(var3.mU().a(NPC$Metadata.KNOCKBACK, true)));
               this.a(var1, Fm, String.valueOf(!var3.mU().a(NPC$Metadata.LEASH_PROTECTED, var3.nt())));
               this.a(var1, Fn, String.valueOf(var3.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, false)));
               this.a(var1, Fo, String.valueOf(var3.o(PacketNPC.class)));
               this.a(var1, Fp, String.valueOf(var3.mU().a(NPC$Metadata.SILENT, false)));
               Integer var12 = var3.mU().a(NPC$Metadata.ACTIVATION_RANGE);
               this.a(var1, Fq, var12 == null ? ym : String.valueOf(var12));
            } else if (var5.equals(zh)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else if (var4[3].equalsIgnoreCase(ym)) {
                  var3.mU().c(NPC$Metadata.ACTIVATION_RANGE);
                  this.a(var1, var3, Fr);
               } else {
                  Integer var11 = this.q(var4[3]);
                  if (var11 != null && var11 >= 1 && var11 <= 512) {
                     var3.mU().c(NPC$Metadata.ACTIVATION_RANGE, var11);
                     this.a(var1, var3, Ft + var11 + DL);
                  } else {
                     this.a(var1, Fs);
                  }
               }
            } else {
               Boolean var8 = var4.length > 3 ? this.j(var4[3]) : null;
               if (var4.length > 3 && var8 == null) {
                  this.a(var1, Da);
               } else {
                  boolean var9;
                  if (var5.equals(yU)) {
                     var9 = var8 == null ? !var3.ny() : var8;
                     var3.ad(var9);
                  } else if (var5.equals(yV)) {
                     var9 = var8 == null ? !var6.hasGravity() : var8;
                     var6.setHasGravity(var9);
                  } else if (var5.equals(yW)) {
                     var9 = var8 == null ? !var3.ns() : var8;
                     var3.ab(var9);
                     var9 = var3.ns();
                  } else if (var5.equals(yX)) {
                     var9 = var8 == null ? !var3.nt() : var8;
                     var3.ac(var9);
                  } else if (var5.equals(yY)) {
                     var9 = var8 == null ? !var7.isTargetable() : var8;
                     var7.setTargetable(var9);
                  } else if (var5.equals(yZ)) {
                     boolean var10 = var3.mU().a(NPC$Metadata.DAMAGE_OTHERS, true);
                     var9 = var8 == null ? !var10 : var8;
                     var3.mU().c(NPC$Metadata.DAMAGE_OTHERS, var9);
                  } else if (var5.equals(za)) {
                     boolean var14 = var3.mU().a(NPC$Metadata.PICKUP_ITEMS, !var3.nt());
                     var9 = var8 == null ? !var14 : var8;
                     var3.mU().c(NPC$Metadata.PICKUP_ITEMS, var9);
                  } else if (var5.equals(zb)) {
                     boolean var15 = var3.mU().a(NPC$Metadata.SWIM, true);
                     var9 = var8 == null ? !var15 : var8;
                     var3.mU().c(NPC$Metadata.SWIM, var9);
                  } else if (var5.equals(zc)) {
                     boolean var16 = var3.mU().a(NPC$Metadata.KNOCKBACK, true);
                     var9 = var8 == null ? !var16 : var8;
                     var3.mU().c(NPC$Metadata.KNOCKBACK, var9);
                  } else if (var5.equals(zd)) {
                     boolean var17 = !var3.mU().a(NPC$Metadata.LEASH_PROTECTED, var3.nt());
                     var9 = var8 == null ? !var17 : var8;
                     var3.mU().c(NPC$Metadata.LEASH_PROTECTED, !var9);
                  } else if (var5.equals(ze)) {
                     boolean var18 = var3.mU().a(NPC$Metadata.KEEP_CHUNK_LOADED, false);
                     var9 = var8 == null ? !var18 : var8;
                     var3.mU().c(NPC$Metadata.KEEP_CHUNK_LOADED, var9);
                  } else if (var5.equals(zf)) {
                     boolean var19 = var3.o(PacketNPC.class);
                     var9 = var8 == null ? !var19 : var8;
                     if (var9) {
                        var3.l(PacketNPC.class);
                     } else {
                        var3.p(PacketNPC.class);
                     }
                  } else {
                     if (!var5.equals(zg)) {
                        this.a(var1, Fu + this.i(var4[2]) + Bu);
                        return;
                     }

                     boolean var20 = var3.mU().a(NPC$Metadata.SILENT, false);
                     var9 = var8 == null ? !var20 : var8;
                     var3.mU().c(NPC$Metadata.SILENT, var9);
                  }

                  this.a(var1, var3, var5.replace('_', ' ') + Fv + this.n(var9) + AT);
               }
            }
         }
      }
   }

   private void c(CommandSender var1, String[] var2) {
      if (var2.length > 1) {
         ew var3 = this.uC.g(var2[1]);
         if (var3 != null) {
            if (!this.a(var1, var3)) {
               this.a(var1, Fw);
               return;
            }

            this.uI.g(var1, this.p(Fx));
            this.uI.g(var1, vu + this.l(var3.fP()));
            this.uI.g(var1, Fy + var3.fM());
            if (!var3.fL().isEmpty()) {
               this.uI.g(var1, Fz + String.join(FA, var3.fL()));
            }

            return;
         }
      }

      int var4 = var2.length > 1 && this.q(var2[1]) != null ? this.q(var2[1]) : 1;
      this.a(var1, var4);
   }

   void a(CommandSender var1, int var2) {
      ArrayList var3 = new ArrayList();

      for (ew var5 : this.uC.fJ()) {
         if (this.a(var1, var5)) {
            var3.add(var5);
         }
      }

      byte var10 = 7;
      int var11 = Math.max(1, (var3.size() + var10 - 1) / var10);
      int var6 = Math.max(1, Math.min(var2, var11));
      this.uI.g(var1, this.p(FB + var6 + FC + var11));
      int var7 = (var6 - 1) * var10;

      for (int var8 = var7; var8 < Math.min(var7 + var10, var3.size()); var8++) {
         ew var9 = (ew)var3.get(var8);
         this.uI.g(var1, vu + this.l(var9.fP()));
         this.uI.g(var1, vB + var9.fM());
      }

      this.uI.g(var1, FD + (var11 > 1 ? FE + Math.min(var6 + 1, var11) : ""));
      this.uI.g(var1, FF);
   }

   private void e(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(ws);
      if (this.a(var1, var2, var4, false)) {
         EntityType var5 = var2.l(MobType.class).getType();
         Location var6 = var2.nr();
         LookClose var7 = var2.n(LookClose.class);
         int var8 = 0;

         for (Trait var10 : var2.nd()) {
            var8++;
         }

         this.uI.g(var1, this.p(fI.s(var2)));
         this.a(var1, FG, this.i(var2.nc()));
         this.a(var1, FH, var2.iE().toString());
         this.a(var1, AF, var5.name().toLowerCase(Locale.ROOT));
         this.a(var1, FI, var2.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS) ? FJ : (var2.nv() ? FK : FL));
         this.a(var1, FM, String.valueOf(var2.mU().a(NPC$Metadata.COLLIDABLE, !var2.nt())));
         this.a(var1, FN, String.valueOf(var2.mU().a(NPC$Metadata.GLOWING, false)));
         this.a(var1, FO, String.valueOf(!var2.nw() && !var2.nx()));
         this.a(var1, FP, String.valueOf(var7 != null && var7.isEnabled()));
         if (var7 != null) {
            this.a(var1, FQ, uw.format(var7.getRange()));
         }

         this.a(var1, FR, this.z(this.uA.b(var2)));
         this.a(var1, FS, var2.mU().b(FT, zG));
         Integer var12 = var2.mU().a(NPC$Metadata.TRACKING_RANGE);
         this.a(var1, FU, var12 == null ? ym : String.valueOf(var12));
         int var13 = this.uK.j(var2);
         this.a(var1, EZ, var13 < 0 ? xD : this.z(var13 * 50L));
         EntityPoseTrait var11 = var2.n(EntityPoseTrait.class);
         this.a(var1, FV, var11 != null && var11.getPose() != null ? var11.getPose().name().toLowerCase(Locale.ROOT) : ym);
         this.a(var1, FW, var2.jn().isNavigating() ? FX : (var2.jn().iH() ? FY : FZ));
         this.a(var1, Ga, String.valueOf(var8));
         if (var6 != null && var6.getWorld() != null) {
            this.a(var1, Er, var6.getWorld().getName() + Bf + this.a(var6));
         }
      }
   }

   private void w(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         Long var5 = this.n(var4[2]);
         if (var5 == null) {
            this.a(var1, Gb);
         } else {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  this.uA.a(var3, var5);
                  this.a(var1, var3, var5 == 0L ? KX : KY + this.z(var5) + AT);
               }
            });
         }
      }
   }

   private void d(CommandSender var1, String[] var2) {
      int var3 = this.a(var2, 1, 1);
      int var4 = var2.length > 1 && this.q(var2[1]) != null ? 2 : 1;
      String var5 = this.b(var2, Dd);
      if (var5 == null && var2.length > var4 && !var2[var4].startsWith(De)) {
         var5 = var2[var4++];
      }

      EntityType var6 = this.s(var5);
      if (var5 != null && var6 == null) {
         this.a(var1, Gc + this.i(var5) + Bu);
      } else {
         String var7 = this.b(var2, Gd);
         if (var7 == null && var2.length > var4 && !var2[var4].startsWith(De)) {
            var7 = var2[var4];
         }

         String var8 = this.normalize(this.b(var7, Ai));
         this.a(this.uJ.hG(), var5x -> {
            ArrayList var6x = new ArrayList();

            for (eA var8x : var5x) {
               if (var6 == null || var8x.type == var6) {
                  var6x.add(var8x);
               }
            }

            Comparator var9 = Comparator.comparing(var0 -> var0.LQ, String.CASE_INSENSITIVE_ORDER);
            if (var8.equals(Aj) || var8.equals(KC) || var8.equals(KU)) {
               var6x.sort(var9.reversed());
            } else if (var8.equals(wr)) {
               var6x.sort(var9);
            } else if (!var8.equals(Ak) && !var8.equals(KV)) {
               var6x.sort(var9);
            } else {
               var6x.sort(var9.reversed());
            }

            this.a(var1, () -> this.a(var1, var6x, var3, KW, null));
         });
      }
   }

   private void f(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(ww);
      if (!(var1 instanceof Player)) {
         this.a(var1, Ge);
      } else {
         this.a((Player)var1, false, var4x -> this.a(var2, () -> {
            if (this.a(var1, var2, var4, true)) {
               Location var5 = var2.nr();
               if (var5 != null && var5.getWorld() != var4x.getWorld() && !var1.hasPermission(KR) && !this.c(var1)) {
                  this.a(var1, KS);
               } else {
                  this.a(var2, var4x);
                  this.a(var1, var2, KT);
               }
            }
         }));
      }
   }

   private void x(CommandSender var1, ew var2, NPC var3, String[] var4) {
      boolean var5 = this.a(var4, Gf) || this.a(var4, Gg) || this.a(var4, xu);
      if (var1 instanceof Player) {
         this.a((Player)var1, var6 -> this.a(var3, () -> this.a(var1, var2, var3, var4, var6.LT, var6.LS, var5)));
      } else if (var5) {
         this.a(var1, Gh);
      } else {
         this.a(var1, var2, var3, var4, null, null, false);
      }
   }

   private void a(CommandSender var1, ew var2, NPC var3, String[] var4, Location var5, Location var6, boolean var7) {
      eB var8 = this.a(var1, var3, var4, 2, var5);
      if (var8 == null) {
         this.b(var1, var2);
      } else {
         Location var9 = var8.LR;
         if (var7 && var6 != null) {
            var9.setDirection(var6.toVector().subtract(var9.toVector()));
         }

         if (this.a(var1, var3, var2, true)) {
            this.b(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  this.a(var3, var9);
                  this.a(var1, var3, KQ + var9.getWorld().getName() + Bf + this.a(var9) + AT);
               }
            });
         }
      }
   }

   private void y(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         Owner var6 = var3.l(Owner.class);
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               UUID var12 = var6.getOwnerId();
               this.uI.g(var1, this.p(fI.s(var3) + Gi));
               this.a(var1, Gj, var12 == null ? zj : var12.toString());
            }
         } else if (this.a(var1, var3, var2, true)) {
            if (var5.equals(zj)) {
               var6.setOwner((UUID)null);
               this.a(var1, var3, Gk);
            } else if (var5.equals(xA) && var4.length >= 4) {
               Object var7 = null;
               if (var4[3].equalsIgnoreCase(yl) && var1 instanceof Player) {
                  var7 = ((Player)var1).getUniqueId();
               } else {
                  Player var8 = Bukkit.getPlayerExact(var4[3]);
                  if (var8 != null) {
                     var7 = var8.getUniqueId();
                  } else {
                     try {
                        var7 = UUID.fromString(var4[3]);
                     } catch (IllegalArgumentException var10) {
                        this.a(var1, Gl);
                        return;
                     }
                  }
               }

               var6.setOwner((UUID)var7);
               this.a(var1, var3, Gm + var7 + AT);
            } else {
               this.b(var1, var2);
            }
         }
      }
   }

   private void z(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               Navigator var10 = var3.jn();
               this.uI.g(var1, this.p(fI.s(var3) + Gn));
               this.a(var1, Go, String.valueOf(var10.isNavigating()));
               this.a(var1, Gp, String.valueOf(var10.iH()));
               Location var11 = var10.getTargetAsLocation();
               if (var11 != null && var11.getWorld() != null) {
                  this.a(var1, DB, var11.getWorld().getName() + Bf + this.a(var11));
               }

               this.a(var1, Gq, String.valueOf(var10.iI().jh()));
            }
         } else if (var5.equals(yi)) {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  var3.jn().cancelNavigation();
                  this.a(var1, var3, KP);
               }
            });
         } else if (var5.equals(zt)) {
            Boolean var9 = var4.length > 3 ? this.j(var4[3]) : null;
            if (var4.length > 3 && var9 == null) {
               this.a(var1, Da);
            } else {
               this.a(var3, () -> {
                  if (this.a(var1, var3, var2, true)) {
                     Navigator var5x = var3.jn();
                     boolean var6x = var9 == null ? !var5x.iH() : var9;
                     var5x.q(var6x);
                     this.a(var1, var3, KO + this.n(var6x) + AT);
                  }
               });
            }
         } else if (var5.equals(zu)) {
            if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               boolean var8 = var4[3].equalsIgnoreCase(ym);
               Double var7 = var8 ? 1.0 : this.m(var4[3]);
               if (var7 != null && Double.isFinite(var7) && !(var7 <= 0.0) && !(var7 > 10.0)) {
                  this.a(var3, () -> {
                     if (this.a(var1, var3, var2, true)) {
                        var3.jn().iI().g(var7.floatValue());
                        this.a(var1, var3, var8 ? KM : KN + var7 + AT);
                     }
                  });
               } else {
                  this.a(var1, Gr);
               }
            }
         } else if (var5.equals(zr)) {
            if (!(var1 instanceof Player)) {
               this.a(var1, Gs);
            } else {
               this.a((Player)var1, false, var4x -> this.a(var1, var2, var3, var4x));
            }
         } else if (var5.equals(zs)) {
            if (var1 instanceof Player) {
               this.a((Player)var1, false, var5x -> this.a(var3, () -> {
                  eB var6x = this.a(var1, var3, var4, 3, var5x);
                  if (var6x == null) {
                     this.b(var1, var2);
                  } else {
                     this.a(var1, var2, var3, var6x.LR);
                  }
               }));
            } else {
               eB var6 = this.a(var1, var3, var4, 3, null);
               if (var6 == null) {
                  this.b(var1, var2);
               } else {
                  this.a(var1, var2, var3, var6.LR);
               }
            }
         } else {
            this.b(var1, var2);
         }
      }
   }

   private void a(CommandSender var1, ew var2, NPC var3, Location var4) {
      this.a(var3, () -> {
         if (this.a(var1, var3, var2, true)) {
            if (!var3.nv()) {
               this.a(var1, KJ);
            } else {
               Location var5 = var3.jw().getLocation();
               if (var5.getWorld() != var4.getWorld()) {
                  this.a(var1, KK);
               } else {
                  var3.jn().q(false);
                  var3.jn().setTarget(var4);
                  this.a(var1, var3, KL + this.a(var4) + AT);
               }
            }
         }
      });
   }

   private void aa(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         boolean var5 = var4[2].equalsIgnoreCase(ym);
         String var6 = var4[2].replace('-', '_').toLowerCase(Locale.ROOT);
         if (Gt.equals(var6)) {
            var6 = Gu;
         }

         String var7 = var5 ? null : var6;
         this.a(var3, () -> {
            if (this.a(var1, var3, var2, true)) {
               if (var7 != null && !this.a(new String[]{wA, fI.s(var3), ""}).contains(var7)) {
                  this.a(var1, var7 + KE);
                  this.uI.g(var1, this.prefix() + KF + String.join(KG, this.a(new String[]{wA, fI.s(var3), ""})));
               } else {
                  var3.l(EntityPoseTrait.class).setPoseName(var7);
                  var3.b(NPC$NPCUpdate.PACKET);
                  this.a(var1, var3, var5 ? KH : KI + var7 + AT);
               }
            }
         });
      }
   }

   private void e(CommandSender var1, String[] var2) {
      if (!(var1 instanceof Player var3)) {
         this.a(var1, Gv);
      } else {
         Location var4 = var3.getLocation();
         Double var5 = this.m(this.b(var2, Gw));
         int var6 = 1;
         if (var5 == null && var2.length > 1 && !var2[1].startsWith(Gx)) {
            Double var7 = this.m(var2[1]);
            if (var7 != null) {
               var5 = var7;
               var6 = 2;
            }
         }

         if (var5 == null || Double.isFinite(var5) && !(var5 < 0.0)) {
            String var12 = this.b(var2, Dd);
            if (var12 == null && var2.length > var6 && !var2[var6].startsWith(De)) {
               var12 = var2[var6++];
            }

            EntityType var8 = this.s(var12);
            if (var12 != null && var8 == null) {
               this.a(var1, Gc + this.i(var12) + Bu);
            } else {
               String var9 = this.b(var2, Gd);
               if (var9 == null && var2.length > var6 && !var2[var6].startsWith(De)) {
                  var9 = var2[var6];
               }

               String var10 = this.normalize(this.b(var9, Al));
               Double var11 = var5;
               this.a(
                  this.uJ.hG(),
                  var6x -> {
                     ArrayList var7x = new ArrayList();

                     for (eA var9x : var6x) {
                        Location var10x = var9x.location;
                        if (var10x != null
                           && var10x.getWorld() == var4.getWorld()
                           && (var11 == null || !(var10x.distanceSquared(var4) > var11 * var11))
                           && (var8 == null || var9x.type == var8)) {
                           var7x.add(var9x);
                        }
                     }

                     Comparator var11x = Comparator.comparingDouble(var1xx -> var1xx.location.distanceSquared(var4));
                     if (var10.equals(Am)) {
                        var7x.sort(var11x.reversed());
                     } else if (var10.equals(Ai)) {
                        var7x.sort(Comparator.comparing(var0 -> var0.LQ, String.CASE_INSENSITIVE_ORDER));
                     } else if (!var10.equals(Aj) && !var10.equals(KC)) {
                        var7x.sort(var11x);
                     } else {
                        var7x.sort(Comparator.<eA, String>comparing(var0 -> var0.LQ, String.CASE_INSENSITIVE_ORDER).reversed());
                     }

                     this.a(var1, () -> this.a(var1, var7x, 1, KD, var4));
                  }
               );
            }
         } else {
            this.a(var1, Gy);
         }
      }
   }

   private void g(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wB);
      this.b(var2, () -> {
         if (this.a(var1, var2, var4, true)) {
            String var4x = fI.s(var2);
            var2.j(var1);
            this.fS();
            this.uI.g(var1, this.prefix() + KA + this.i(var4x) + KB);
         }
      });
   }

   private void fS() {
      long var1 = this.uR.incrementAndGet();
      NexusCoreAPI.in().a(() -> {
         if (this.uL.isEnabled() && this.uR.get() == var1) {
            this.uL.a(false, null);
         }
      }, 20L);
   }

   private void ab(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 4) {
         this.b(var1, var2);
      } else {
         Double var5 = this.m(var4[2]);
         Double var6 = this.m(var4[3]);
         if (var5 != null && var6 != null && Double.isFinite(var5) && Double.isFinite(var6)) {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  Location var6x = var3.nr();
                  if (var6x != null && var6x.getWorld() != null) {
                     var6x.setYaw(var5.floatValue());
                     var6x.setPitch((float)Math.max(-90.0, Math.min(90.0, var6)));
                     this.a(var3, var6x);
                     this.a(var1, var3, Ky + var5.floatValue() + Kz + var6x.getPitch() + AT);
                  } else {
                     this.a(var1, GV);
                  }
               }
            });
         } else {
            this.a(var1, Gz);
         }
      }
   }

   private void ac(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         boolean var5 = var4[2].equalsIgnoreCase(ym);
         Double var6 = var5 ? null : this.m(var4[2]);
         if (var5 || var6 != null && Double.isFinite(var6) && !(var6 <= 0.0) && !(var6 > 16.0)) {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  if (!var3.nv() || var3.jw() instanceof LivingEntity && ((LivingEntity)var3.jw()).getAttribute(Attribute.SCALE) != null) {
                     AttributeTrait var6x = var3.l(AttributeTrait.class);
                     if (var5) {
                        var6x.resetToDefaultValue(Attribute.SCALE);
                        this.a(var1, var3, Kw);
                     } else {
                        var6x.setAttributeValue(Attribute.SCALE, var6);
                        this.a(var1, var3, Kx + var6 + AT);
                     }
                  } else {
                     this.a(var1, Kv);
                  }
               }
            });
         } else {
            this.a(var1, GA);
         }
      }
   }

   private void h(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wE);
      Boolean var5 = var3.length > 2 ? this.j(var3[2]) : null;
      if (var3.length > 2 && var5 == null) {
         this.a(var1, Da);
      } else {
         this.b(var2, () -> {
            if (this.a(var1, var2, var4, true)) {
               EntityType var5x = var2.l(MobType.class).getType();
               if (var5x != EntityType.PLAYER) {
                  this.a(var1, Kt);
               } else {
                  boolean var6 = var5 == null ? var2.nw() : var5;
                  var2.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, !var6);
                  var2.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, !var6);
                  if (var2.nv()) {
                     lc.addOrRemoveFromPlayerList(var2.jw(), !var6);
                  }

                  this.a(var1, var2, Ku + this.n(var6) + AT);
               }
            }
         });
      }
   }

   private void ad(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = var4[2];
         this.b(var3, () -> {
            if (this.a(var1, var3, var2, true)) {
               EntityType var6 = var3.l(MobType.class).getType();
               if (var6 != EntityType.PLAYER && !var6.name().equals(Km)) {
                  this.a(var1, Kn);
               } else if (var5.equalsIgnoreCase(zF)) {
                  this.ae(var1, var2, var3, var4);
               } else {
                  MirrorTrait var7 = var3.l(MirrorTrait.class);
                  SkinTrait var8 = var3.l(SkinTrait.class);
                  if (var5.equalsIgnoreCase(zD)) {
                     if (!var7.isEnabled()) {
                        var7.setEnabled(true);
                     }

                     this.a(var1, var3, Ko);
                  } else if (var5.equalsIgnoreCase(xi)) {
                     if (var7.isEnabled()) {
                        var7.setEnabled(false);
                     }

                     var8.clearTexture();
                     this.uK.k(var3);
                     this.a(var1, var3, Kp);
                  } else if (var5.equalsIgnoreCase(zE)) {
                     String var9 = var8.getSkinName();
                     if (var9 == null || var9.trim().isEmpty()) {
                        this.a(var1, Kq);
                        return;
                     }

                     if (var7.isEnabled()) {
                        var7.setEnabled(false);
                     }

                     var8.setSkinName(var9, true);
                     this.a(var1, var3, Kr);
                  } else {
                     if (var7.isEnabled()) {
                        var7.setEnabled(false);
                     }

                     var8.setSkinName(var5, true);
                     this.a(var1, var3, Ks + this.i(var5) + AT);
                  }
               }
            }
         });
      }
   }

   private void ae(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 4) {
         this.b(var1, var2);
      } else {
         SkinLayers var5 = var3.l(SkinLayers.class);
         String var6 = this.normalize(var4[3]);
         if (var6.equals(wT)) {
            this.uI.g(var1, this.p(fI.s(var3) + GB));
            this.a(var1, GC, String.valueOf(var5.isVisible(jo.CAPE)));
            this.a(var1, GD, String.valueOf(var5.isVisible(jo.HAT)));
            this.a(var1, GE, String.valueOf(var5.isVisible(jo.JACKET)));
            this.a(var1, GF, String.valueOf(var5.isVisible(jo.LEFT_SLEEVE) && var5.isVisible(jo.RIGHT_SLEEVE)));
            this.a(var1, GG, String.valueOf(var5.isVisible(jo.LEFT_PANTS) && var5.isVisible(jo.RIGHT_PANTS)));
         } else {
            Boolean var7 = var4.length > 4 ? this.j(var4[4]) : null;
            if (var4.length > 4 && var7 == null) {
               this.a(var1, Da);
            } else {
               if (var7 == null) {
                  if (var6.equals(zG)) {
                     var7 = !var5.isVisible(jo.CAPE)
                        || !var5.isVisible(jo.HAT)
                        || !var5.isVisible(jo.JACKET)
                        || !var5.isVisible(jo.LEFT_SLEEVE)
                        || !var5.isVisible(jo.RIGHT_SLEEVE)
                        || !var5.isVisible(jo.LEFT_PANTS)
                        || !var5.isVisible(jo.RIGHT_PANTS);
                  } else if (var6.equals(zH)) {
                     var7 = !var5.isVisible(jo.CAPE);
                  } else if (var6.equals(zI)) {
                     var7 = !var5.isVisible(jo.HAT);
                  } else if (var6.equals(zJ)) {
                     var7 = !var5.isVisible(jo.JACKET);
                  } else if (var6.equals(zK)) {
                     var7 = !var5.isVisible(jo.LEFT_SLEEVE) || !var5.isVisible(jo.RIGHT_SLEEVE);
                  } else if (var6.equals(zL)) {
                     var7 = !var5.isVisible(jo.LEFT_PANTS) || !var5.isVisible(jo.RIGHT_PANTS);
                  }
               }

               if (var7 == null) {
                  this.a(var1, GH + this.i(var4[3]) + Bu);
               } else {
                  if (var6.equals(zG)) {
                     if (var7) {
                        var5.show();
                     } else {
                        var5.hide();
                     }
                  } else if (var6.equals(zH)) {
                     var5.setVisible(jo.CAPE, var7);
                  } else if (var6.equals(zI)) {
                     var5.setVisible(jo.HAT, var7);
                  } else if (var6.equals(zJ)) {
                     var5.setVisible(jo.JACKET, var7);
                  } else if (var6.equals(zK)) {
                     var5.setVisible(jo.LEFT_SLEEVE, var7);
                     var5.setVisible(jo.RIGHT_SLEEVE, var7);
                  } else {
                     if (!var6.equals(zL)) {
                        this.a(var1, GH + this.i(var4[3]) + Bu);
                        return;
                     }

                     var5.setVisible(jo.LEFT_PANTS, var7);
                     var5.setVisible(jo.RIGHT_PANTS, var7);
                  }

                  this.a(var1, var3, var6 + GI + this.n(var7) + AT);
               }
            }
         }
      }
   }

   private void af(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         if (this.a(var1, var3, var2, !var5.equals(wT))) {
            if (var5.equals(wT)) {
               this.uI.g(var1, this.p(fI.s(var3) + GJ));
               this.a(var1, Fp, String.valueOf(var3.mU().a(NPC$Metadata.SILENT, false)));
               this.a(var1, GK, this.v(var3.mU().a(NPC$Metadata.AMBIENT_SOUND)));
               this.a(var1, GL, this.v(var3.mU().a(NPC$Metadata.HURT_SOUND)));
               this.a(var1, GM, this.v(var3.mU().a(NPC$Metadata.DEATH_SOUND)));
            } else if (var5.equals(yz)) {
               var3.mU().c(NPC$Metadata.AMBIENT_SOUND);
               var3.mU().c(NPC$Metadata.HURT_SOUND);
               var3.mU().c(NPC$Metadata.DEATH_SOUND);
               var3.mU().c(NPC$Metadata.SILENT);
               this.a(var1, var3, GN);
            } else if (var5.equals(zg)) {
               Boolean var9 = var4.length > 3 ? this.j(var4[3]) : null;
               if (var4.length > 3 && var9 == null) {
                  this.a(var1, Da);
               } else {
                  boolean var10 = var3.mU().a(NPC$Metadata.SILENT, false);
                  boolean var11 = var9 == null ? !var10 : var9;
                  var3.mU().c(NPC$Metadata.SILENT, var11);
                  this.a(var1, var3, GO + (var11 ? GP : GQ));
               }
            } else {
               NPC$Metadata var6 = this.u(var5);
               if (var6 != null && var4.length >= 4) {
                  String var7 = this.normalize(var4[3]);
                  if (var7.equals(ym)) {
                     var3.mU().c(var6);
                  } else if (var7.equals(zn)) {
                     var3.mU().c(var6, "");
                  } else {
                     if (!var7.matches(GR)) {
                        this.a(var1, GS);
                        return;
                     }

                     var3.mU().c(var6, var7);
                     var3.mU().c(NPC$Metadata.SILENT, false);
                  }

                  String var8 = Character.toUpperCase(var5.charAt(0)) + var5.substring(1);
                  this.a(var1, var3, var8 + GT + this.v(var3.mU().a(var6)) + AT);
               } else {
                  this.b(var1, var2);
               }
            }
         }
      }
   }

   private void i(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wJ);
      if (!(var1 instanceof Player var5)) {
         this.a(var1, GU);
      } else if (this.a(var1, var2, var4, false)) {
         Location var6 = var2.nr();
         if (var6 != null && var6.getWorld() != null) {
            Location var7 = var6.clone();
            NexusCoreAPI.in().a(var5, () -> {
               SpigotUtil.b(var5, var7, TeleportCause.COMMAND);
               this.a(var1, var2, Kl);
            });
         } else {
            this.a(var1, GV);
         }
      }
   }

   private void j(CommandSender var1, NPC var2, String[] var3) {
      ew var4 = this.uC.g(wK);
      Boolean var5 = var3.length > 2 ? this.j(var3[2]) : null;
      if (var3.length > 2 && var5 == null) {
         this.a(var1, Da);
      } else {
         this.a(var2, () -> {
            if (this.a(var1, var2, var4, true)) {
               LookClose var5x = var2.l(LookClose.class);
               boolean var6 = var5 == null ? !var5x.isEnabled() : var5;
               var5x.lookClose(var6);
               this.a(var1, var2, Kk + this.n(var6) + AT);
            }
         });
      }
   }

   private void ag(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         boolean var5 = var4[2].equalsIgnoreCase(ym);
         Double var6 = var5 ? null : this.m(var4[2]);
         if (var5 || var6 != null && Double.isFinite(var6) && !(var6 < 0.0)) {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  LookClose var6x = var3.l(LookClose.class);
                  double var7 = var5 ? gw.DEFAULT_LOOK_CLOSE_RANGE.asDouble() : var6;
                  var6x.setRange(var7);
                  this.a(var1, var3, var5 ? Kh + uw.format(var7) + Ki : Kj + uw.format(var7) + AT);
               }
            });
         } else {
            this.a(var1, GW);
         }
      }
   }

   private void ah(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         EntityType var5 = this.s(var4[2]);
         if (var5 == null) {
            this.a(var1, Gc + this.i(var4[2]) + Bu);
         } else {
            this.b(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  try {
                     if (var3.mU().b(NPC$Metadata.NPC_SPAWNING_IN_PROGRESS)) {
                        this.a(var1, Kc);
                        return;
                     }

                     Location var5x = var3.l(CurrentLocation.class).getLocation();
                     boolean var6 = var3.jw() != null;
                     if (var6 && !var3.a(DespawnReason.PENDING_RESPAWN)) {
                        this.a(var1, Kd);
                        return;
                     }

                     Runnable var7 = () -> {
                        try {
                           var3.c(var5);
                           this.uJ.q(var3);
                           if (var5 != EntityType.PLAYER) {
                              var3.mU().c(NPC$Metadata.REMOVE_FROM_PLAYERLIST, true);
                              var3.mU().c(NPC$Metadata.REMOVE_FROM_TABLIST, true);
                              MirrorTrait var6x = var3.n(MirrorTrait.class);
                              if (var6x != null && var6x.isEnabled()) {
                                 var6x.setEnabled(false);
                              }
                           }

                           if (!var6 || var5x == null || var5x.getWorld() == null) {
                              this.a(var1, var3, Kf + var5.name().toLowerCase(Locale.ROOT) + AT);
                              return;
                           }

                           if (!var3.a(var5x, SpawnReason.RESPAWN, var4xxx -> this.a(var1, var3, Kf + var5.name().toLowerCase(Locale.ROOT) + AT))) {
                              this.a(var1, Kg);
                           }
                        } catch (IllegalArgumentException var7x) {
                           this.a(var1, Ke);
                        }
                     };
                     if (var6 && var5x != null && var5x.getWorld() != null) {
                        NexusCoreAPI.in().a(var5x, var7, 1L);
                     } else {
                        var7.run();
                     }
                  } catch (IllegalArgumentException var8) {
                     this.a(var1, Ke);
                  }
               }
            });
         }
      }
   }

   private void ai(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         if (var5.equals(yh)) {
            this.ak(var1, var2, var3, var4);
         } else if (var5.equals(zO)) {
            this.aj(var1, var2, var3, var4);
         } else if (!var5.equals(zG) && !var5.equals(zM) && !var5.equals(zN)) {
            this.a(var1, GX);
         } else {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  PlayerFilter var5x = var3.l(PlayerFilter.class);
                  if (var5.equals(zG)) {
                     var5x.clear();
                     var5x.setDenylist();
                  } else if (var5.equals(zM)) {
                     var5x.clear();
                     var5x.setAllowlist();
                     var5x.addPermission(this.x(fI.s(var3)));
                  } else {
                     Object var6 = var5x.getPlayerUUIDs() == null ? Collections.emptySet() : new LinkedHashSet<>(var5x.getPlayerUUIDs());
                     var5x.clear();
                     var5x.setPlayers((Set<UUID>)var6);
                     var5x.setAllowlist();
                  }

                  var5x.recalculate();
                  var3.mU().f(FT, var5);
                  this.a(var1, var3, Kb + var5 + AT);
               }
            });
         }
      }
   }

   private void aj(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 4) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[3]);
         if (var5.equals(vV)) {
            if (this.a(var1, var3, var2, false)) {
               PlayerFilter var9 = var3.l(PlayerFilter.class);
               this.uI.g(var1, this.p(fI.s(var3) + GY));
               if (var9.getPermissions().isEmpty()) {
                  this.uI.g(var1, GZ);
               } else {
                  for (String var8 : var9.getPermissions()) {
                     this.uI.g(var1, CK + this.i(var8));
                  }
               }
            }
         } else if ((var5.equals(xz) || var5.equals(wB)) && var4.length >= 5) {
            String var6 = var4[4].trim().toLowerCase(Locale.ROOT);
            if (!var6.matches(Ha)) {
               this.a(var1, Hb);
            } else {
               this.a(var3, () -> {
                  if (this.a(var1, var3, var2, true)) {
                     PlayerFilter var6x = var3.l(PlayerFilter.class);
                     var6x.setAllowlist();
                     if (var5.equals(xz)) {
                        var6x.addPermission(var6);
                     } else {
                        var6x.removePermission(var6);
                     }

                     var6x.recalculate();
                     var3.mU().f(FT, zM);
                     this.a(var1, var3, JY + this.i(var6) + Bf + (var5.equals(xz) ? JZ : Ka));
                  }
               });
            }
         } else {
            this.b(var1, var2);
         }
      }
   }

   private void ak(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 4) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[3]);
         if (var5.equals(vV)) {
            if (this.a(var1, var3, var2, false)) {
               PlayerFilter var12 = var3.l(PlayerFilter.class);
               this.uI.g(var1, this.p(fI.s(var3) + Hc));
               Set var7 = var12.getPlayerUUIDs();
               if (var7 != null && !var7.isEmpty()) {
                  for (UUID var9 : var7) {
                     OfflinePlayer var10 = Bukkit.getOfflinePlayer(var9);
                     String var11 = var10.getName();
                     this.uI.g(var1, CK + this.i(var11 == null ? var9.toString() : var11) + He + var9 + Hf);
                  }
               } else {
                  this.uI.g(var1, Hd);
               }
            }
         } else if ((var5.equals(xz) || var5.equals(wB)) && var4.length >= 5) {
            OfflinePlayer var6 = this.o(var4[4]);
            if (var6 == null) {
               this.a(var1, Hg + this.i(var4[4]) + Bu);
            } else {
               this.a(
                  var3,
                  () -> {
                     if (this.a(var1, var3, var2, true)) {
                        PlayerFilter var6x = var3.l(PlayerFilter.class);
                        var6x.setAllowlist();
                        if (var5.equals(xz)) {
                           var6x.addPlayer(var6.getUniqueId());
                        } else {
                           var6x.removePlayer(var6.getUniqueId());
                        }

                        var6x.recalculate();
                        var3.mU().f(FT, zN);
                        this.a(
                           var1,
                           var3,
                           JU + this.i(var6.getName() == null ? var6.getUniqueId().toString() : var6.getName()) + Bf + (var5.equals(xz) ? JV : JW) + JX
                        );
                     }
                  }
               );
            }
         } else {
            this.b(var1, var2);
         }
      }
   }

   private void al(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         Integer var5;
         if (var4[2].equalsIgnoreCase(ym)) {
            var5 = null;
         } else if (var4[2].equalsIgnoreCase(zS)) {
            var5 = Integer.MAX_VALUE;
         } else if (var4[2].equalsIgnoreCase(zT)) {
            var5 = 0;
         } else {
            var5 = this.q(var4[2]);
            if (var5 == null || var5 < 0) {
               this.a(var1, Hh);
               return;
            }
         }

         Integer var6 = var5;
         this.a(var3, () -> {
            if (this.a(var1, var3, var2, true)) {
               if (var6 == null) {
                  var3.mU().c(NPC$Metadata.TRACKING_RANGE);
               } else {
                  var3.mU().c(NPC$Metadata.TRACKING_RANGE, var6);
               }

               var3.b(NPC$NPCUpdate.PACKET);
               this.a(var1, var3, JR + (var6 == null ? ym : (var6 == Integer.MAX_VALUE ? JS : (var6 == 0 ? JT : var6.toString()))) + AT);
            }
         });
      }
   }

   private void am(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         Waypoints var6 = var3.l(Waypoints.class);
         ks var7 = var6.getCurrentProvider() instanceof ks ? (ks)var6.getCurrentProvider() : null;
         if (var5.equals(wT)) {
            if (this.a(var1, var3, var2, false)) {
               this.uI.g(var1, this.p(fI.s(var3) + Hi));
               this.a(var1, DA, String.valueOf(var7 != null));
               if (var7 != null) {
                  this.a(var1, Hj, String.valueOf(var7.sn()));
                  this.a(var1, Hk, String.valueOf(var7.so()));
                  this.a(var1, Ew, var7.sk() < 0 ? ym : this.z(var7.sk() * 50L));
                  this.a(var1, FW, String.valueOf(var7.sp()));
                  this.a(var1, Gp, String.valueOf(var7.iH()));
                  this.a(var1, Hl, String.valueOf(var7.sl().size()));
               }
            }
         } else if (this.a(var1, var3, var2, true)) {
            if (var5.equals(yo)) {
               if (var7 == null) {
                  if (!var6.setWaypointProvider(wQ)) {
                     this.a(var1, Hm);
                     return;
                  }

                  var7 = (ks)var6.getCurrentProvider();
               }

               if (var4.length > 3) {
                  Integer var15 = this.q(var4[3]);
                  Integer var21 = var4.length > 4 ? this.q(var4[4]) : var7.so();
                  if (!this.a(var15, var21)) {
                     this.a(var1, Hn);
                     return;
                  }

                  var7.s(var15, var21);
               }

               var7.q(false);
               this.a(var1, var3, Ho);
            } else if (var5.equals(yp)) {
               if (var7 != null) {
                  var3.jn().cancelNavigation();
                  var6.setWaypointProvider(zw);
               }

               this.a(var1, var3, Hp);
            } else if (var7 == null) {
               this.a(var1, Hq + fI.s(var3) + Hr);
            } else if (var5.equals(zy)) {
               if (var4.length < 4) {
                  this.b(var1, var2);
               } else {
                  Integer var14 = this.q(var4[3]);
                  Integer var20 = var4.length > 4 ? this.q(var4[4]) : var7.so();
                  if (!this.a(var14, var20)) {
                     this.a(var1, Hn);
                  } else {
                     var7.s(var14, var20);
                     this.a(var1, var3, Hs + var14 + Ht + var20 + AT);
                  }
               }
            } else if (!var5.equals(yM)) {
               if (!var5.equals(yS) && !var5.equals(zt)) {
                  if (var5.equals(wc)) {
                     if (var4.length < 4) {
                        this.b(var1, var2);
                        return;
                     }

                     String var13 = this.normalize(var4[3]);
                     if (var13.equals(vV)) {
                        this.uI.g(var1, this.p(fI.s(var3) + Hz));
                        int var19 = 0;

                        for (Location var11 : var7.sl()) {
                           this.uI.g(var1, vB + ++var19 + vC + this.i(var11.getWorld() == null ? Et : var11.getWorld().getName() + Bf + this.a(var11)));
                        }

                        if (var19 == 0) {
                           this.uI.g(var1, HA);
                        }

                        return;
                     }

                     if (var13.equals(xB)) {
                        ArrayList var18 = new ArrayList<>(var7.sl());
                        var7.n(var18);
                        this.a(var1, var3, HB + var18.size() + HC);
                        return;
                     }

                     if (var13.equals(zA)) {
                        if (!(var1 instanceof Player)) {
                           this.a(var1, HD);
                           return;
                        }

                        this.a((Player)var1, false, var3x -> this.a(var3, () -> {
                           Waypoints var4x = var3.l(Waypoints.class);
                           if (!(var4x.getCurrentProvider() instanceof ks)) {
                              this.a(var1, JP);
                           } else {
                              ((ks)var4x.getCurrentProvider()).s(var3x);
                              this.a(var1, var3, JQ + this.a(var3x) + AT);
                           }
                        }));
                        return;
                     }
                  }

                  this.b(var1, var2);
               } else {
                  Boolean var12 = var4.length > 3 ? this.j(var4[3]) : null;
                  if (var4.length > 3 && var12 == null) {
                     this.a(var1, Da);
                  } else {
                     if (var5.equals(yS)) {
                        boolean var16 = var12 == null ? !var7.sp() : var12;
                        var7.v(var16);
                        this.a(var1, var3, Hx + this.n(var16) + AT);
                     } else {
                        boolean var17 = var12 == null ? !var7.iH() : var12;
                        var7.q(var17);
                        this.a(var1, var3, Hy + this.n(var17) + AT);
                     }
                  }
               }
            } else if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               boolean var8 = var4[3].equalsIgnoreCase(ym);
               Long var9 = var8 ? -1L : this.n(var4[3]);
               if (var9 != null && (var8 || var9 > 0L) && var9 <= 107374182350L) {
                  int var10 = var8 ? -1 : (int)Math.max(1L, (var9 + 49L) / 50L);
                  var7.setDelay(var10);
                  this.a(var1, var3, var8 ? Hv : Hw + this.z(var10 * 50L) + AT);
               } else {
                  this.a(var1, Hu);
               }
            }
         }
      }
   }

   private void an(CommandSender var1, ew var2, NPC var3, String[] var4) {
      if (var4.length < 3) {
         this.b(var1, var2);
      } else {
         String var5 = this.normalize(var4[2]);
         if (var5.equals(vV)) {
            if (this.a(var1, var3, var2, false)) {
               Waypoints var15 = var3.l(Waypoints.class);
               kx var16 = var15.getCurrentProvider();
               this.uI.g(var1, this.p(fI.s(var3) + HE));
               this.a(var1, HF, var15.getCurrentProviderName());
               this.a(var1, Gp, String.valueOf(var16 != null && var16.iH()));
               if (!(var16 instanceof ky)) {
                  this.uI.g(var1, HG);
               } else {
                  int var8 = 0;

                  for (kv var10 : ((ky)var16).rO()) {
                     Location var11 = var10.getLocation();
                     this.uI.g(var1, vB + ++var8 + vC + this.i(var11.getWorld() == null ? Et : var11.getWorld().getName() + Bf + this.a(var11)));
                  }

                  if (var8 == 0) {
                     this.uI.g(var1, HH);
                  }
               }
            }
         } else if (var5.equals(zv)) {
            if (var4.length < 4) {
               this.b(var1, var2);
            } else {
               String var14 = this.normalize(var4[3]);
               this.a(var3, () -> {
                  if (this.a(var1, var3, var2, true)) {
                     if (!var3.l(Waypoints.class).setWaypointProvider(var14)) {
                        this.a(var1, JN + this.i(var4[3]) + Bu);
                     } else {
                        this.a(var1, var3, JO + var14 + AT);
                     }
                  }
               });
            }
         } else if (var5.equals(zt)) {
            Boolean var13 = var4.length > 3 ? this.j(var4[3]) : null;
            if (var4.length > 3 && var13 == null) {
               this.a(var1, Da);
            } else {
               this.a(var3, () -> {
                  if (this.a(var1, var3, var2, true)) {
                     kx var5x = var3.l(Waypoints.class).getCurrentProvider();
                     if (var5x == null) {
                        this.a(var1, JL);
                     } else {
                        boolean var6x = var13 == null ? !var5x.iH() : var13;
                        var5x.q(var6x);
                        this.a(var1, var3, JM + this.n(var6x) + AT);
                     }
                  }
               });
            }
         } else if (var5.equals(xz)) {
            Integer var12 = this.q(this.b(var4, HI));
            if (var4.length <= 3 || !var4[3].equalsIgnoreCase(zr)) {
               eB var7 = this.a(var1, var3, var4, 3);
               if (var7 == null) {
                  this.b(var1, var2);
               } else {
                  this.a(var1, var2, var3, var7.LR, var12);
               }
            } else if (!(var1 instanceof Player)) {
               this.a(var1, HJ);
            } else {
               this.a((Player)var1, false, var5x -> this.a(var1, var2, var3, var5x, var12));
            }
         } else if (var5.equals(xB)) {
            this.a(var3, () -> {
               if (this.a(var1, var3, var2, true)) {
                  List var4x = this.a(var3);
                  if (var4x == null) {
                     this.a(var1, JJ);
                  } else {
                     int var5x = var4x.size();
                     var4x.clear();
                     var3.jn().cancelNavigation();
                     this.a(var1, var3, HB + var5x + JK);
                  }
               }
            });
         } else if (var5.equals(wB) && var4.length >= 4) {
            Integer var6 = this.q(var4[3]);
            if (var6 != null && var6 >= 1) {
               this.a(var3, () -> {
                  if (this.a(var1, var3, var2, true)) {
                     List var5x = this.a(var3);
                     if (var5x == null) {
                        this.a(var1, JH);
                     } else if (var6 > var5x.size()) {
                        this.a(var1, JI + var5x.size() + AT);
                     } else {
                        var5x.remove(var6 - 1);
                        this.a(var1, var3, JF + var6 + Dv);
                     }
                  }
               });
            } else {
               this.a(var1, HK);
            }
         } else {
            this.b(var1, var2);
         }
      }
   }

   void a(CommandSender var1, String var2, List<NPC> var3) {
      StringBuilder var4 = new StringBuilder();
      int var5 = Math.min(var3.size(), 5);

      for (int var6 = 0; var6 < var5; var6++) {
         if (var4.length() > 0) {
            var4.append(FA);
         }

         NPC var7 = (NPC)var3.get(var6);
         var4.append(fI.s(var7));
      }

      this.a(var1, Ch + this.i(var2) + HL + var4 + HM);
   }

   void a(CommandSender var1, String var2) {
      this.uI.a(var1, var2);
   }

   void b(CommandSender var1, ew var2) {
      this.uI.d(var1, this.l(var2.fP()), var2.fM());
   }

   String i(String var1) {
      String var2 = ChatColor.stripColor(var1 == null ? "" : var1);
      return var2 == null ? "" : var2.replace(HN, "").replace(HO, "");
   }

   private List<String> fT() {
      ArrayList var1 = new ArrayList();

      for (Attribute var5 : Attribute.values()) {
         var1.add(var5.getKey().toString());
      }

      var1.add(ym);
      return var1;
   }

   private List<String> fU() {
      ArrayList var1 = new ArrayList();

      for (EntityType var5 : EntityType.values()) {
         if (var5 != EntityType.UNKNOWN) {
            var1.add(var5.name().toLowerCase(Locale.ROOT));
         }
      }

      return var1;
   }

   private List<String> a(String[] var1) {
      EntityType var2 = EntityType.PLAYER;
      if (var1.length > 1) {
         fJ var3 = this.uJ.bi(var1[1]);
         NPC var4 = var3.hN();
         if (var4 != null) {
            MobType var5 = var4.n(MobType.class);
            var2 = var5 == null ? EntityType.PLAYER : var5.getType();
         }
      }

      return fB.b(var2);
   }

   private List<String> fV() {
      ArrayList var1 = new ArrayList();

      for (World var3 : Bukkit.getWorlds()) {
         var1.add(var3.getName());
      }

      return var1;
   }

   private Boolean j(String var1) {
      if (var1 == null) {
         return null;
      } else if (var1.equalsIgnoreCase(zC) || var1.equalsIgnoreCase(HP) || var1.equalsIgnoreCase(HQ) || var1.equalsIgnoreCase(HR)) {
         return Boolean.TRUE;
      } else {
         return !var1.equalsIgnoreCase(xQ) && !var1.equalsIgnoreCase(HS) && !var1.equalsIgnoreCase(xD) && !var1.equalsIgnoreCase(HT) ? null : Boolean.FALSE;
      }
   }

   private boolean k(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT).replace(Bf, "");
      return var2.contains(HU) || var2.contains(HV);
   }

   private boolean b(CommandSender var1, String var2) {
      if (var2 != null && !var2.trim().isEmpty()) {
         if (var2.length() > 512) {
            this.a(var1, HX);
            return false;
         } else if (this.k(var2)) {
            this.a(var1, HY);
            return false;
         } else {
            return true;
         }
      } else {
         this.a(var1, HW);
         return false;
      }
   }

   private boolean c(CommandSender var1, String var2) {
      if (var2 != null && !var2.trim().isEmpty()) {
         if (var2.length() > 512) {
            this.a(var1, Ia);
            return false;
         } else if (this.k(var2)) {
            this.a(var1, Ib);
            return false;
         } else {
            return true;
         }
      } else {
         this.a(var1, HZ);
         return false;
      }
   }

   private String a(Location var1) {
      return uw.format(var1.getX()) + Bf + uw.format(var1.getY()) + Bf + uw.format(var1.getZ());
   }

   private String a(Double var1, String var2) {
      return var1 == null ? var2 : uw.format(var1);
   }

   private String a(float var1, String var2) {
      return var1 < 0.0F ? var2 : uw.format(var1);
   }

   private Location a(CommandSender var1, String[] var2, World var3, int var4) {
      Location var5 = var1 instanceof Player ? ((Player)var1).getLocation().clone() : null;
      int var6 = this.a(var2, Ic, Id);
      if (var6 < 0) {
         if (var2.length >= var4 + 4) {
            World var13 = Bukkit.getWorld(var2[var4]);
            if (var13 == null) {
               return null;
            } else {
               Location var14 = var5 == null ? new Location(var13, 0.0, 0.0, 0.0) : var5;
               Double var15 = this.a(var2[var4 + 1], var14.getX());
               Double var16 = this.a(var2[var4 + 2], var14.getY());
               Double var17 = this.a(var2[var4 + 3], var14.getZ());
               return var15 != null && var16 != null && var17 != null ? new Location(var13, var15, var16, var17, var14.getYaw(), var14.getPitch()) : null;
            }
         } else {
            if (var5 != null && var3 != null) {
               var5.setWorld(var3);
            }

            return var5;
         }
      } else if (var6 + 1 >= var2.length) {
         return null;
      } else {
         World var7 = var3 != null ? var3 : (var5 == null ? null : var5.getWorld());
         Location var8 = var5 == null ? new Location(var7, 0.0, 0.0, 0.0) : var5;
         String[] var9;
         if (!var2[var6 + 1].contains(Ie) && !var2[var6 + 1].contains(AY)) {
            if (var6 + 3 >= var2.length) {
               return null;
            }

            var9 = new String[]{var2[var6 + 1], var2[var6 + 2], var2[var6 + 3]};
         } else {
            var9 = var2[var6 + 1].split(If);
         }

         if (var9.length != 3) {
            return null;
         } else {
            Double var10 = this.a(var9[0], var8.getX());
            Double var11 = this.a(var9[1], var8.getY());
            Double var12 = this.a(var9[2], var8.getZ());
            return var10 != null && var11 != null && var12 != null ? new Location(var7, var10, var11, var12, var8.getYaw(), var8.getPitch()) : null;
         }
      }
   }

   private Double a(String var1, double var2) {
      if (var1.startsWith(xr)) {
         if (var1.length() == 1) {
            return var2;
         } else {
            Double var4 = this.m(var1.substring(1));
            return var4 == null ? null : var2 + var4;
         }
      } else {
         return this.m(var1);
      }
   }

   private String b(String var1, String var2) {
      return var1 == null ? var2 : var1;
   }

   private String l(String var1) {
      return var1;
   }

   private Double m(String var1) {
      if (var1 == null) {
         return null;
      } else {
         try {
            return Double.valueOf(var1);
         } catch (NumberFormatException var3) {
            return null;
         }
      }
   }

   private Long n(String var1) {
      if (!var1.equalsIgnoreCase(xD) && !var1.equals(xl)) {
         Matcher var2 = ux.matcher(var1);
         if (!var2.matches()) {
            return null;
         } else {
            long var3;
            try {
               var3 = Long.parseLong(var2.group(1));
            } catch (NumberFormatException var8) {
               return null;
            }

            String var5 = var2.group(2).toLowerCase(Locale.ROOT);
            long var6;
            if (var5.equals(Ig)) {
               var6 = 1L;
            } else if (var5.equals(Ih)) {
               var6 = 1000L;
            } else if (var5.equals(Ii) || var5.equals(Ij)) {
               var6 = 60000L;
            } else if (var5.equals(Ik)) {
               var6 = 3600000L;
            } else {
               var6 = 86400000L;
            }

            return var3 > Long.MAX_VALUE / var6 ? null : var3 * var6;
         }
      } else {
         return 0L;
      }
   }

   private String a(Equipment$EquipmentSlot var1) {
      switch (var1) {
         case HAND:
            return Il;
         case OFF_HAND:
            return Im;
         case HELMET:
            return In;
         case CHESTPLATE:
            return Io;
         case LEGGINGS:
            return Ip;
         case BOOTS:
            return Iq;
         case BODY:
            return Ad;
         case SADDLE:
            return Ae;
         default:
            return var1.name().toLowerCase(Locale.ROOT);
      }
   }

   private String a(String[] var1, int var2) {
      for (int var3 = var2; var3 < var1.length; var3++) {
         if (!var1[var3].startsWith(De)) {
            return var1[var3];
         }

         if (!var1[var3].contains(Ir) && !var1[var3].equalsIgnoreCase(Gf) && !var1[var3].equalsIgnoreCase(Gg)) {
            var3++;
         }
      }

      return null;
   }

   private String z(long var1) {
      if (var1 <= 0L) {
         return xD;
      } else if (var1 % 3600000L == 0L) {
         return var1 / 3600000L + Ik;
      } else if (var1 % 60000L == 0L) {
         return var1 / 60000L + Ij;
      } else {
         return var1 % 1000L == 0L ? var1 / 1000L + Ih : var1 + Ig;
      }
   }

   private OfflinePlayer o(String var1) {
      Player var2 = Bukkit.getPlayerExact(var1);
      if (var2 != null) {
         return var2;
      } else {
         try {
            return Bukkit.getOfflinePlayer(UUID.fromString(var1));
         } catch (IllegalArgumentException var7) {
            for (OfflinePlayer var6 : Bukkit.getOfflinePlayers()) {
               if (var6.getName() != null && var6.getName().equalsIgnoreCase(var1)) {
                  return var6;
               }
            }

            return null;
         }
      }
   }

   private boolean a(String[] var1, String var2) {
      for (String var6 : var1) {
         if (var6.equalsIgnoreCase(var2)) {
            return true;
         }
      }

      return false;
   }

   private String p(String var1) {
      return this.uI.p(this.i(var1));
   }

   private void a(CommandSender var1, String var2, String var3) {
      this.uI.c(var1, var2, this.i(var3));
   }

   private Integer q(String var1) {
      if (var1 == null) {
         return null;
      } else {
         try {
            return Integer.valueOf(var1);
         } catch (NumberFormatException var3) {
            return null;
         }
      }
   }

   private boolean c(String var1, String var2) {
      if (!var1.equals(Is) && !var1.equals(It)) {
         return false;
      } else {
         String var3 = var2.startsWith(FC) ? var2.substring(1) : var2;
         String var4 = var3.trim().split(Iu)[0].toLowerCase(Locale.ROOT);
         int var5 = var4.indexOf(58);
         if (var5 >= 0) {
            var4 = var4.substring(var5 + 1);
         }

         return var4.equals(Iv) || var4.equals(Iw) || var4.equals(yi) || var4.equals(uY) || var4.equals(Ix);
      }
   }

   private String b(String[] var1, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = var2; var4 < var1.length; var4++) {
         if (var3.length() > 0) {
            var3.append(' ');
         }

         var3.append(var1[var4]);
      }

      return var3.toString();
   }

   private List<kv> a(NPC var1) {
      kx var2 = var1.l(Waypoints.class).getCurrentProvider();
      return !(var2 instanceof kl) ? null : (List)((kl)var2).rO();
   }

   private void a(NPC var1, Location var2) {
      var1.l(CurrentLocation.class).setLocation(var2);
      if (var1.nv()) {
         var1.a(var2, TeleportCause.COMMAND);
      }
   }

   private String normalize(String var1) {
      return var1.toLowerCase(Locale.ROOT).replace('-', '_');
   }

   private String b(String[] var1, String var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         if (var1[var3].equalsIgnoreCase(var2)) {
            return var3 + 1 < var1.length ? var1[var3 + 1] : null;
         }

         if (var1[var3].regionMatches(true, 0, var2 + Ir, 0, var2.length() + 1)) {
            return var1[var3].substring(var2.length() + 1);
         }
      }

      return null;
   }

   private int a(String[] var1, String... var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         for (String var7 : var2) {
            if (var1[var3].equalsIgnoreCase(var7)) {
               return var3;
            }
         }
      }

      return -1;
   }

   private Attribute r(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      String var3 = var2.startsWith(Iy) ? var2.substring(Iy.length()) : var2;
      String var4 = var3.startsWith(Iz) ? var3.substring(Iz.length()) : var3;
      return SpigotUtil.a(Registry.ATTRIBUTE, var2, var3, var4);
   }

   private eB a(CommandSender var1, NPC var2, String[] var3, int var4, Location var5) {
      ArrayList var6 = new ArrayList();
      String var7 = this.b(var3, Dg);

      for (int var8 = var4; var8 < var3.length; var8++) {
         String var9 = var3[var8];
         if (!var9.equalsIgnoreCase(Gf) && !var9.equalsIgnoreCase(Gg) && !var9.equalsIgnoreCase(xu)) {
            if (var9.equalsIgnoreCase(Dg)) {
               var8++;
            } else if (!var9.startsWith(IA)) {
               var6.add(var9);
            }
         }
      }

      String[] var19;
      byte var20;
      if (var6.isEmpty() || !((String)var6.get(0)).contains(Ie) && !((String)var6.get(0)).contains(AY)) {
         if (var6.size() < 3) {
            return null;
         }

         var19 = new String[]{(String)var6.get(0), (String)var6.get(1), (String)var6.get(2)};
         var20 = 3;
      } else {
         var19 = ((String)var6.get(0)).split(If);
         var20 = 1;
      }

      if (var19.length != 3) {
         return null;
      } else {
         Location var10 = var2.nr();
         Location var11 = var5 != null ? var5 : (var10 == null ? new Location(null, 0.0, 0.0, 0.0) : var10);
         String var12 = var7 != null ? var7 : (var6.size() > var20 ? (String)var6.get(var20) : null);
         World var13 = var12 == null ? var11.getWorld() : Bukkit.getWorld(var12);
         if (var13 == null) {
            this.a(var1, var12 == null ? IB : Dh + this.i(var12) + Di);
            return null;
         } else {
            Double var14 = this.a(var19[0], var11.getX());
            Double var15 = this.a(var19[1], var11.getY());
            Double var16 = this.a(var19[2], var11.getZ());
            if (var14 != null && var15 != null && var16 != null) {
               float var17 = var10 == null ? var11.getYaw() : var10.getYaw();
               float var18 = var10 == null ? var11.getPitch() : var10.getPitch();
               return new eB(new Location(var13, var14, var15, var16, var17, var18));
            } else {
               return null;
            }
         }
      }
   }

   private eB a(CommandSender var1, NPC var2, String[] var3, int var4) {
      return this.a(var1, var2, var3, var4, null);
   }

   private EntityType s(String var1) {
      if (var1 == null) {
         return null;
      } else {
         try {
            EntityType var2 = EntityType.valueOf(var1.replace('-', '_').toUpperCase(Locale.ROOT));
            return var2 == EntityType.UNKNOWN ? null : var2;
         } catch (IllegalArgumentException var3) {
            return null;
         }
      }
   }

   private Equipment$EquipmentSlot t(String var1) {
      String var2 = this.normalize(var1);
      if (var2.equals(Il) || var2.equals(zX) || var2.equals(IC)) {
         return Equipment$EquipmentSlot.HAND;
      } else if (var2.equals(Im) || var2.equals(zY)) {
         return Equipment$EquipmentSlot.OFF_HAND;
      } else if (var2.equals(In) || var2.equals(zZ)) {
         return Equipment$EquipmentSlot.HELMET;
      } else if (var2.equals(Io) || var2.equals(Aa)) {
         return Equipment$EquipmentSlot.CHESTPLATE;
      } else if (var2.equals(Ip) || var2.equals(Ab)) {
         return Equipment$EquipmentSlot.LEGGINGS;
      } else if (var2.equals(Iq) || var2.equals(Ac)) {
         return Equipment$EquipmentSlot.BOOTS;
      } else if (var2.equals(Ad)) {
         return Equipment$EquipmentSlot.BODY;
      } else {
         return var2.equals(Ae) ? Equipment$EquipmentSlot.SADDLE : null;
      }
   }

   private ItemStack d(CommandSender var1, String var2) {
      if (var2.equalsIgnoreCase(xi) || var2.equalsIgnoreCase(IE) || var2.equalsIgnoreCase(IF)) {
         return null;
      } else if (var2.equalsIgnoreCase(IG)) {
         return var1 instanceof Player ? ((Player)var1).getInventory().getItemInMainHand().clone() : null;
      } else {
         Material var3 = Material.matchMaterial(var2);
         return var3 != null && var3.isItem() ? new ItemStack(var3) : null;
      }
   }

   private int a(String[] var1, int var2, int var3) {
      for (int var4 = var2; var4 < var1.length; var4++) {
         if (!var1[var4].startsWith(De)) {
            Integer var5 = this.q(var1[var4]);
            return var5 == null ? var3 : Math.max(1, var5);
         }

         if (!var1[var4].contains(Ir)) {
            var4++;
         }
      }

      return var3;
   }

   private String prefix() {
      return this.uI.prefix();
   }

   private NPC$Metadata u(String var1) {
      if (var1.equals(zk)) {
         return NPC$Metadata.AMBIENT_SOUND;
      } else if (var1.equals(zl)) {
         return NPC$Metadata.HURT_SOUND;
      } else {
         return var1.equals(zm) ? NPC$Metadata.DEATH_SOUND : null;
      }
   }

   private String v(String var1) {
      if (var1 == null) {
         return ym;
      } else {
         return var1.isEmpty() ? zn : var1;
      }
   }

   private void a(CommandSender var1, ew var2, NPC var3, Location var4, Integer var5) {
      Location var6 = var4.clone();
      this.a(var3, () -> {
         if (this.a(var1, var3, var2, true)) {
            List var6x = this.a(var3);
            if (var6x == null) {
               this.a(var1, JD);
            } else {
               int var7 = var5 == null ? var6x.size() : var5 - 1;
               if (var7 >= 0 && var7 <= var6x.size()) {
                  var6x.add(var7, new kv(var6));
                  this.a(var1, var3, JF + (var7 + 1) + JG + this.a(var6) + AT);
               } else {
                  this.a(var1, JE + (var6x.size() + 1) + AT);
               }
            }
         }
      });
   }

   private void a(Player var1, Consumer<eC> var2) {
      NexusCoreAPI.in().a(var1, () -> var2.accept(new eC(var1.getLocation().clone(), var1.getEyeLocation().clone())));
   }

   private void a(Player var1, boolean var2, Consumer<Location> var3) {
      NexusCoreAPI.in().a(var1, () -> var3.accept((var2 ? var1.getEyeLocation() : var1.getLocation()).clone()));
   }

   private iR w(String var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = this.normalize(var1);
         if (var2.equals(wJ)) {
            return iR.TELEPORT;
         } else {
            return !var2.equals(yS) && !var2.equals(wy) ? null : iR.PATHFIND;
         }
      }
   }

   private void a(CommandSender var1, NPC var2, Location var3, iR var4) {
      Location var5 = var3.clone();
      if (var5.getWorld() == null) {
         this.a(var1, IH);
      } else {
         Location var6 = var2.nr();
         if (var4 == iR.PATHFIND && var2.nv() && var6 != null && var6.getWorld() == var5.getWorld()) {
            var2.jn().q(false);
            var2.jn().setTarget(var5);
            var2.jn().iK().j(0.9).k(0.0).i(1.0);
            this.a(var1, var2, II);
         } else {
            this.a(var2, var5);
            this.a(var1, var2, var4 == iR.PATHFIND ? IJ : IK);
         }
      }
   }

   private void a(CommandSender var1, ew var2, NPC var3, Equipment$EquipmentSlot var4, ItemStack var5) {
      ItemStack var6 = var5 == null ? null : var5.clone();
      this.a(var3, () -> {
         if (this.a(var1, var3, var2, true)) {
            try {
               var3.l(Equipment.class).set(var4, var6);
               this.a(var1, var3, this.a(var4) + Ec + (var6 == null ? JB : var6.getType().name().toLowerCase(Locale.ROOT)) + AT);
            } catch (RuntimeException var7) {
               this.a(var1, JC);
            }
         }
      });
   }

   private boolean a(Integer var1, Integer var2) {
      return var1 != null && var2 != null && var1 >= 1 && var1 <= 256 && var2 >= 1 && var2 <= 64;
   }

   private String x(String var1) {
      return IL + var1.toLowerCase(Locale.ROOT) + IM;
   }

   private void a(NPC var1, Runnable var2) {
      Entity var3 = var1.jw();
      if (var3 != null) {
         if (!SpigotUtil.oF() && NexusCoreAPI.in().i(var3)) {
            var2.run();
         } else {
            NexusCoreAPI.in().b(var3, var2);
         }
      } else {
         Location var4 = var1.l(CurrentLocation.class).getLocation();
         if (var4 != null && var4.getWorld() != null) {
            if (NexusCoreAPI.in().k(var4)) {
               var2.run();
            } else {
               NexusCoreAPI.in().b(var4, var2);
            }
         } else {
            NexusCoreAPI.in().i(var2);
         }
      }
   }

   private void b(NPC var1, Runnable var2) {
      if (SpigotUtil.oF()) {
         Location var3 = var1.l(CurrentLocation.class).getLocation();
         if (var3 != null && var3.getWorld() != null) {
            NexusCoreAPI.in().b(var3, var2);
            return;
         }
      }

      this.a(var1, var2);
   }

   private void a(List<NPC> var1, Consumer<List<eA>> var2) {
      if (var1.isEmpty()) {
         var2.accept(Collections.emptyList());
      } else {
         ConcurrentLinkedQueue var3 = new ConcurrentLinkedQueue();
         AtomicInteger var4 = new AtomicInteger(var1.size());

         for (NPC var6 : var1) {
            this.a(var6, () -> {
               try {
                  Location var4x = var6.nr();
                  var3.add(new eA(fI.s(var6), var6.l(MobType.class).getType(), var4x == null ? null : var4x.clone()));
               } finally {
                  if (var4.decrementAndGet() == 0) {
                     var2.accept(new ArrayList(var3));
                  }
               }
            });
         }
      }
   }

   private void a(CommandSender var1, Runnable var2) {
      if (var1 instanceof Player) {
         NexusCoreAPI.in().a((Player)var1, var2);
      } else {
         NexusCoreAPI.in().i(var2);
      }
   }

   private void a(CommandSender var1, List<eA> var2, int var3, String var4, Location var5) {
      int var6 = var5 == null ? 8 : Math.max(1, Math.min(50, var2.size()));
      int var7 = Math.max(1, (var2.size() + var6 - 1) / var6);
      int var8 = Math.max(1, Math.min(var3, var7));
      this.uI.g(var1, this.p(var4 + Bf + var8 + FC + var7));
      int var9 = (var8 - 1) * var6;

      for (int var10 = var9; var10 < Math.min(var9 + var6, var2.size()); var10++) {
         eA var11 = (eA)var2.get(var10);
         Location var12 = var11.location;
         String var13 = var12 != null && var12.getWorld() != null ? var12.getWorld().getName() + Bf + this.a(var12) : Et;
         String var14 = var5 != null && var12 != null ? He + uw.format(Math.sqrt(var12.distanceSquared(var5))) + IN : "";
         this.uI.g(var1, vB + (var10 + 1) + vC + this.i(var11.LQ) + Bk + this.i(var13) + var14);
      }

      if (var2.isEmpty()) {
         this.uI.g(var1, IO);
      }

      this.uI.g(var1, IP + Math.min(var6, Math.max(0, var2.size() - var9)) + IQ + var2.size() + IR);
   }

   private void a(CommandSender var1, NPC var2, String var3) {
      this.uI.a(var1, var2, var3);
   }

   private String n(boolean var1) {
      return var1 ? HQ : xD;
   }

   private List<String> c(String[] var1, int var2) {
      if (var2 == 2) {
         return Arrays.asList(xO, xN, xM);
      } else if (var2 == 3) {
         return Arrays.asList(xz, Cx, Cy, xA, wB, Cr, Cs, xB, vV);
      } else {
         if (var1.length > 3) {
            String var3 = this.normalize(var1[3]);
            if (var3.equals(xz) && var2 == 4) {
               return this.uA.fW();
            }

            if ((var3.equals(wB) || var3.equals(Cr) || var3.equals(Cs)) && var2 == 4) {
               return Arrays.asList(wW, wX, wY, wZ, xa);
            }

            if (var3.equals(Cx) || var3.equals(Cy) || var3.equals(xA)) {
               if (var2 == 4) {
                  return Arrays.asList(wW, wX, wY, wZ, xa);
               }

               if (var2 == 5) {
                  return this.uA.fW();
               }

               if (var2 == 6 && var1.length > 5) {
                  return this.y(var1[5]);
               }
            }

            if (var3.equals(xz) && var2 == 5 && var1.length > 4) {
               return this.y(var1[4]);
            }
         }

         return Collections.emptyList();
      }
   }

   private List<String> y(String var1) {
      String var2 = this.normalize(var1);
      if (var2.equals(IS)) {
         return Arrays.asList(IT, IU);
      } else if (var2.equals(Is)) {
         return Arrays.asList(IV, vW, IW);
      } else if (var2.equals(It)) {
         return Arrays.asList(IX, IY);
      } else if (var2.equals(wJ)) {
         return Arrays.asList(zr, IZ, Ja);
      } else if (var2.equals(Jb)) {
         return Arrays.asList(Jc, Jd, Je);
      } else if (var2.equals(Jf)) {
         return Arrays.asList(wW, wX, xa, yg);
      } else if (var2.equals(Jg)) {
         return Arrays.asList(Jh, Ji, Jj);
      } else if (var2.equals(Jk)) {
         return Arrays.asList(Jl, Jm, Jn);
      } else if (var2.equals(Jo)) {
         return Arrays.asList(Jp, Jq);
      } else if (var2.equals(Jr)) {
         return Arrays.asList(Js, Jt, Ju);
      } else if (var2.equals(Jv)) {
         return Arrays.asList(Jw, Jx, Jy);
      } else {
         return var2.equals(Jz) ? Arrays.asList(yb, yc, ye) : Collections.emptyList();
      }
   }

   private boolean e(CommandSender var1, String var2) {
      if (!uy.matcher(var2).matches()) {
         this.a(var1, JA);
         return false;
      } else {
         return true;
      }
   }
}
