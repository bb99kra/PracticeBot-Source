package com.sheldera.practicebot.x;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import com.sheldera.practicebot.api.event.PracticeBotTemplateApplyCause;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.util.Vector;

public class oe {
   public static final String ctd = nL.h("GPjeWd4o0FU=", -1603347137);
   private static final long cte = 10L;
   private static final int ctf = 24;
   private static final float ctg = 64.0F;
   private static final float cth = 128.0F;
   private static final float cti = 512.0F;
   private static final long ctj = 10000L;
   private static final int ctk = 12;
   private static final long ctl = 2L;
   private static final long ctm = 200L;
   private static final int ctn = 8;
   private static final String cto = nL.h("eEpq+GmNuv0+V30=", 399797789);
   private static final String ctp = nL.h("ZZbJIfpUU2IlBOWl168tttVCPtjmjQBExmLyxOQEew==", 566839338);
   private static final String ctq = nL.h("rypQViu8N7QSx0409RopH7YQEEYZpvkE8Xs=", 2108074952);
   private static final String ctr = nL.h("dJ7EDYQZe1/G++nj4lvwGrfe8VQCbyVL", 378187175);
   static final String cts = nL.h("d0b9Md/EiGhRKF46Pc3hq/j68Ro0211Vr6I/VwME", 1858418838);
   private static final String ctt = nL.h("vW3CcOfqyPGH/4s=", 1117765312);
   private static final String ctu = nL.h("S9HLK+TvtgT2UjkeQldD", -1239855831);
   public static final String ctv = nL.h("mIp6slLLij44Yerbmt+3lBDOgI3BxY6d", -655483476);
   private final PracticeBotPlugin ctw;
   private final nO ctx;
   private final oc cty;
   private final qP ctz;
   private final oq ctA;
   private final Map<UUID, on> ctB = new ConcurrentHashMap<>();
   private final Map<Integer, UUID> ctC = new ConcurrentHashMap<>();
   private final Map<Integer, ud> ctD = new ConcurrentHashMap<>();
   private final Map<UUID, Integer> ctE = new ConcurrentHashMap<>();
   private final Map<Integer, UUID> ctF = new ConcurrentHashMap<>();
   private final Map<Integer, UUID> ctG = new ConcurrentHashMap<>();
   private final Map<Integer, String> ctH = new ConcurrentHashMap<>();
   private final Map<Integer, String> ctI = new ConcurrentHashMap<>();
   private final Map<Integer, oh> ctJ = new ConcurrentHashMap<>();
   private final Map<String, ok> ctK = new ConcurrentHashMap<>();
   private final Map<String, CompletableFuture<ok>> ctL = new ConcurrentHashMap<>();
   private final Set<Integer> ctM = ConcurrentHashMap.newKeySet();

   public oe(PracticeBotPlugin var1) {
      this.ctw = var1;
      this.ctx = var1.Bs();
      this.cty = new oc(var1);
      this.ctz = new qP(var1, this.ctx);
      this.ctA = new oq(var1);
   }

   public oc Cn() {
      return this.cty;
   }

   public boolean a(Player var1, nN var2) {
      if (!this.ctw.Bh()) {
         var1.sendMessage(this.ctw.Bo());
         return true;
      } else {
         long var3 = System.currentTimeMillis();
         long var5 = this.ctw.BQ().getOrDefault(var1.getUniqueId(), 0L);
         if (var3 - var5 < 5000L) {
            String var7 = String.format(Locale.US, ctN, (5000L - (var3 - var5)) / 1000.0);
            var1.sendMessage(nY.d(ctO, ctP, var7));
            return true;
         } else {
            this.ctw.BQ().put(var1.getUniqueId(), var3);
            this.b(var1, var2);
            return true;
         }
      }
   }

   public void b(Player var1, nN var2) {
      if (!this.ctw.Bh()) {
         if (var1 != null) {
            var1.sendMessage(this.ctw.Bo());
         }
      } else if (var1 != null && !Bukkit.isOwnedByCurrentRegion(var1)) {
         this.ctw.BD().c(var1, () -> this.c(var1, var2));
      } else {
         this.c(var1, var2);
      }
   }

   public ud a(uH var1, Location var2, Player var3) {
      return this.a(var1, var2, var3, null);
   }

   public ud a(uH var1, Location var2, Player var3, UUID var4) {
      if (!this.ctw.Bh()) {
         return null;
      } else {
         this.a(var2, ctQ);
         return this.b(var1, var2, var3, var4);
      }
   }

   public int w(UUID var1) {
      if (var1 == null) {
         return 0;
      } else {
         int var2 = 0;
         ArrayList var3 = new ArrayList();

         for (on var5 : this.ctB.values()) {
            if (var1.equals(var5.cvR)) {
               var5.cvR = null;
               var2++;
               Integer var6 = var5.cvU;
               ud var7 = var6 == null ? null : uk.Oa().getById(var6);
               if (var7 != null) {
                  var3.add(var7);
               }
            }
         }

         var3.sort(Comparator.comparingInt(ud::mY));

         for (int var11 = 0; var11 < var3.size(); var11++) {
            ud var12 = (ud)var3.get(var11);
            long var13 = ah(var3.size(), var11);
            Runnable var8 = () -> {
               nM var4 = var12.ah(nM.class);
               if (var4 != null) {
                  var4.ax(false);
                  var4.ae(var13);
                  if (var12.nv()) {
                     this.b(var12, var4);
                  }
               }
            };
            if (var12.jw() instanceof Player var9) {
               this.ctw.BD().c(var9, var8);
            } else {
               var8.run();
            }
         }

         return var2;
      }
   }

   static long ah(int var0, int var1) {
      return var0 > 32 && var1 > 0 ? Math.max(0L, (long)var1) / 8L : 0L;
   }

   public ud a(uH var1, Location var2, UUID var3) {
      if (!this.ctw.Bh()) {
         return null;
      } else {
         this.a(var2, ctR);
         return this.b(var1, var2, var3);
      }
   }

   public ud au(Player var1) {
      if (!this.ctw.Bg()) {
         return null;
      } else if (!this.ctw.Br()) {
         return null;
      } else {
         Integer var2 = this.ctE.get(var1.getUniqueId());
         return var2 == null ? null : this.ctD.get(var2);
      }
   }

   public void b(ud var1, nM var2) {
      if (!this.ctw.Bg()) {
         if (var1 != null && var1.nv()) {
            var1.NX().cancelNavigation();
         }
      } else if (var1 != null && var2 != null && var1.nv()) {
         this.d(var1, var2);
         this.p(var1);
         if (var2.tL()) {
            ub var9 = var1.ag(ub.class);
            var9.follow(null);
            var1.NX().cancelNavigation();
            uc var12 = var1.ag(uc.class);
            var12.lookClose(false);
            var12.setRandomLook(false);
            var1.NZ();
         } else if (var2.tu()) {
            ub var8 = var1.ag(ub.class);
            var8.follow(null);
            var1.NX().cancelNavigation();
            uc var11 = var1.ag(uc.class);
            var11.lookClose(false);
            var11.setRandomLook(false);
            var1.NZ();
         } else if (var2.uc()) {
            var2.bd(false);
            var2.be(false);
            ub var7 = var1.ag(ub.class);
            var7.follow(null);
            var1.NX().cancelNavigation();
            uc var10 = var1.ag(uc.class);
            var10.lookClose(false);
            var10.setRandomLook(false);
            var1.NZ();
         } else {
            if (var2.tO()) {
               var2.bd(false);
               var2.be(false);
            }

            Player var3 = var2.tK();
            ub var4 = var1.ag(ub.class);
            if (!var2.uu() && !var2.ut()) {
               if (var2.tX() && nM.am(var3)) {
                  var4.follow(var3);

                  try {
                     var4.getClass().getMethod(ctS, double.class).invoke(var4, 2.0);
                  } catch (Exception var6) {
                     var1.NX().getDefaultParameters().distanceMargin(2.0);
                  }
               } else {
                  var4.follow(null);
                  if (!var2.tO() && !var2.tY()) {
                     var1.NX().cancelNavigation();
                  }
               }

               uc var13 = var1.ag(uc.class);
               if (var2.tN() && var3 != null && !var2.tO() && !var2.wP() && !var2.us() && !var2.ut() && !var2.uu()) {
                  var13.setRandomLook(false);
                  var13.lookClose(true);
                  var13.setRange((float)this.q(var1));
                  var13.setRealisticLooking(true);
               } else {
                  var13.lookClose(false);
                  var13.setRandomLook(false);
                  if (var2.tO() || var2.wP() || var2.us() || var2.ut() || var2.uu()) {
                     var1.NZ();
                  }
               }
            } else {
               var4.follow(null);
               var1.NX().cancelNavigation();
               uc var5 = var1.ag(uc.class);
               var5.lookClose(false);
               var5.setRandomLook(false);
               var1.NZ();
            }
         }
      }
   }

   public boolean a(ud var1, oi var2) {
      if (var1 == null) {
         return false;
      } else if (var1.jw() instanceof Player var3 && !Bukkit.isOwnedByCurrentRegion(var3)) {
         this.ctw.BD().b(var3, () -> this.b(var1, var2), () -> this.a(var1.mY(), var1));
         return this.ctD.get(var1.mY()) == var1 || this.e(var1);
      } else {
         Location var5 = var1.nr();
         if (this.ctw.BD().Og() && var5 != null && var5.getWorld() != null && !Bukkit.isOwnedByCurrentRegion(var5)) {
            this.ctw.BD().c(var5, () -> this.b(var1, var2));
            return this.ctD.get(var1.mY()) == var1 || this.e(var1);
         } else {
            return this.b(var1, var2);
         }
      }
   }

   public String j(nM var1) {
      if (var1 == null) {
         return nY.cK(ctT);
      } else {
         return switch (var1.tp()) {
            case CPVP -> nY.cK(ctU);
            case MACE -> nY.cK(ctV);
            case CART -> nY.cK(ctW);
            case UHC -> nY.cK(ctX);
            default -> nY.cK(ctT);
         };
      }
   }

   public void c(ud var1) {
      if (var1 != null) {
         UUID var2 = null;
         if (var1.jw() instanceof Player var3) {
            Player var5 = var3.getKiller();
            if (var5 != null) {
               var2 = var5.getUniqueId();
            }
         }

         this.a(var1, var2);
      }
   }

   public void a(ud var1, UUID var2) {
      if (var1 != null) {
         this.b(var1, var2);
         this.d(var1);
      }
   }

   public void b(ud var1, UUID var2) {
      if (var1 != null) {
         this.c(var1, var2);
         this.ctw.BN().h(var1, var2);
      }
   }

   public void d(ud var1) {
      if (var1 != null) {
         this.b(var1, oi.BOT_DEATH);
      }
   }

   private void c(ud var1, UUID var2) {
      if (this.l(var1) && this.ctw.BK() != null) {
         UUID var3 = null;
         if (var2 != null) {
            Player var4 = Bukkit.getPlayer(var2);
            if (var4 != null && var4.isOnline() && !uk.Oa().f(var4)) {
               var3 = var2;
            }
         }

         if (var3 == null) {
            oh var5 = this.ctJ.get(var1.mY());
            if (var5 != null && System.currentTimeMillis() - var5.cvp <= 10000L) {
               var3 = var5.cvo;
            }
         }

         if (var3 != null) {
            String var6 = this.y(var1);
            if (var6 != null) {
               this.ctw.BK().h(var3, var6);
            }
         }
      }
   }

   public void a(ud var1, Player var2) {
      if (var1 != null && var2 != null && this.l(var1) && !uk.Oa().f(var2)) {
         this.ctJ.put(var1.mY(), new oh(var2.getUniqueId(), System.currentTimeMillis()));
      }
   }

   public void b(ud var1, Player var2) {
      if (var1 != null && var2 != null) {
         UUID var3 = var2.getUniqueId();
         if (var1.jw() instanceof Player var4 && !Bukkit.isOwnedByCurrentRegion(var4)) {
            this.ctw.BD().c(var4, () -> this.d(var1, var3));
         } else {
            this.d(var1, var3);
         }
      }
   }

   public op a(World var1, oi var2) {
      return this.b(var1, var2);
   }

   public om a(String var1, oi var2) {
      return this.b(var1, var2);
   }

   public om a(UUID var1, oi var2) {
      return this.b(var1, var2);
   }

   public boolean a(World var1, String var2, oi var3) {
      return this.b(var1, var2, var3);
   }

   public List<String> c(World var1) {
      return this.f(var1);
   }

   public void a(oi var1) {
      this.b(var1);
   }

   public int Co() {
      return this.Cw();
   }

   public boolean e(ud var1) {
      if (var1 == null) {
         return false;
      } else if (var1.o(nM.class)) {
         return true;
      } else {
         try {
            Object var2 = var1.NW().get(ctY);
            return var2 != null && Boolean.parseBoolean(String.valueOf(var2));
         } catch (Exception var3) {
            return false;
         }
      }
   }

   public boolean f(ud var1) {
      if (!this.e(var1)) {
         return false;
      } else {
         nM var2 = var1.ah(nM.class);
         if (var2 != null && var2.tL()) {
            return true;
         } else {
            try {
               Object var3 = var1.NW().get(ctZ);
               return var3 != null && Boolean.parseBoolean(String.valueOf(var3));
            } catch (Exception var4) {
               return false;
            }
         }
      }
   }

   public boolean g(ud var1) {
      return this.e(var1) && !this.f(var1);
   }

   public boolean h(ud var1) {
      return var1 != null && this.ctD.get(var1.mY()) == var1;
   }

   public List<ud> Cp() {
      return List.copyOf(this.ctD.values());
   }

   public int x(UUID var1) {
      if (var1 != null && this.ctw.Br()) {
         List var2 = this.ctF
            .entrySet()
            .stream()
            .filter(var1x -> var1.equals(var1x.getValue()))
            .map(var1x -> this.ctD.get(var1x.getKey()))
            .filter(Objects::nonNull)
            .toList();
         int var3 = 0;

         for (ud var5 : var2) {
            on var6 = this.t(var5);
            boolean var7 = var6 == null ? this.ctx.xK() : var6.cvL.OH();
            if (var7 && this.a(var5, oi.OWNER_WORLD_CHANGE)) {
               var3++;
            }
         }

         return var3;
      } else {
         return 0;
      }
   }

   public oj Cq() {
      EnumMap var1 = new EnumMap<>(nN.class);

      for (ud var3 : this.ctD.values()) {
         nM var4 = var3.ah(nM.class);
         nN var5 = var4 == null ? nN.NORMAL : var4.tp();
         var1.merge(var5, 1, Integer::sum);
      }

      TreeMap var7 = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

      for (UUID var10 : this.ctG.values()) {
         World var13 = Bukkit.getWorld(var10);
         var7.merge(var13 == null ? var10.toString() : var13.getName(), 1, Integer::sum);
      }

      int var9 = 0;

      for (on var14 : this.ctB.values()) {
         if (var14.cvV != null) {
            var9++;
         }
      }

      int var12 = 0;

      for (ud var6 : uk.Oa()) {
         if (this.f(var6)) {
            var12++;
         }
      }

      return new oj(this.ctD.size(), this.ctB.size(), var9, var12, var1, var7);
   }

   public UUID i(ud var1) {
      return var1 == null ? null : this.ctG.get(var1.mY());
   }

   public boolean j(ud var1) {
      if (var1 != null && this.h(var1)) {
         if (var1.jw() instanceof Player var2 && !Bukkit.isOwnedByCurrentRegion(var2)) {
            this.ctw.BD().c(var2, () -> this.c(var1, var2));
            return true;
         } else {
            return var1.jw() instanceof Player var4 && this.c(var1, var4);
         }
      } else {
         return false;
      }
   }

   private boolean c(ud var1, Player var2) {
      if (this.h(var1) && var1.nv() && var1.jw() == var2 && var2.isValid()) {
         nM var3 = var1.ah(nM.class);
         if (var3 == null) {
            return false;
         } else {
            var1.NX().cancelNavigation();
            this.u(var1);
            var3.ts();
            var3.tv();
            var2.setVelocity(new Vector(0.0, 0.0, 0.0));
            var2.setFallDistance(0.0F);
            var2.setFireTicks(0);
            var2.setGliding(false);
            var2.setSneaking(false);
            this.ax(var2);
            this.c(var1, var3);
            if (var3.uc()) {
               var3.y(var2.getLocation());
            }

            this.p(var1);
            this.b(var1, var3);
            this.s(var1);
            return true;
         }
      } else {
         return false;
      }
   }

   public List<ud> d(World var1) {
      ArrayList var2 = new ArrayList();
      UUID var3 = var1 == null ? null : var1.getUID();

      for (ud var5 : uk.Oa()) {
         if (this.e(var5) && !this.h(var5) && !this.f(var5) && var5.nv()) {
            Location var6 = var5.nr();
            if (var3 == null || var6 != null && var6.getWorld() != null && var3.equals(var6.getWorld().getUID())) {
               var2.add(var5);
            }
         }
      }

      return List.copyOf(var2);
   }

   public int e(World var1) {
      int var2 = 0;

      for (ud var4 : this.d(var1)) {
         if (this.a(var4, oi.STARTUP_CLEANUP)) {
            var2++;
         }
      }

      return var2;
   }

   public Set<UUID> Cr() {
      return this.ctA.CU();
   }

   public boolean aa(Entity var1) {
      return oq.ad(var1);
   }

   public boolean ab(Entity var1) {
      return this.ctA.ac(var1);
   }

   public ud cm(int var1) {
      return this.ctD.get(var1);
   }

   public ud y(UUID var1) {
      if (var1 == null) {
         return null;
      } else {
         for (ud var3 : this.ctD.values()) {
            if (var3 != null && var1.equals(var3.iE())) {
               return var3;
            }
         }

         return null;
      }
   }

   public String k(ud var1) {
      return var1 == null ? cua : this.ctH.getOrDefault(var1.mY(), var1.jx());
   }

   public List<ud> Cs() {
      return List.copyOf(this.ctD.values());
   }

   public void Ct() {
      for (ud var2 : uk.Oa()) {
         if (this.e(var2)) {
            if (var2.jw() instanceof Player var3) {
               this.ctw.BD().c(var3, () -> this.s(var2));
            } else {
               this.s(var2);
            }
         }
      }
   }

   public int Cu() {
      return this.ctM.size();
   }

   public boolean l(ud var1) {
      return var1 != null && this.ctC.containsKey(var1.mY());
   }

   private void c(Player var1, nN var2) {
      if (!this.ctw.Br()) {
         var1.sendMessage(nY.cK(cub));
      } else {
         String var3 = var1.getWorld().getName();
         if (this.ctx.cs(var3)) {
            var1.sendMessage(nY.d(cuc, cud, var3));
         } else {
            if (!this.ctx.xq()) {
               ud var4 = this.au(var1);
               if (var4 != null) {
                  this.b(var4, oi.REPLACED);
               }
            }

            Location var9 = this.aa(var1.getLocation());

            String var5 = switch (var2) {
               case CPVP -> nY.cK(cue);
               case MACE -> nY.cK(cuf);
               case CART -> nY.cK(cug);
               case UHC -> nY.cK(cuh);
               default -> nY.cK(cui);
            };
            os var6 = this.ctA.ac(this.ctx.xr(), var1.getName());
            ol var7 = new ol(var6.CX(), var9, this.ba(var1), var3x -> {
               var3x.setOwner(var1.getUniqueId());
               var3x.u(var1.getUniqueId());
               var3x.a(var2);
               var3x.bb(this.ctx.xP());
               var3x.bd(this.ctx.xQ());
               var3x.be(this.ctx.xR());
               var3x.bf(var2 == nN.MACE ? false : this.ctx.xS());
               var3x.bg(var2 == nN.MACE ? false : this.ctx.xT());
               var3x.bh(false);
               var3x.bc(var2 == nN.NORMAL && this.ctx.xU());
               var3x.bk(false);
               var3x.bl(this.ctx.yB());
               var3x.aj(this.ctx.yC());
               var3x.ak(this.ctx.yA());
               var3x.bm(var2 == nN.MACE || this.ctx.yD());
               var3x.bn(this.ctx.yE());
               var3x.s1(true);
               var3x.t0(false);
               var3x.t1(false);
               var3x.u0(false);
               var3x.u1(false);
               var3x.v0(false);
               var3x.v1(false);
               var3x.ce(1);
               var3x.cf(1);
               var3x.cg(2);
               var3x.ch(0);
               this.a(var3x, var2);
               if (var2 == nN.CPVP) {
                  var3x.bc(false);
                  var3x.bd(false);
                  var3x.be(false);
                  var3x.a(this.ctw);
                  var3x.y1(false);
               } else if (var2 == nN.MACE) {
                  var3x.bq(false);
                  this.ctw.Bs().a(var3x);
                  var3x.bb(false);
                  var3x.bc(false);
                  var3x.bd(false);
                  var3x.be(false);
                  var3x.y1(false);
               } else if (var2 == nN.CART) {
                  var3x.d1(false);
                  this.ctw.Bs().b(var3x);
                  var3x.bb(false);
                  var3x.bc(false);
                  var3x.bd(false);
                  var3x.be(false);
                  var3x.y1(false);
                  var3x.bf(false);
                  var3x.bg(false);
                  var3x.t0(true);
                  var3x.t1(true);
                  var3x.u1(true);
                  var3x.v0(false);
                  var3x.v1(true);
                  var3x.cf(Math.min(2, var3x.uS()));
               } else if (var2 == nN.UHC) {
                  var3x.m0(false);
                  this.ctw.Bs().c(var3x);
                  var3x.bb(false);
                  var3x.bc(false);
                  var3x.bd(false);
                  var3x.be(false);
                  var3x.y1(false);
                  var3x.bf(false);
                  var3x.bg(true);
                  var3x.bl(false);
                  var3x.t0(true);
                  var3x.t1(true);
                  var3x.u1(true);
                  var3x.v0(false);
                  var3x.v1(true);
                  var3x.cf(Math.min(2, var3x.vA()));
               } else {
                  var3x.y1(false);
               }
            }, (var3x, var4x) -> {
               var3x.NW().bb(cvf);
               this.ctw.BN().ap(var3x);
               Runnable var5x = () -> {
                  if (var1.isOnline()) {
                     var1.sendMessage(var5);
                     var1.playSound(var1.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0F, 1.2F);
                  }
               };
               if (Bukkit.isOwnedByCurrentRegion(var1)) {
                  var5x.run();
               } else {
                  this.ctw.BD().c(var1, var5x);
               }
            }, false, var6, () -> true);
            ud var8 = this.a(var7);
            if (var8 == null) {
               var1.sendMessage(nY.cK(cuj));
            }
         }
      }
   }

   public void a(nM var1, nN var2) {
      if (var1 != null) {
         boolean var3 = var2 == nN.UHC;
         var1.bo(this.ctx.b(var2));
         var1.bp(this.ctx.c(var2));
         String var4 = var3 ? cuk : cul;
         String var5 = var3 ? cum : cun;
         String var6 = this.ctw.a(var2, cuo, var4);
         var1.bO(var6);
         var1.bP(var6);
         var1.bQ(this.ctw.a(var2, cup, var4));
         var1.bV(this.ctw.a(var2, cuq, var4));
         var1.bW(this.ctw.a(var2, cur, var4));
         var1.bR(this.ctw.a(var2, cus, var5));
         var1.bS(this.ctw.a(var2, cut, var5));
         String var7 = var2 != nN.CPVP && var2 != nN.CART ? var5 : cuu;
         var1.bT(this.ctw.a(var2, cuv, var7));
         var1.bU(this.ctw.a(var2, cuw, var5));
         var1.bY(this.ctw.a(var2, cux, var3 ? cuy : cuz));
         int var8 = var2 == nN.CART ? 2 : (var3 ? 0 : 99);
         var1.cc(Math.max(0, this.ctw.a(var2, cuA, var8)));
         var1.r(null);
         var1.bZ(this.ctw.b(var2, cuB));
         var1.ca(this.ctw.c(var2, cuB));
         var1.cb(this.ctw.b(var2, cuC));
         var1.cc(this.ctw.c(var2, cuC));
         var1.cd(this.ctw.b(var2, cuD));
         var1.ce(this.ctw.c(var2, cuD));
         var1.cf(this.ctw.b(var2, cuE));
         var1.cg(this.ctw.c(var2, cuE));
      }
   }

   public void c(ud var1, nM var2) {
      if (var1 != null && var2 != null && var1.nv() && var1.jw() instanceof Player var3) {
         if (!var2.tU()) {
            if (var2.wP()) {
               this.ctw.Bv().r(var3, var2);
            } else if (var2.us() && this.ctw.Bx() != null) {
               this.ctw.Bx().u(var3, var2);
            } else if (var2.ut() && this.ctw.Bz() != null) {
               this.ctw.Bz().h(var3, var2);
            } else if (var2.uu() && this.ctw.BB() != null) {
               this.ctw.BB().ar(var3, var2);
            } else {
               this.cty.a(var1, var2);
            }

            var3.updateInventory();
         }
      }
   }

   public void b(ud var1, Player var2, nM var3) {
      this.d(var1, var2, var3);
      this.ctw.Bv().am(var2.getUniqueId());
      if (this.ctw.BF() != null) {
         this.ctw.BF().Db().j(var2, var3);
         this.ctw.BF().Dc().i1(var2);
      }

      try {
         var2.clearActiveItem();
      } catch (RuntimeException var5) {
      }

      var3.tT();
      var3.tx();
      var3.vW();
      var3.cfd = false;
      var3.cfe = null;
      var3.cff = -1;
      var3.cdG = false;
      var3.cdH = false;
      var3.tV();
   }

   public void c(ud var1, Player var2, nM var3) {
      this.d(var1, var2, var3);
      if (var3.tU()) {
         if (this.ctw.BF() != null) {
            this.ctw.BF().Db().j(var2, var3);
            this.ctw.BF().Dc().i1(var2);
         }

         var3.tT();
         var3.tx();
         var3.vW();
         this.cty.a(var2, var3);
         this.c(var1, var3);
      }
   }

   private void d(ud var1, Player var2, nM var3) {
      if (var1 == null || var2 == null || var3 == null || !var1.nv() || var1.jw() != var2 || !var2.isValid() || this.ctD.get(var1.mY()) != var1) {
         throw new IllegalStateException(cuF);
      }
   }

   private ud b(uH var1, Location var2, Player var3, UUID var4) {
      if (this.ctw.Br() && var1 != null && var2 != null && var2.getWorld() != null) {
         uH var5 = var1.OF();
         UUID var6 = var3 != null ? var3.getUniqueId() : null;
         String var7 = this.a(var5, var3);
         String var8 = this.ab(var7, var5.getKey());
         ok var9 = this.a(var5, var3, var8);
         os var10 = this.ctA.xs() ? this.ctA.db(var7) : null;
         on var11 = new on(UUID.randomUUID(), var5, var2.clone(), var6, var8, var9, var10, var4);
         this.ctB.put(var11.cvK, var11);
         ud var12 = this.a(var11, false);
         if (var12 == null) {
            this.b(var11, true);
            return null;
         } else {
            return var12;
         }
      } else {
         return null;
      }
   }

   private ud b(uH var1, Location var2, UUID var3) {
      if (this.ctw.Br() && var1 != null && var2 != null && var2.getWorld() != null) {
         uH var4 = var1.OF();
         String var5 = this.a(var4);
         String var6 = this.ab(var5, cuG);
         String var7 = var4.getSkinName() == null ? "" : var4.getSkinName().trim();
         ok var8 = new ok(var7.isEmpty() ? cuH : var7, null, null, true);
         return this.a(new ol(var6, var2.clone(), var8, var3x -> {
            this.a(var3x, var4, null);
            var3x.setOwner(null);
            var3x.u(null);
            var3x.ba(true);
            var3x.v(var3);
         }, (var2x, var3x) -> this.e(var2x, var3), true, this.ctA.xs() ? this.ctA.db(var5) : null, () -> true));
      } else {
         return null;
      }
   }

   public boolean a(ud var1, String var2) {
      return var1 != null && this.ctA.b(var1, "Editor:" + (var2 != null && !var2.isBlank() ? var2 : cua));
   }

   public void m(ud var1) {
      this.ctA.ae(var1);
   }

   public void n(ud var1) {
      this.ctA.af(var1);
   }

   public void o(ud var1) {
      if (var1 != null && var1.nv() && this.e(var1) && var1.jw() instanceof Player var2) {
         this.d(var1, var2);
         this.ctw.BD().b(var2, () -> {
            if (var1.nv() && var1.jw() instanceof Player var2x && var2x.isValid()) {
               this.d(var1, var2x);
            }
         }, 1L);
      }
   }

   public void av(Player var1) {
      if (var1 != null) {
         ud var2 = uk.Oa().at(var1);
         if (var2 != null) {
            this.o(var2);
         }
      }
   }

   private void d(ud var1, Player var2) {
      if (var1.nv() && var1.jw() == var2 && var2.isValid()) {
         this.s(var1);
         this.ctA.ae(var1);
         if (this.ctD.get(var1.mY()) == var1 && this.ctw.BF() != null) {
            this.ctw.BF().ag(var1);
         }
      }
   }

   private ud a(on var1, boolean var2) {
      uH var3 = var1.cvL;
      ol var4 = new ol(var1.cvO, var1.cvM.clone(), var1.cvP, var3x -> {
         this.a(var3x, var3, var1.cvN);
         var3x.ax(var1.cvR != null);
      }, (var4x, var5) -> {
         this.a(var1, var4x);
         var4x.NW().set(cvf, var3.getKey());
         this.ctw.BN().a(var4x, null, var3.getKey(), PracticeBotTemplateApplyCause.SPAWN);
         this.ctw.BN().ap(var4x);
         this.d(var1);
         if (var2) {
            this.ctw.n(() -> "Respawned bot template '" + var3.getKey() + "' as NPC " + var4x.mY() + ".");
         } else {
            this.ctw.n(() -> "Spawned bot template '" + var3.getKey() + "' as NPC " + var4x.mY() + " in world '" + var1.cvM.getWorld().getName() + "'.");
         }
      }, false, var1.cvQ, () -> this.ctB.get(var1.cvK) == var1);
      return this.a(var4, var2 ? var1.cvS : null, var2 ? var1.cvT : null);
   }

   private ud a(ol var1) {
      return this.a(var1, null, null);
   }

   private ud a(ol var1, Integer var2, UUID var3) {
      String var4 = var1.cvG == null ? this.ab(var1.cvA, cuI) : var1.cvG.CX();
      ud var5;
      if (var2 != null && var3 != null) {
         if (uk.Oa().getById(var2) != null || uk.Oa().getByUniqueId(var3) != null) {
            this.ctw
               .getLogger()
               .warning(
                  "Cannot restore stable identity for PracticeBot NPC '" + var1.cvA + "' because ID " + var2 + " or UUID " + var3 + " is still registered."
               );
            return null;
         }

         var5 = uk.Oa().b(EntityType.PLAYER, var3, var2, var4);
      } else {
         var5 = uk.Oa().b(EntityType.PLAYER, var4);
      }

      this.r(var5);
      this.s(var5);
      nM var6 = var5.ag(nM.class);
      if (var6 == null) {
         this.w(var5);
         return null;
      } else {
         try {
            var1.cvD.apply(var6);
            if (var1.cvF) {
               this.e(var5, var6.tM());
            }

            if (var1.cvC.CK() && !var1.cvC.CI()) {
               this.cZ(var1.cvC.CJ()).whenComplete((var4x, var5x) -> this.ctw.BD().c(var1.cvB, () -> this.a(var5, var6, var1, var4x, var5x)));
            } else if (!this.a(var5, var6, var1, var1.cvC)) {
               return null;
            }

            return var5;
         } catch (Exception var8) {
            this.ctw.getLogger().warning("Failed to spawn PracticeBot NPC '" + var1.cvA + "': " + var8.getMessage());
            this.w(var5);
            return null;
         }
      }
   }

   private void a(ud var1, nM var2, ol var3, ok var4, Throwable var5) {
      if (uk.Oa().getById(var1.mY()) != var1) {
         this.a(var1.mY(), var1);
      } else if (this.ctw.isEnabled() && this.ctw.Bh() && this.ctw.Br() && var3.cvH.getAsBoolean()) {
         ok var6 = var4 != null && var4.CI() ? var4 : ok.da(var1.jx());
         if (var5 != null) {
            this.ctw.n(() -> "Could not resolve skin '" + var3.cvC.CJ() + "' before spawn: " + var5.getMessage());
         }

         this.a(var1, var2, var3, var6);
      } else {
         this.w(var1);
      }
   }

   private boolean a(ud var1, nM var2, ol var3, ok var4) {
      try {
         if (!var3.cvH.getAsBoolean()) {
            this.w(var1);
            return false;
         } else {
            this.a(var1, var4);
            this.ab(var3.cvB);
            boolean var5 = var1.a(var3.cvB, up.PLUGIN, var4x -> this.a(var1, var2, var3, var4x));
            if (!var5) {
               this.w(var1);
            }

            return var5;
         }
      } catch (Exception var6) {
         this.ctw.getLogger().warning("Failed to spawn PracticeBot NPC '" + var3.cvA + "': " + var6.getMessage());
         this.w(var1);
         return false;
      }
   }

   private CompletableFuture<ok> cZ(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (var2.length() >= 3 && var2.length() <= 16) {
         String var3 = var2.toLowerCase(Locale.ROOT);
         ok var4 = this.ctK.get(var3);
         if (var4 != null) {
            return CompletableFuture.completedFuture(var4);
         } else {
            CompletableFuture var5 = new CompletableFuture();
            CompletableFuture var6 = this.ctL.putIfAbsent(var3, var5);
            if (var6 != null) {
               return var6;
            } else {
               var5.whenComplete((var3x, var4x) -> this.ctL.remove(var3, var5));
               uk.NU().fetchSkin(var2).whenComplete((var4x, var5x) -> {
                  if (var5x != null) {
                     var5.completeExceptionally(var5x);
                  } else if (var4x != null && var4x.CI()) {
                     ok var6x = new ok(var2, var4x.texture(), var4x.signature() == null ? "" : var4x.signature(), false);
                     this.ctK.put(var3, var6x);
                     var5.complete(var6x);
                  } else {
                     var5.complete(null);
                  }
               });
               return var5;
            }
         }
      } else {
         return CompletableFuture.completedFuture(null);
      }
   }

   public void Cv() {
      this.cZ(cuH);

      for (Player var2 : Bukkit.getOnlinePlayers()) {
         this.aw(var2);
      }
   }

   public void aw(Player var1) {
      if (var1 != null) {
         ok var2 = this.ba(var1);
         String var3 = var1.getName().toLowerCase(Locale.ROOT);
         if (var2.CI()) {
            this.ctK.put(var3, var2);
         } else {
            this.cZ(var1.getName());
         }
      }
   }

   private void a(ud var1, nM var2, ol var3, Entity var4) {
      try {
         if (!this.ctw.isEnabled() || !var1.nv() || !(var1.jw() == var4 && var4 instanceof Player var5) || !var3.cvH.getAsBoolean()) {
            this.w(var1);
            return;
         }

         var1.ac(var3.cvF || this.ctx.xp());
         var1.NW().b(ue.COLLIDABLE, var3.cvF ? false : this.ctx.xo());
         var1.NW().b(ue.FLUID_PUSHABLE, true);
         var1.NW().b(ue.KNOCKBACK, true);
         this.s(var1);
         this.a(var1.NX());
         this.a(var1.ag(ub.class));
         this.p(var1);
         if (var3.cvF) {
            this.az(var5);
         } else {
            this.ax(var5);
         }

         if (var3.cvG != null && var3.cvG.CW()) {
            var1.NY();
         }

         this.ctA.a(var1, var3.cvG, this.ctx.xo());
         this.a(var1, var3.cvB);
         this.ctw.BD().b(var5, () -> this.a(var1, var3.cvB), 1L);
         if (var3.cvE != null) {
            var3.cvE.apply(var1, var2);
         }

         this.x(var1);
         this.a(var1, var2, 5L);
         this.a(var1, var2, 20L);
      } catch (Exception var6) {
         this.ctw.getLogger().warning("Failed to finish spawning PracticeBot NPC '" + var3.cvA + "': " + var6.getMessage());
         this.w(var1);
      }
   }

   private void a(ud var1, nM var2, long var3) {
      if (var1.jw() instanceof Player var5) {
         this.ctw.BD().b(var5, () -> {
            if (var1.nv() && var1.jw() instanceof Player var3x) {
               this.s(var1);
               this.ctA.ae(var1);
               this.cty.at(var3x);
               if (var2.uc()) {
                  var2.y(var3x.getLocation());
               }

               if (this.g(var3x, var2)) {
                  this.c(var1, var2);
               }

               this.b(var1, var2);
            }
         }, var3);
      }
   }

   static String a(String var0, int var1, boolean var2) {
      if (var2) {
         return cuy;
      } else {
         String var3 = var0 == null ? cuJ : var0.trim().toLowerCase(Locale.ROOT);

         return switch (var3) {
            case cuy -> cuy;
            case cuz -> var1 > 0 ? cuz : cuJ;
            default -> cuJ;
         };
      }
   }

   static boolean a(uR var0) {
      return var0 == uR.NONE || var0 == uR.BOT;
   }

   static boolean b(uR var0) {
      return var0 == uR.BOT;
   }

   private void a(nM var1, uH var2, UUID var3) {
      uJ var4 = var2.ON();
      uL var5 = var2.OO();
      uO var6 = var2.OP();
      uM var7 = var2.OQ();
      uQ var8 = var2.OR();
      uK var9 = var2.OS();
      uS var10 = var2.OT();
      boolean var11 = var2.tp() == nN.CPVP;
      boolean var12 = var2.tp() == nN.MACE;
      boolean var13 = var2.tp() == nN.CART;
      boolean var14 = var2.tp() == nN.UHC;
      boolean var15 = var2.tp() == nN.DUMMY;
      var1.setOwner(null);
      uR var16 = var2.OI();
      var1.ay(a(var16));
      var1.az(b(var16));
      var1.u(var3);
      var1.a(var2.tp());
      var1.ad(var2.OM());
      var1.bb(!var11 && !var12 && !var13 && !var14 ? var4.OX() : false);
      var1.bd(!var12 && !var13 && !var14 ? var4.OY() : false);
      var1.be(!var12 && !var13 && !var14 ? var4.tY() : false);
      var1.bf(!var12 && !var13 && !var14 ? var4.tZ() : false);
      var1.bg(!var13 && !var12 ? (var14 ? var10.Qd() : var4.ua()) : false);
      var1.bh(!var12 && !var13 && !var14 ? var4.ub() : false);
      var1.bi(var15 && var4.uc());
      var1.bk(var12 || !var14 && var4.ue());
      var1.bl(!var14 && var4.OZ());
      var1.aj(var4.Pa());
      var1.ak(var4.uh());
      var1.bm(var12 || var4.ui());
      var1.bn(var4.uj());
      var1.bo(var6.uk());
      var1.bp(var6.ul());
      var1.s1(false);
      var1.bP(var14 ? vm.fv(var6.vZ()) : var6.vZ());
      var1.bQ(var14 ? vm.fv(var6.wa()) : var6.wa());
      var1.bV(var14 ? vm.fv(var6.wf()) : var6.wf());
      var1.bW(var14 ? vm.fv(var6.wg()) : var6.wg());
      var1.bR(!var12 && !var13 ? (var14 ? vm.ft(var6.wb()) : var6.wb()) : ob.e(var2.tp(), var6.wb()));
      var1.bS(!var12 && !var13 ? (var14 ? vm.ft(var6.wc()) : var6.wc()) : ob.e(var2.tp(), var6.wc()));
      var1.bT(!var12 && !var13 ? (var11 ? cuu : (var14 ? vm.ft(var6.wd()) : var6.wd())) : ob.e(var2.tp(), var6.wd()));
      var1.bU(!var12 && !var13 ? (var14 ? vm.ft(var6.we()) : var6.we()) : ob.e(var2.tp(), var6.we()));
      String var17 = a(var6.wi(), var6.wj(), var14);
      var1.bY(var17);
      var1.cc(cuz.equals(var17) ? Math.max(0, var6.wj()) : 0);
      var1.r(var6.wl());
      var1.bZ(var6.PS().me());
      var1.ca(var6.PS().OV());
      var1.cb(var6.PT().me());
      var1.cc(var6.PT().OV());
      var1.cd(var6.PU().me());
      var1.ce(var6.PU().OV());
      var1.cf(var6.PV().me());
      var1.cg(var6.PV().OV());
      var1.t0(var5.PF());
      var1.t1(var5.PG());
      var1.u0(var5.PH());
      var1.u1(var5.PI());
      var1.v0(var5.PJ());
      var1.v1(var5.PK());
      var1.ce(var5.PL());
      var1.cf(var5.Pd());
      var1.cg(var5.PM());
      var1.ch(var5.PN());
      var1.w0(var5.PO());
      var1.t(var5.PP());
      var1.cd(var5.PQ());
      var1.a(this.ctw);
      qQ var18 = var1.wQ();
      var18.dP(var7.PR());
      var18.w(var7.HJ(), var7.HK());
      var18.x(var7.HM(), var7.HN());
      var18.bq(var7.HW());
      var18.cH(var7.HO());
      var18.y(var7.HP(), var7.HQ());
      var18.cI(var7.HR());
      var18.z(var7.HS(), var7.HT());
      var18.cJ(var7.HU());
      var18.ai(var7.Hv());
      var18.G(var7.Hx());
      var18.H(var7.Hy());
      var18.I(var7.Hz());
      var18.J(var7.HA());
      var18.K(var7.HB());
      var18.L(var7.HC());
      var18.M(var7.HD());
      var18.aj(var7.HE());
      var18.bn(var7.HG());
      var18.al(var7.HH());
      var1.y1(var11);
      var1.bq(var12 && var8.isEnabled());
      var1.aO(var8.Pc());
      var1.aP(var8.Pd());
      var1.aQ(var8.PX());
      var1.aR(var8.PY());
      var1.aS(var8.PZ());
      var1.aT(var8.Qa());
      var1.bs(var8.Qb());
      var1.bt(var8.Hx());
      var1.bu(var8.Qc());
      var1.bv(var8.Qd());
      var1.bw(var8.Qe());
      var1.bx(var8.Ph());
      var1.by(var8.Qf());
      var1.bz(var8.Qg());
      var1.c0(var8.Qh());
      var1.c1(var8.Qi());
      var1.aU(var8.Qj());
      var1.br(var8.Qk());
      var1.d1(var13);
      var1.aV(var9.Pc());
      var1.aW(var9.Pd());
      var1.aX(var9.Pe());
      var1.aY(var9.Pf());
      var1.e0(var9.Pg());
      var1.e1(var9.Hx());
      var1.f0(var9.Ph());
      var1.f1(var9.Pi());
      var1.g0(var9.Pj());
      var1.g1(var9.Pk());
      var1.h0(var9.Pl());
      var1.h1(var9.Pm());
      var1.i0(var9.Pn());
      var1.i1(var9.Po());
      var1.j0(var9.Pp());
      var1.j1(var9.Pq());
      var1.k0(var9.Pr());
      var1.aZ(var9.Pt());
      var1.bA(var9.Pu());
      var1.bB(var9.Pv());
      var1.bC(var9.Pw());
      var1.bD(var9.Px());
      var1.bE(var9.Py());
      var1.bF(var9.Pz());
      var1.bG(var9.PA());
      var1.bH(var9.PB());
      var1.l0(var9.PC());
      var1.l1(var9.PD());
      var1.bI(var9.PE());
      var1.m0(var14);
      var1.bL(var10.Pc());
      var1.bM(var10.Pd());
      var1.bN(var10.Qm());
      var1.m1(var10.Qn());
      var1.n0(var10.Po());
      var1.n1(var10.Qo());
      var1.o0(var10.Qp());
      var1.o1(var10.Qq());
      var1.p0(var10.Ph());
      var1.p1(var10.Qg());
      var1.q0(var10.Qr());
      var1.bO(var10.Qs());
      var1.bP(var10.Qt());
      var1.bQ(0);
      var1.bR(var10.Qv());
      var1.bS(var10.Qw());
      var1.q1(var10.PD());
      var1.r0(var10.Qd());
      var1.r1(var10.PC());
      var1.s0(var10.Qx());
      if (var13 || var14) {
         var1.t0(true);
         var1.t1(true);
         var1.u1(true);
         var1.v0(false);
         var1.v1(true);
         var1.cf(var14 ? Math.min(2, var10.Pd()) : Math.min(2, var9.Pd()));
         if (var14) {
            var1.bY(cuy);
            var1.cc(0);
         }
      }

      if (!var1.wP()) {
         var1.bc(!var12 && !var13 && !var14 && !var15 && var4.tO());
      }

      if (var1.uc()) {
         var1.bd(false);
         var1.be(false);
      }
   }

   private boolean b(ud var1, oi var2) {
      if (var1 != null && this.e(var1)) {
         UUID var3 = var1.jw() instanceof Player var4 ? var4.getUniqueId() : null;
         this.a(var1.mY(), var1);
         this.a(var1.mY(), var3);
         if (this.ctw.BG() != null) {
            this.ctw.BG().ct(var1.mY());
         }

         on var6 = this.t(var1);
         if (var6 != null) {
            this.ctC.remove(var1.mY());
            var6.cvU = null;
         }

         this.ctw.BN().e(var1, var2);
         this.u(var1);
         this.v(var1);
         this.ctw.BN().ar(var1);
         if (var6 != null) {
            if (this.a(var6, var2)) {
               this.a(var6);
            } else {
               this.b(var6, true);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private void d(ud var1, UUID var2) {
      if (this.e(var1)) {
         on var3 = this.t(var1);
         if (var3 != null) {
            nM var4 = var1.ah(nM.class);
            if (var4 != null && var2.equals(var4.tG())) {
               switch (var3.cvL.OK()) {
                  case DESPAWN:
                  case RESPAWN:
                     this.b(var1, oi.TARGET_KILLED);
                     break;
                  case NONE:
                     if (var4.tH()) {
                        this.a(var1, var4, null, PracticeBotTargetChangeCause.TEMPLATE_CLEAR, true);
                     }
               }
            }
         }
      }
   }

   private boolean a(on var1, oi var2) {
      if (var1 == null) {
         return false;
      } else {
         return switch (var2) {
            case BOT_DEATH -> var1.cvL.OJ() == uN.RESPAWN;
            case TARGET_KILLED -> var1.cvL.OK() == uP.RESPAWN;
            default -> false;
         };
      }
   }

   private void a(on var1) {
      this.c(var1);
      long var2 = Math.max(0L, var1.cvL.OL());
      var1.cvW = 0;
      this.a(var1, var2);
      this.ctw.n(() -> "Scheduled respawn for bot template '" + var1.cvL.getKey() + "' in " + var2 + " tick(s) with stable NPC ID " + var1.cvS + ".");
   }

   private void a(on var1, long var2) {
      var1.cvV = this.ctw.BD().b(var1.cvM, () -> {
         var1.cvV = null;
         if (!this.ctw.isEnabled() || !this.ctw.Br()) {
            this.b(var1, false);
         } else if (var1.cvM.getWorld() == null) {
            this.ctw.getLogger().warning("Skipping respawn for template '" + var1.cvL.getKey() + "' because its world is no longer available.");
            this.b(var1, false);
         } else {
            var1.cvW++;
            this.b(var1);
            ud var2x = this.a(var1, true);
            if (var2x == null) {
               this.a(var1, cvk);
            } else if (var1.cvU != null) {
               var1.cvW = 0;
            } else {
               var1.cvV = this.ctw.BD().b(var1.cvM, () -> {
                  var1.cvV = null;
                  if (var1.cvU != null) {
                     var1.cvW = 0;
                  } else {
                     ud var3 = uk.Oa().getById(var2x.mY());
                     if (var3 == var2x && !var2x.nv()) {
                        this.w(var2x);
                     }

                     this.a(var1, cvl);
                  }
               }, 200L);
            }
         }
      }, var2);
   }

   private void a(on var1, String var2) {
      if (this.ctB.get(var1.cvK) == var1) {
         if (var1.cvW >= 12) {
            this.ctw
               .getLogger()
               .warning("Template respawn failed for '" + var1.cvL.getKey() + "' after " + var1.cvW + " stable-identity attempt(s): " + var2 + ".");
            this.b(var1, false);
         } else {
            this.ctw.n(() -> "Retrying template respawn for '" + var1.cvL.getKey() + "' with NPC ID " + var1.cvS + ": " + var2 + ".");
            this.a(var1, 2L);
         }
      }
   }

   private void b(on var1) {
      if (var1.cvS != null && var1.cvT != null) {
         ud var2 = uk.Oa().getById(var1.cvS);
         ud var3 = uk.Oa().getByUniqueId(var1.cvT);
         ud var4 = var2 != null ? var2 : var3;
         if (var4 != null && !var4.nv() && this.e(var4) && var4.mY() == var1.cvS && var1.cvT.equals(var4.iE())) {
            this.w(var4);
         }
      }
   }

   private op b(World var1, oi var2) {
      if (var1 == null) {
         return new op(0, 0);
      } else {
         int var3 = 0;
         int var4 = 0;
         UUID var5 = var1.getUID();

         for (Entry var7 : this.ctG.entrySet()) {
            if (var5.equals(var7.getValue())) {
               ud var8 = this.ctD.get(var7.getKey());
               if (var8 != null && this.a(var8, var2)) {
                  var3++;
               }
            }
         }

         for (on var11 : new ArrayList<>(this.ctB.values())) {
            if (var11.cvU == null && this.a(var11.cvM, var1)) {
               if (this.c(var11)) {
                  var4++;
               }

               this.b(var11, false);
            }
         }

         return new op(var3, var4);
      }
   }

   private om b(String var1, oi var2) {
      if (var1 != null && !var1.isBlank()) {
         int var3 = 0;
         int var4 = 0;
         String var5 = var1.trim().toLowerCase(Locale.ROOT);
         ArrayList var6 = new ArrayList();

         for (on var8 : new ArrayList<>(this.ctB.values())) {
            if (var8.cvL.getKey().equalsIgnoreCase(var5)) {
               var6.add(var8);
            }
         }

         for (on var11 : var6) {
            if (var11.cvU != null) {
               ud var9 = this.ctD.get(var11.cvU);
               if (var9 != null && this.a(var9, var2)) {
                  var3++;
                  continue;
               }
            }

            if (this.c(var11)) {
               var4++;
            }

            this.b(var11, false);
         }

         return new om(var3, var4);
      } else {
         return new om(0, 0);
      }
   }

   private boolean b(World var1, String var2, oi var3) {
      if (var1 != null && var2 != null && !var2.isBlank()) {
         String var4 = var2.trim();
         UUID var5 = var1.getUID();

         for (Entry var7 : this.ctH.entrySet()) {
            int var8 = (Integer)var7.getKey();
            if (var5.equals(this.ctG.get(var8)) && ((String)var7.getValue()).equalsIgnoreCase(var4)) {
               return this.a(this.ctD.get(var8), var3);
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private om b(UUID var1, oi var2) {
      if (var1 == null) {
         return new om(0, 0);
      } else {
         int var3 = 0;
         int var4 = 0;
         ArrayList var5 = new ArrayList();

         for (on var7 : new ArrayList<>(this.ctB.values())) {
            if (var1.equals(var7.cvN)) {
               var5.add(var7);
            }
         }

         for (on var10 : var5) {
            if (var10.cvU != null) {
               ud var8 = this.ctD.get(var10.cvU);
               if (var8 != null && this.a(var8, var2)) {
                  var3++;
                  continue;
               }
            }

            if (this.c(var10)) {
               var4++;
            }

            this.b(var10, false);
         }

         return new om(var3, var4);
      }
   }

   private List<String> f(World var1) {
      if (var1 == null) {
         return List.of();
      } else {
         TreeSet var2 = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
         UUID var3 = var1.getUID();

         for (Entry var5 : this.ctH.entrySet()) {
            if (var3.equals(this.ctG.get(var5.getKey()))) {
               var2.add((String)var5.getValue());
            }
         }

         return new ArrayList<>(var2);
      }
   }

   private void b(oi var1) {
      ArrayList var2 = new ArrayList();

      for (ud var4 : uk.Oa()) {
         if (this.e(var4)) {
            var2.add(var4);
         }
      }

      for (ud var8 : var2) {
         this.a(var8, var1);
      }

      for (on var5 : new ArrayList<>(this.ctB.values())) {
         this.b(var5, true);
      }
   }

   private int Cw() {
      ArrayList var1 = new ArrayList();

      for (ud var3 : uk.Oa()) {
         if (this.e(var3)) {
            var1.add(var3);
         }
      }

      for (ud var5 : var1) {
         this.a(var5, oi.STARTUP_CLEANUP);
      }

      this.ctB.clear();
      this.ctC.clear();
      return var1.size();
   }

   private void a(uf var1) {
      var1.getDefaultParameters().useNewPathfinder(false);
      var1.getDefaultParameters().avoidWater(false);
      var1.getDefaultParameters().baseSpeed(1.0F);
      var1.getDefaultParameters().range(128.0F);
      var1.getDefaultParameters().stationaryTicks(-1);
      var1.getDefaultParameters().distanceMargin(0.5);
      var1.getDefaultParameters().pathDistanceMargin(0.5);
      var1.getDefaultParameters().stuckAction(null);
   }

   private void p(ud var1) {
      if (var1 != null && var1.nv() && var1.jw() != null) {
         double var2 = this.q(var1);
         float var4 = (float)Math.max(64.0, Math.min(512.0, var2));
         nM var5 = var1.ah(nM.class);
         float var6 = var5 != null && var5.wP() ? Math.min(128.0F, var4) : var4;
         var1.NX().getDefaultParameters().range(var6);

         try {
            var1.NX().getLocalParameters().range(var6);
         } catch (Exception var8) {
         }

         uc var7 = var1.ah(uc.class);
         if (var7 != null) {
            var7.setRange(var4);
         }
      }
   }

   private double q(ud var1) {
      return var1 != null && var1.nv() && var1.jw() != null ? this.g(var1.jw().getWorld()) : 128.0;
   }

   private double g(World var1) {
      int var2 = 8;
      Integer var3 = this.d(var1, cuK);
      if (var3 != null && var3 > 0) {
         var2 = Math.max(var2, var3);
      }

      Integer var4 = this.d(var1, cuL);
      if (var4 != null && var4 > 0) {
         var2 = Math.max(var2, var4);
      }

      Integer var5 = this.d(Bukkit.getServer(), cuK);
      if (var5 != null && var5 > 0) {
         var2 = Math.max(var2, var5);
      }

      return Math.max(128.0, var2 * 16.0);
   }

   private Integer d(Object var1, String var2) {
      if (var1 == null) {
         return null;
      } else {
         try {
            Method var3 = var1.getClass().getMethod(var2);
            if (var3.invoke(var1) instanceof Number var5) {
               return var5.intValue();
            }
         } catch (Exception var6) {
         }

         return null;
      }
   }

   private void a(ub var1) {
      try {
         var1.getClass().getMethod(ctS, double.class).invoke(var1, 2.0);
      } catch (Exception var3) {
      }
   }

   private void ax(Player var1) {
      this.ay(var1);
      var1.setInvulnerable(this.ctx.xp());
      var1.setCollidable(this.ctx.xo());
      AttributeInstance var2 = var1.getAttribute(Attribute.MAX_HEALTH);
      if (var2 != null) {
         double var3 = this.ctx.xn();
         var2.setBaseValue(var3);
         var1.setHealth(var3);
      }

      try {
         AttributeInstance var7 = var1.getAttribute(Attribute.STEP_HEIGHT);
         if (var7 != null) {
            var7.setBaseValue(0.6);
         }
      } catch (Exception var6) {
      }

      try {
         AttributeInstance var8 = var1.getAttribute(Attribute.JUMP_STRENGTH);
         if (var8 != null) {
            var8.setBaseValue(0.42);
         }
      } catch (Exception var5) {
      }
   }

   private void ay(Player var1) {
      var1.setMetadata(cuM, new FixedMetadataValue(this.ctw, true));
      var1.setMetadata(ctY, new FixedMetadataValue(this.ctw, true));
      var1.addScoreboardTag(cuN);
      this.ctz.m0(var1);
   }

   private void az(Player var1) {
      this.ax(var1);
      var1.setInvulnerable(true);
      var1.setCollidable(false);
      var1.setGravity(false);
      var1.setVelocity(new Vector(0, 0, 0));
   }

   private void a(ud var1, ok var2) {
      uo var3 = var1.ag(uo.class);
      var3.setFetchDefaultSkin(false);
      var3.setShouldUpdateSkins(false);
      if (var2.CI()) {
         var3.setSkinPersistent(var2.cvw, var2.cvy, var2.cvx);
      } else {
         var3.setSkinName(var2.cvw);
      }
   }

   private ok ba(Player var1) {
      if (var1 == null) {
         return new ok(cuI, null, null, false);
      } else if (!Bukkit.isOwnedByCurrentRegion(var1)) {
         return new ok(var1.getName(), null, null, true);
      } else {
         String var2 = null;
         String var3 = null;

         try {
            PlayerProfile var4 = var1.getPlayerProfile();

            for (ProfileProperty var6 : var4.getProperties()) {
               if (cuO.equals(var6.getName())) {
                  var2 = var6.getValue();
                  var3 = var6.getSignature();
                  break;
               }
            }
         } catch (Exception var7) {
         }

         return new ok(var1.getName(), var2, var2 == null ? null : (var3 == null ? "" : var3), var2 == null);
      }
   }

   private ok a(uH var1, Player var2, String var3) {
      return var1.getSkinName() != null && !var1.getSkinName().isBlank() ? new ok(var1.getSkinName().trim(), null, null, true) : new ok(cuH, null, null, true);
   }

   private Location aa(Location var1) {
      Location var2 = var1.clone();
      Vector var3 = var2.getDirection();
      var3.setY(0.0);
      if (var3.lengthSquared() < 1.0E-6) {
         double var4 = Math.toRadians(var2.getYaw());
         var3 = new Vector(-Math.sin(var4), 0.0, Math.cos(var4));
      }

      var3.normalize().multiply(2.0);
      Location var6 = var2.clone().add(var3.getX(), 0.0, var3.getZ());
      this.c(var6, var2);
      return var6;
   }

   private void c(Location var1, Location var2) {
      if (var1 != null && var2 != null && var1.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         Vector var3 = var2.toVector().subtract(var1.toVector());
         var3.setY(0.0);
         if (var3.lengthSquared() < 1.0E-6) {
            var1.setYaw(this.p(var2.getYaw() + 180.0F));
            var1.setPitch(0.0F);
         } else {
            var1.setDirection(var3);
            var1.setPitch(0.0F);
         }
      }
   }

   private float p(float var1) {
      var1 %= 360.0F;
      if (var1 <= -180.0F) {
         var1 += 360.0F;
      } else if (var1 > 180.0F) {
         var1 -= 360.0F;
      }

      return var1;
   }

   private void a(ud var1, Location var2) {
      if (var1 != null && var2 != null && var1.nv() && var1.jw() != null) {
         var1.jw().setRotation(var2.getYaw(), var2.getPitch());
      }
   }

   private void ab(Location var1) {
      if (var1 != null && var1.getWorld() != null) {
         try {
            Chunk var2 = var1.getChunk();
            if (!var2.isLoaded()) {
               var2.load();
            }
         } catch (Exception var3) {
            this.ctw
               .getLogger()
               .warning(
                  "Failed to load chunk for PracticeBot spawn at "
                     + var1.getWorld().getName()
                     + " "
                     + var1.getBlockX()
                     + ","
                     + var1.getBlockY()
                     + ","
                     + var1.getBlockZ()
                     + ": "
                     + var3.getMessage()
               );
         }
      }
   }

   private void r(ud var1) {
      try {
         var1.NW().b(ue.SHOULD_SAVE, false);
      } catch (Exception var5) {
         try {
            var1.NW().set(ue.SHOULD_SAVE, false);
         } catch (Exception var4) {
         }
      }

      var1.NW().set(ctY, cuP);
      this.s(var1);
   }

   private void s(ud var1) {
      if (var1 != null) {
         try {
            var1.NW().b(ue.REMOVE_FROM_TABLIST, true);
            var1.NW().b(ue.REMOVE_FROM_PLAYERLIST, true);
         } catch (Exception var7) {
            try {
               var1.NW().set(ue.REMOVE_FROM_TABLIST, true);
               var1.NW().set(ue.REMOVE_FROM_PLAYERLIST, true);
            } catch (Exception var6) {
            }
         }

         try {
            var1.NW().set(ue.FORCE_PACKET_UPDATE, true);
         } catch (Exception var5) {
         }

         if (var1.jw() instanceof Player var2) {
            try {
               AttributeInstance var8 = var2.getAttribute(Attribute.WAYPOINT_TRANSMIT_RANGE);
               if (var8 != null) {
                  var8.setBaseValue(0.0);
               }
            } catch (Exception var4) {
            }

            this.bb(var2);
         }
      }
   }

   private void bb(Player var1) {
      try {
         Object var2 = b(var1, cuQ);
         Object var3 = b(var2, cuR, cuS);
         Object var4 = b(var3, cuT, cuU);
         Method var5 = a(var4.getClass(), var2);
         if (var5 != null) {
            var5.invoke(var4, var2);
         }
      } catch (LinkageError | SecurityException | ReflectiveOperationException var6) {
      }
   }

   private static Object b(Object var0, String... var1) {
      for (String var5 : var1) {
         Method var6 = a(var0.getClass(), var5, 0);
         if (var6 != null) {
            return var6.invoke(var0);
         }
      }

      throw new NoSuchMethodException(String.join(cuV, var1));
   }

   private static Method a(Class<?> var0, Object var1) {
      String[] var2 = new String[]{cuW, cuX};

      for (String var6 : var2) {
         Method var7 = a(var0, var6, var1);
         if (var7 != null) {
            return var7;
         }
      }

      for (Class var9 = var0; var9 != null; var9 = var9.getSuperclass()) {
         for (Method var13 : var9.getDeclaredMethods()) {
            String var8 = var13.getName().toLowerCase(Locale.ROOT);
            if (var13.getParameterCount() == 1
               && var8.contains(cuY)
               && (var8.contains(cuZ) || var8.contains(cva))
               && var13.getParameterTypes()[0].isInstance(var1)) {
               var13.trySetAccessible();
               return var13;
            }
         }
      }

      return null;
   }

   private static Method a(Class<?> var0, String var1, Object var2) {
      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         for (Method var7 : var3.getDeclaredMethods()) {
            if (var7.getName().equals(var1) && var7.getParameterCount() == 1 && var7.getParameterTypes()[0].isInstance(var2)) {
               var7.trySetAccessible();
               return var7;
            }
         }
      }

      return null;
   }

   private static Method a(Class<?> var0, String var1, int var2) {
      for (Class var3 = var0; var3 != null; var3 = var3.getSuperclass()) {
         for (Method var7 : var3.getDeclaredMethods()) {
            if (var7.getName().equals(var1) && var7.getParameterCount() == var2) {
               var7.trySetAccessible();
               return var7;
            }
         }
      }

      return null;
   }

   private void e(ud var1, UUID var2) {
      var1.NW().set(ctZ, cuP);
      var1.NW().set(cvb, var2 != null ? var2.toString() : "");
      var1.NW().set(cvc, false);
   }

   private void a(on var1, ud var2) {
      if (var1.cvS == null) {
         var1.cvS = var2.mY();
         var1.cvT = var2.iE();
      } else if (var1.cvS != var2.mY() || !var1.cvT.equals(var2.iE())) {
         throw new IllegalStateException(cvd);
      }

      var1.cvU = var2.mY();
      var1.cvW = 0;
      this.c(var1);
      this.ctC.put(var2.mY(), var1.cvK);
      var2.NW().set(cve, var1.cvK.toString());
   }

   private on t(ud var1) {
      if (var1 == null) {
         return null;
      } else {
         UUID var2 = this.ctC.get(var1.mY());
         if (var2 == null) {
            try {
               if (var1.NW().get(cve) instanceof String var4 && !var4.isBlank()) {
                  var2 = UUID.fromString(var4);
               }
            } catch (Exception var5) {
            }
         }

         return var2 != null ? this.ctB.get(var2) : null;
      }
   }

   private boolean c(on var1) {
      if (var1.cvV == null) {
         return false;
      } else {
         var1.cvV.cancel();
         var1.cvV = null;
         return true;
      }
   }

   private void b(on var1, boolean var2) {
      if (var1 != null) {
         this.e(var1);
         if (var2) {
            this.c(var1);
         }

         if (var1.cvU != null) {
            int var3 = var1.cvU;
            if (var1.cvK.equals(this.ctC.get(var3))) {
               this.a(var3, this.ctD.get(var3));
               this.ctC.remove(var3, var1.cvK);
            }

            var1.cvU = null;
         }

         this.ctB.remove(var1.cvK);
      }
   }

   private void u(ud var1) {
      if (var1 != null) {
         if (var1.jw() instanceof Player var2) {
            this.ctw.Bv().am(var2.getUniqueId());
            nM var4 = var1.ah(nM.class);
            if (var4 != null && this.ctw.Bx() != null) {
               this.ctw.Bx().v(var2, var4);
            }
         }

         if (this.ctw.Bz() != null) {
            this.ctw.Bz().cw(var1.mY());
         }

         if (this.ctw.BB() != null) {
            this.ctw.BB().cw(var1.mY());
         }
      }
   }

   private void d(on var1) {
      if (var1 != null) {
         this.e(var1);
         var1.cvZ = 24;
         var1.cvY = null;
         if (var1.cvU != null) {
            ud var2 = uk.Oa().getById(var1.cvU);
            if (var2 != null && var2.jw() instanceof Player var3) {
               var1.cvX = this.ctw.BD().b(var3, () -> {
                  if (!this.ctw.isEnabled() || !this.ctw.Br()) {
                     this.e(var1);
                  } else if (var1.cvU == null) {
                     this.e(var1);
                  } else {
                     ud var2x = uk.Oa().getById(var1.cvU);
                     if (var2x != null && var2x.nv() && var2x.jw() instanceof Player var3x) {
                        nM var8 = var2x.ah(nM.class);
                        if (var8 == null) {
                           this.e(var1);
                        } else {
                           int var5 = var3x.getEntityId();
                           this.s(var2x);
                           this.cty.at(var3x);
                           boolean var6 = var1.cvY == null || var1.cvY != var5;
                           boolean var7 = this.g(var3x, var8);
                           if (var6 || var7) {
                              this.c(var2x, var8);
                              this.b(var2x, var8);
                           }

                           if (var6) {
                              this.ctA.ae(var2x);
                           }

                           var1.cvY = var5;
                           if (--var1.cvZ <= 0) {
                              this.e(var1);
                           }
                        }
                     } else {
                        if (--var1.cvZ <= 0) {
                           this.e(var1);
                        }
                     }
                  }
               }, () -> this.e(var1), 1L, 10L);
            }
         }
      }
   }

   private void e(on var1) {
      if (var1 != null && var1.cvX != null) {
         var1.cvX.cancel();
         var1.cvX = null;
         var1.cvZ = 0;
         var1.cvY = null;
      }
   }

   private boolean g(Player var1, nM var2) {
      if (var2.um() || var1.getInventory().getHelmet() != null && !var1.getInventory().getHelmet().getType().isAir()) {
         if (var2.un() || var1.getInventory().getChestplate() != null && !var1.getInventory().getChestplate().getType().isAir()) {
            if (var2.uo() || var1.getInventory().getLeggings() != null && !var1.getInventory().getLeggings().getType().isAir()) {
               if (var2.uq() || var1.getInventory().getBoots() != null && !var1.getInventory().getBoots().getType().isAir()) {
                  if (!var2.wP()) {
                     return var1.getInventory().getItemInMainHand() == null || var1.getInventory().getItemInMainHand().getType().isAir();
                  } else {
                     return var1.getInventory().getItem(0) == null || var1.getInventory().getItem(0).getType().isAir()
                        ? true
                        : var2.wj() > 0 && (var1.getInventory().getItemInOffHand() == null || var1.getInventory().getItemInOffHand().getType().isAir());
                  }
               } else {
                  return true;
               }
            } else {
               return true;
            }
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private void v(ud var1) {
      try {
         if (var1.nv()) {
            var1.despawn();
         }
      } catch (Exception var3) {
         this.ctw.getLogger().warning("Failed to despawn NPC " + var1.mY() + ": " + var3.getMessage());
      }

      this.w(var1);
   }

   private void w(ud var1) {
      if (var1 != null) {
         this.a(var1.mY(), var1);
         this.ctA.remove(var1.mY());
      }

      try {
         uk.Oa().deregister(var1);
      } catch (Exception var3) {
         this.ctw.getLogger().warning("Failed to deregister NPC " + var1.mY() + ": " + var3.getMessage());
      }
   }

   private void x(ud var1) {
      if (var1 != null) {
         if (this.g(var1) && var1.nv() && var1.jw() instanceof Player) {
            int var2 = var1.mY();
            this.ctD.put(var2, var1);
            Player var3 = (Player)var1.jw();
            this.ctG.put(var2, var3.getWorld().getUID());
            this.ctH.put(var2, this.ctA.b(var2, var1.jx()));
            if (var1.NW().ba(cvf)) {
               String var4 = var1.NW().get(cvf);
               if (var4 != null) {
                  this.ctI.put(var2, var4);
               }
            } else {
               this.ctI.remove(var2);
            }

            UUID var7 = this.ctF.remove(var2);
            if (var7 != null) {
               this.ctE.remove(var7, var2);
            }

            nM var5 = var1.ah(nM.class);
            UUID var6 = var5 == null ? null : var5.tE();
            if (var6 != null) {
               this.ctF.put(var2, var6);
               this.ctE.put(var6, var2);
            }

            this.d(var1, var5);
            if (this.ctw.BF() != null) {
               this.ctw.BF().ag(var1);
            }
         } else {
            this.a(var1.mY(), var1);
         }
      }
   }

   private void d(ud var1, nM var2) {
      if (var1 != null) {
         int var3 = var1.mY();
         if (var2 != null && var2.wP() && this.g(var1) && var1.nv() && var1.jw() instanceof Player) {
            this.ctM.add(var3);
         } else {
            this.ctM.remove(var3);
         }
      }
   }

   private boolean a(int var1, ud var2) {
      if (var2 != null && this.ctD.remove(var1, var2)) {
         this.co(var1);
         return true;
      } else {
         return false;
      }
   }

   private void cn(int var1) {
      this.ctD.remove(var1);
      this.co(var1);
   }

   private void co(int var1) {
      if (this.ctw.BF() != null) {
         this.ctw.BF().cr(var1);
      }

      this.ctA.remove(var1);
      this.ctG.remove(var1);
      this.ctH.remove(var1);
      this.ctI.remove(var1);
      this.ctJ.remove(var1);
      this.ctM.remove(var1);
      UUID var2 = this.ctF.remove(var1);
      if (var2 != null) {
         this.ctE.remove(var2, var1);
      }
   }

   private String a(uH var1, Player var2) {
      String var3 = var1.iA();
      if (var3 == null || var3.isBlank()) {
         var3 = var1.jx();
      }

      if (var3 == null || var3.isBlank()) {
         var3 = var1.getKey();
      }

      String var4 = var2 != null ? var2.getName() : cua;
      return var3.replace(cvg, var1.getKey()).replace(cvh, var4);
   }

   private String a(uH var1) {
      String var2 = var1.iA();
      if (var2 == null || var2.isBlank()) {
         var2 = var1.jx();
      }

      if (var2 == null || var2.isBlank()) {
         var2 = var1.getKey();
      }

      return "Editor:" + var2;
   }

   private String ab(String var1, String var2) {
      String var3 = wc.K(var1 == null ? "" : var1).trim();
      if (var3.isEmpty()) {
         var3 = wc.K(var2 == null ? "" : var2).trim();
      }

      if (var3.isEmpty()) {
         var3 = cuI;
      }

      return var3.length() > 16 ? var3.substring(0, 16) : var3;
   }

   public void Cx() {
      this.ctA.shutdown();
   }

   private boolean a(Location var1, World var2) {
      return var1 != null && var1.getWorld() != null && var2 != null && var1.getWorld().getUID().equals(var2.getUID());
   }

   public String y(ud var1) {
      if (!this.ctw.Bk()) {
         return null;
      } else {
         return var1 == null ? null : this.ctI.get(var1.mY());
      }
   }

   public boolean a(ud var1, uH var2, UUID var3) {
      return !this.ctw.Bk() ? false : this.a(() -> this.b(var1, var2, var3));
   }

   public boolean z(ud var1) {
      return !this.ctw.Bk() ? false : var1 != null && this.ctC.containsKey(var1.mY());
   }

   public boolean a(ud var1, UUID var2, PracticeBotTargetChangeCause var3) {
      if (!this.ctw.Bl()) {
         return false;
      } else if (var1 == null) {
         return false;
      } else if (var1.jw() instanceof Player var4 && !Bukkit.isOwnedByCurrentRegion(var4)) {
         this.ctw.BD().c(var4, () -> {
            nM var4x = var1.ah(nM.class);
            this.a(var1, var4x, var2, var3, true);
         });
         return this.h(var1);
      } else {
         nM var6 = var1.ah(nM.class);
         return this.a(var1, var6, var2, var3, true);
      }
   }

   public void a(UUID var1, Location var2, long var3) {
      if (var1 != null && var2 != null && var2.getWorld() != null) {
         Location var5 = var2.clone();

         for (ud var7 : this.Cs()) {
            if (var7 != null && var7.jw() instanceof Player var8) {
               this.ctw.BD().c(var8, () -> {
                  if (var7.nv() && var7.jw() == var8) {
                     nM var7x = var7.ah(nM.class);
                     if (var7x != null && var1.equals(var7x.tG())) {
                        var7.NX().cancelNavigation();
                        if (var7x.uu() && this.ctw.BB() != null) {
                           this.ctw.BB().a(var7, var8, var1, var7x, var5, var3);
                        } else if (var7x.ut() && this.ctw.Bz() != null) {
                           this.ctw.Bz().b(var7, var8, var1, var5, var3);
                        }
                     }
                  }
               });
            }
         }
      }
   }

   public boolean c(UUID var1, oi var2) {
      return this.a(() -> {
         if (var1 == null) {
            return false;
         } else {
            ud var3 = uk.Oa().getByUniqueId(var1);
            if (var3 != null && this.g(var3)) {
               this.b(var3, var2 == null ? oi.MANUAL : var2);
               return true;
            } else {
               return false;
            }
         }
      });
   }

   private String aa(ud var1) {
      if (var1 != null && this.g(var1)) {
         return var1.NW().ba(cvf) ? var1.NW().get(cvf) : null;
      } else {
         return null;
      }
   }

   private boolean b(ud var1, uH var2, UUID var3) {
      if (var1 == null || var2 == null || !this.g(var1)) {
         return false;
      } else if (this.t(var1) != null) {
         throw new IllegalStateException(cvi);
      } else {
         nM var4 = var1.ah(nM.class);
         if (var4 == null) {
            return false;
         } else {
            var4.tW();
            String var5 = this.aa(var1);
            UUID var6 = var4.tG();
            this.u(var1);
            if (var1.nv() && var1.jw() instanceof Player var7) {
               this.cty.a(var7, var4);
            }

            this.a(var4, var2, this.f(var1, var3));
            this.x(var1);
            this.c(var1, var4);
            this.p(var1);
            this.b(var1, var4);
            var1.NW().set(cvf, var2.getKey());
            this.ctI.put(var1.mY(), var2.getKey());
            UUID var9 = var4.tG();
            if (!Objects.equals(var6, var9)) {
               this.ctw.BN().a(var1, var6, var9, var9 == null ? PracticeBotTargetChangeCause.TEMPLATE_CLEAR : PracticeBotTargetChangeCause.TEMPLATE_BIND);
            }

            this.ctw.BN().a(var1, var5, var2.getKey(), PracticeBotTemplateApplyCause.API);
            this.ctw.BN().aq(var1);
            return true;
         }
      }
   }

   private boolean a(ud var1, nM var2, UUID var3, PracticeBotTargetChangeCause var4, boolean var5) {
      if (var1 != null && var2 != null && this.g(var1)) {
         var3 = this.f(var1, var3);
         boolean var6 = var4 == PracticeBotTargetChangeCause.API;
         boolean var7 = false;
         if (var6 && var2.tH()) {
            var2.ay(false);
            var2.az(false);
            var7 = true;
         }

         UUID var8 = var2.tG();
         boolean var9 = !Objects.equals(var8, var3);
         boolean var10 = var3 == null && var2.us() && var1.jw() instanceof Player var11 && this.ctw.Bx() != null;
         boolean var16 = var3 == null && var2.ut() && var1.jw() instanceof Player var17 && this.ctw.Bz() != null;
         boolean var18 = var3 == null && var2.uu() && var1.jw() instanceof Player var19 && this.ctw.BB() != null;
         if (!var9 && !var7) {
            if (var10 && var1.jw() instanceof Player var25) {
               this.ctw.Bx().p(var1, var25, var2);
               this.ctw.BN().aq(var1);
               return true;
            } else if (var16 && var1.jw() instanceof Player var24) {
               this.ctw.Bz().i(var1, var24, var2);
               this.ctw.BN().aq(var1);
               return true;
            } else if (var18 && var1.jw() instanceof Player var23) {
               this.ctw.BB().s(var1, var23, var2);
               this.ctw.BN().aq(var1);
               return true;
            } else {
               return false;
            }
         } else {
            if (var9) {
               var2.u(var3);
            }

            if (var5) {
               this.b(var1, var2);
            }

            if (var9 && var10 && var1.jw() instanceof Player var20) {
               this.ctw.Bx().p(var1, var20, var2);
            }

            if (var9 && var16 && var1.jw() instanceof Player var21) {
               this.ctw.Bz().i(var1, var21, var2);
            }

            if (var9 && var18 && var1.jw() instanceof Player var22) {
               this.ctw.BB().s(var1, var22, var2);
            }

            if (var9) {
               this.ctw.BN().a(var1, var8, var3, var4);
            }

            this.ctw.BN().aq(var1);
            return true;
         }
      } else {
         return false;
      }
   }

   private UUID f(ud var1, UUID var2) {
      return var2 != null && var1 != null && var1.jw() instanceof Player var3 ? a(var3.getUniqueId(), var2) : var2;
   }

   static UUID a(UUID var0, UUID var1) {
      return var0 != null && var0.equals(var1) ? null : var1;
   }

   private void a(int var1, UUID var2) {
      if (var2 != null) {
         for (ud var4 : this.Cs()) {
            if (var4 != null && var4.mY() != var1 && var4.jw() instanceof Player var5) {
               this.ctw.BD().c(var5, () -> {
                  if (var4.nv() && var4.jw() == var5) {
                     nM var4x = var4.ah(nM.class);
                     if (var4x != null && var2.equals(var4x.tG())) {
                        this.a(var4, var4x, null, PracticeBotTargetChangeCause.AUTO_CLEAR, true);
                     }
                  }
               });
            }
         }
      }
   }

   private <T> T a(Callable<T> var1) {
      if (Bukkit.isPrimaryThread()) {
         try {
            return (T)var1.call();
         } catch (Exception var3) {
            throw new RuntimeException(var3);
         }
      } else {
         throw new IllegalStateException(cvj);
      }
   }

   private void a(Location var1, String var2) {
      if (var1 == null || var1.getWorld() == null || !Bukkit.isOwnedByCurrentRegion(var1)) {
         throw new IllegalStateException("PracticeBot must " + var2 + " on the location's owning region.");
      }
   }
}
