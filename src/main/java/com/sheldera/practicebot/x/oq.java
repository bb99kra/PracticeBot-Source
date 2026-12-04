package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.TextDisplay;
import org.bukkit.entity.Display.Billboard;
import org.bukkit.entity.TextDisplay.TextAlignment;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Team.Option;
import org.bukkit.scoreboard.Team.OptionStatus;
import org.bukkit.util.Transformation;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class oq {
   static final int cwc = 16;
   private static final String cwd = "practicebot_nameplate";
   private static final String cwe = "practicebot_nameplate_npc_";
   private final PracticeBotPlugin cwf;
   private final oz cwg;
   private final Map<Integer, String> cwh = new ConcurrentHashMap<>();
   private final Map<Integer, os> cwi = new ConcurrentHashMap<>();
   private final Map<Integer, or> cwj = new ConcurrentHashMap<>();
   private final Map<Integer, Long> cwk = new ConcurrentHashMap<>();
   private final Map<String, String> cwl = new ConcurrentHashMap<>();
   private final AtomicBoolean cwm = new AtomicBoolean();
   private final Map<String, ou> cwn = new HashMap<>();

   public oq(PracticeBotPlugin var1) {
      this.cwf = var1;
      this.cwg = var1.BD().Og() ? new oz(var1) : null;
      var1.BD().c(this::CV, 20L, 40L);
   }

   public os ac(String var1, String var2) {
      String var3 = var1 == null ? "" : var1;
      String var4 = var2 == null ? "Bot" : var2;
      String var5 = wc.K(var3);
      String var6 = wc.K(var4).trim();
      if (var6.isEmpty()) {
         var6 = "Bot";
         var4 = var6;
      }

      String var7 = var5 + var6;
      os var8 = this.dc(var7);
      return this.cwf.Bs().xs() ? var8.dh(var3 + var4) : var8;
   }

   public boolean xs() {
      return this.cwf.Bs().xs();
   }

   public os db(String var1) {
      String var2 = var1 == null ? "Bot" : var1;
      String var3 = wc.K(var2).trim();
      if (var3.isEmpty()) {
         var2 = "Bot";
         var3 = var2;
      }

      return this.dc(var3).dh(var2);
   }

   private os dc(String var1) {
      os var2 = a(var1, var2x -> {
         String var3 = this.cwl.get(var2x);
         return var3 != null && !var3.equals(var1) ? true : Bukkit.getOnlinePlayers().stream().anyMatch(var1xx -> var1xx.getName().equals(var2x));
      });
      this.cwl.putIfAbsent(var2.CX(), var1);
      return var2;
   }

   static os a(String var0, Predicate<String> var1) {
      String var2 = var0 != null && !var0.isBlank() ? var0 : "Bot";
      if (var2.length() <= 16) {
         return new os(var2, "", "");
      } else {
         int var3 = Math.min(16, var2.length());

         for (int var4 = var3; var4 >= 1; var4--) {
            for (int var5 = 0; var5 + var4 <= var2.length(); var5++) {
               String var6 = var2.substring(var5, var5 + var4);
               if (!var6.isBlank() && var6.equals(var6.strip()) && !var1.test(var6)) {
                  return new os(var6, var2.substring(0, var5), var2.substring(var5 + var4));
               }
            }
         }

         return new os(var2.substring(0, 16), "", var2.substring(16));
      }
   }

   public void a(ud var1, os var2, boolean var3) {
      if (var1 != null && var2 != null) {
         int var4 = var1.mY();
         this.cwi.put(var4, var2);
         if (var2.CZ()) {
            this.a(var1, var2);
         }

         if (var2.CW()) {
            String var5 = this.cwh.putIfAbsent(var4, var2.CX());
            if (var5 == null) {
               this.cwf.BD().m(() -> {
                  if (var2.CX().equals(this.cwh.get(var4))) {
                     ou var4x = this.cwn.get(var2.CX());
                     if (var4x == null) {
                        var4x = new ou(var2, var3, 0);
                        this.cwn.put(var2.CX(), var4x);
                     }

                     var4x.cwM++;
                     this.a(var4x, true);
                  }
               });
            }
         }
      }
   }

   public boolean b(ud var1, String var2) {
      if (var1 == null) {
         return false;
      } else {
         int var3 = var1.mY();
         os var4 = this.cwi.get(var3);
         if (var4 != null && var4.CZ()) {
            String var5 = var2 != null && !var2.isBlank() ? var2 : "Bot";
            if (var5.equals(var4.CY())) {
               return true;
            } else {
               os var6 = var4.di(var5);
               this.cwi.put(var3, var6);
               this.cwl.put(var4.CX(), wc.K(var5).trim());
               this.a(var1, var6);
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public void ae(ud var1) {
      if (var1 != null) {
         int var2 = var1.mY();
         os var3 = this.cwi.get(var2);
         if (var3 != null) {
            if (var3.CZ()) {
               or var4 = this.cwj.get(var2);
               LivingEntity var5 = var1.jw() instanceof LivingEntity var6 && var6.isValid() ? var6 : null;
               boolean var9 = false;
               if (var4 != null && var5 != null && var4.cwp == var5 && var4.cwq.isValid()) {
                  try {
                     var9 = var4.cwq.getVehicle() == var5;
                  } catch (RuntimeException var8) {
                  }
               }

               if (!var9) {
                  this.a(var1, var3);
               }
            }

            if (var3.CW()) {
               this.cwf.BD().m(() -> {
                  ou var3x = this.cwn.get(var3.CX());
                  if (var3x != null && var3.CX().equals(this.cwh.get(var2))) {
                     this.a(var3x, true);
                  }
               });
            }
         }
      }
   }

   public void af(ud var1) {
      if (var1 != null) {
         int var2 = var1.mY();
         os var3 = this.cwi.get(var2);
         if (var3 != null && var3.CZ()) {
            long var4 = this.cwk.merge(var2, 1L, Long::sum);
            this.cp(var2);
            this.a(var1, var4, 0, 1L);
         }
      }
   }

   private void a(ud var1, long var2, int var4, long var5) {
      if (this.b(var1, var2)) {
         if (var1.jw() instanceof LivingEntity var7 && var7.isValid()) {
            this.cwf.BD().a(var7, () -> this.a(var1, var7, var2, var4), () -> this.a(var1, var2, var4), var5);
         } else {
            this.a(var1, var2, var4);
         }
      }
   }

   private void a(ud var1, LivingEntity var2, long var3, int var5) {
      if (this.b(var1, var3)) {
         os var6 = this.cwi.get(var1.mY());
         if (var6 != null && var6.CZ()) {
            if (var1.jw() == var2 && var2.isValid()) {
               or var7 = this.cwj.get(var1.mY());
               if (!a(var7, var2)) {
                  this.a(var1.mY(), var2, var6);
                  var7 = this.cwj.get(var1.mY());
               }

               if (a(var7, var2)) {
                  this.cwk.remove(var1.mY(), var3);
               } else {
                  this.a(var1, var3, var5);
               }
            } else {
               this.a(var1, var3, var5);
            }
         } else {
            this.cwk.remove(var1.mY(), var3);
         }
      }
   }

   private void a(ud var1, long var2, int var4) {
      if (this.b(var1, var2)) {
         if (var4 < 5) {
            this.cwf.BD().c(() -> this.a(var1, var2, var4 + 1, 1L), 1L);
         }
      }
   }

   private boolean b(ud var1, long var2) {
      return var1 != null && var2 == this.cwk.getOrDefault(var1.mY(), -1L) && this.cwi.containsKey(var1.mY());
   }

   private static boolean a(or var0, LivingEntity var1) {
      if (var0 != null && var0.cwp == var1 && var0.cwq.isValid()) {
         try {
            return var0.cwq.getVehicle() == var1;
         } catch (RuntimeException var3) {
            return false;
         }
      } else {
         return false;
      }
   }

   public void remove(int var1) {
      this.cwk.remove(var1);
      this.cwi.remove(var1);
      this.cp(var1);
      String var2 = this.cwh.remove(var1);
      if (var2 != null && this.cwf.BD() != null) {
         this.cwf.BD().m(() -> this.dd(var2));
      }
   }

   public void shutdown() {
      for (Integer var4 : this.cwj.keySet().toArray(Integer[]::new)) {
         this.cp(var4);
      }

      for (ou var6 : this.cwn.values()) {
         this.a(var6);
      }

      this.cwn.clear();
      this.cwh.clear();
      this.cwi.clear();
      this.cwk.clear();
      this.cwl.clear();
   }

   public Set<UUID> CU() {
      HashSet var1 = new HashSet();

      for (or var3 : this.cwj.values()) {
         var1.add(var3.cwq.getUniqueId());
      }

      return Set.copyOf(var1);
   }

   public boolean ac(Entity var1) {
      if (!(var1 instanceof TextDisplay)) {
         return false;
      } else {
         UUID var2 = var1.getUniqueId();

         for (or var4 : this.cwj.values()) {
            if (var4.cwq.getUniqueId().equals(var2)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean ad(Entity var0) {
      return var0 instanceof TextDisplay && var0.getScoreboardTags().contains("practicebot_nameplate");
   }

   private void dd(String var1) {
      ou var2 = this.cwn.get(var1);
      if (var2 != null && --var2.cwM <= 0) {
         this.cwn.remove(var1);
         this.a(var2);
      }
   }

   public String b(int var1, String var2) {
      os var3 = this.cwi.get(var1);
      return var3 == null ? var2 : var3.displayName();
   }

   private void CV() {
      if (!this.cwn.isEmpty()) {
         for (ou var2 : this.cwn.values()) {
            this.a(var2, false);
         }
      }
   }

   private void a(ou var1, boolean var2) {
      if (this.cwg != null) {
         this.b(var1, var2);
      } else {
         Set var3 = Collections.newSetFromMap(new IdentityHashMap());
         var3.add(Bukkit.getScoreboardManager().getMainScoreboard());
         Bukkit.getOnlinePlayers().forEach(var1x -> var3.add(var1x.getScoreboard()));

         for (Scoreboard var5 : var3) {
            Team var6 = var1.cwK.get(var5);
            if (var6 == null || var2) {
               if (var6 == null) {
                  var6 = var5.registerNewTeam(this.a(var5, var1.cwH.CX()));
                  var1.cwK.put(var5, var6);
               }

               var6.setPrefix(var1.cwH.prefix());
               var6.setSuffix(var1.cwH.suffix());
               var6.setOption(Option.NAME_TAG_VISIBILITY, var1.cwH.CZ() ? OptionStatus.NEVER : OptionStatus.ALWAYS);
               var6.setOption(Option.COLLISION_RULE, var1.cwI ? OptionStatus.ALWAYS : OptionStatus.NEVER);
               var6.addEntry(var1.cwH.CX());
            }
         }
      }
   }

   private void b(ou var1, boolean var2) {
      for (Player var4 : Bukkit.getOnlinePlayers()) {
         UUID var5 = var4.getUniqueId();
         int var6 = var4.getEntityId();
         Integer var7 = var1.cwL.put(var5, var6);
         boolean var8 = var7 != null && var7 == var6;
         if (!var8 || var2) {
            this.cwf.BD().b(var4, () -> {
               if (var4.isValid() && var4.isOnline() && var1.cwL.getOrDefault(var5, -1) == var6) {
                  if (var8) {
                     this.cwg.b(var4, var1.cwJ, var1.cwH, var1.cwI);
                  } else {
                     this.cwg.a(var4, var1.cwJ, var1.cwH, var1.cwI);
                  }
               }
            }, () -> var1.cwL.remove(var5, var6));
         }
      }
   }

   private void a(ou var1) {
      if (this.cwg != null) {
         for (Player var7 : Bukkit.getOnlinePlayers()) {
            UUID var4 = var7.getUniqueId();
            if (var1.cwL.containsKey(var4)) {
               this.cwf.BD().c(var7, () -> this.cwg.i(var7, var1.cwJ));
            }
         }

         var1.cwL.clear();
      } else {
         for (Team var3 : var1.cwK.values()) {
            try {
               var3.unregister();
            } catch (IllegalStateException var5) {
            }
         }

         var1.cwK.clear();
      }
   }

   private String a(Scoreboard var1, String var2) {
      String var3 = Integer.toUnsignedString(var2.hashCode(), 36);
      String var4 = "pb_" + var3;
      if (var4.length() > 16) {
         var4 = var4.substring(0, 16);
      }

      String var5 = var4;

      for (int var6 = 0; var1.getTeam(var5) != null; var6++) {
         String var7 = Integer.toString(var6, 36);
         var5 = var4.substring(0, Math.min(var4.length(), 16 - var7.length())) + var7;
      }

      return var5;
   }

   static String de(String var0) {
      long var1 = -3750763034362895579L;
      String var3 = var0 == null ? "" : var0;

      for (int var4 = 0; var4 < var3.length(); var4++) {
         var1 ^= var3.charAt(var4);
         var1 *= 1099511628211L;
      }

      String var6 = Long.toUnsignedString(var1, 36);
      return "pbn_" + var6.substring(0, Math.min(12, var6.length()));
   }

   private void a(ud var1, os var2) {
      if (var1.jw() instanceof LivingEntity var3 && var3.isValid()) {
         this.a(var1.mY(), var3, var2);
      }
   }

   private void a(int var1, LivingEntity var2, os var3) {
      this.cp(var1);
      this.a(var2, null);

      try {
         TextDisplay var4 = var2.getWorld().spawn(var2.getLocation(), TextDisplay.class, var3x -> {
            var3x.setPersistent(false);
            var3x.setInvulnerable(true);
            var3x.setGravity(false);
            var3x.setSilent(true);
            var3x.setAlignment(TextAlignment.CENTER);
            var3x.setTeleportDuration(0);
            this.a(var3x, var2.isSneaking());
            var3x.addScoreboardTag("practicebot_nameplate");
            var3x.addScoreboardTag("practicebot_nameplate_npc_" + var1);
         });

         try {
            if (!var2.addPassenger(var4)) {
               var4.remove();
               this.df("Minecraft rejected the nameplate attachment");
               return;
            }
         } catch (RuntimeException var6) {
            var4.remove();
            throw var6;
         }

         or var5 = new or(var1, var2, var4, var3);
         var5.cwu = this.cwf.Bs().xm();
         var5.cwv = var2.isSneaking();
         this.cwj.put(var1, var5);
         this.a(var5, true);
         var5.aOf = this.cwf.BD().b(var2, () -> this.a(var5, false), () -> this.b(var5), 1L, 1L);
      } catch (RuntimeException var7) {
         this.df(var7.getClass().getSimpleName() + ": " + var7.getMessage());
      }
   }

   private void a(or var1, boolean var2) {
      if (this.cwj.get(var1.cwo) != var1 || !var1.cwp.isValid() || !var1.cwq.isValid()) {
         this.b(var1);
      } else if (this.a(var1)) {
         long var3 = this.cwf.Bs().xm();
         if (var1.cwu != var3) {
            this.a(var1.cwq, var1.cwp.isSneaking());
            var1.cwu = var3;
            var1.cwv = var1.cwp.isSneaking();
            var2 = true;
         }

         double var5 = var1.cwp.getHealth();
         double var7 = var1.cwp.getMaxHealth();
         boolean var9 = Double.compare(var5, var1.cww) != 0 || Double.compare(var7, var1.cwx) != 0;
         boolean var10 = var1.cwp.isSneaking();
         if (var1.cwv != var10) {
            var1.cwq.setTextOpacity((byte)this.cwf.Bs().z1(var10));
            var1.cwv = var10;
         }

         boolean var11 = ++var1.cws >= this.cwf.Bs().xD();
         if (var2 || var9 || var11) {
            var1.cws = 0L;
            var1.cww = var5;
            var1.cwx = var7;
            String var12 = a(this.cwf.Bs().xE(), this.cwf.Bs().xI(), var1.cwr.CY(), var5, var7, this.cwf.Bs().xH(), this.cwf.Bs().xF(), this.cwf.Bs().xG());
            if (!var12.equals(var1.cwt)) {
               var1.cwq.setText(var12);
               var1.cwt = var12;
            }
         }
      }
   }

   private void a(TextDisplay var1, boolean var2) {
      var1.setBillboard(Billboard.valueOf(this.cwf.Bs().xy()));
      var1.setShadowed(this.cwf.Bs().xt());
      var1.setSeeThrough(this.cwf.Bs().xu());
      var1.setViewRange(this.cwf.Bs().xB());
      var1.setLineWidth(this.cwf.Bs().xC());
      var1.setTextOpacity((byte)this.cwf.Bs().z1(var2));
      String var3 = this.cwf.Bs().xv();
      var1.setDefaultBackground("VANILLA".equals(var3));
      if (!"VANILLA".equals(var3)) {
         int var4 = this.cwf.Bs().xw();
         int var5 = "CUSTOM".equals(var3) ? this.cwf.Bs().xx() : 0;
         var1.setBackgroundColor(Color.fromARGB(var5, var4 >>> 16 & 0xFF, var4 >>> 8 & 0xFF, var4 & 0xFF));
      }

      float var6 = this.cwf.Bs().xz();
      var1.setTransformation(
         new Transformation(new Vector3f(0.0F, this.cwf.Bs().xA(), 0.0F), new Quaternionf(), new Vector3f(var6, var6, var6), new Quaternionf())
      );
   }

   private boolean a(or var1) {
      if (var1.cwq.getVehicle() == var1.cwp) {
         if (++var1.cwy >= 20L) {
            var1.cwy = 0L;
            this.a(var1.cwp, var1.cwq);
         }

         return true;
      } else {
         try {
            if (Bukkit.isOwnedByCurrentRegion(var1.cwq) && var1.cwp.addPassenger(var1.cwq)) {
               return true;
            }
         } catch (RuntimeException var5) {
         }

         int var2 = var1.cwo;
         LivingEntity var3 = var1.cwp;
         os var4 = var1.cwr;
         this.b(var1);
         if (var3.isValid() && this.cwi.get(var2) == var4) {
            this.a(var2, var3, var4);
         }

         return false;
      }
   }

   private void a(LivingEntity var1, TextDisplay var2) {
      for (Entity var4 : var1.getPassengers()) {
         if (var4 != var2 && var4 instanceof TextDisplay var5 && var5.getScoreboardTags().contains("practicebot_nameplate")) {
            try {
               var5.remove();
            } catch (RuntimeException var7) {
            }
         }
      }
   }

   static String a(String var0, String var1, String var2, double var3, double var5, int var7, boolean var8, boolean var9) {
      double var10 = Math.max(0.0, var5);
      double var12 = Math.max(0.0, Math.min(var3, var10));
      String var14 = (var0 == null ? "{name}" : var0).replace("{name}", var2 == null ? "Bot" : var2);
      if (!var8) {
         return wc.cO(var14);
      } else {
         String var15 = var1 == null ? "&c{health}❤" : var1;
         var15 = var15.replace("{max_health}", a(var10, var7))
            .replace("{health}", a(var12, var7))
            .replace("{max_hearts}", a(var10 / 2.0, var7))
            .replace("{hearts}", a(var12 / 2.0, var7))
            .replace("{percent}", a(var10 <= 0.0 ? 0.0 : var12 * 100.0 / var10, var7));
         return wc.cO(var9 ? var15 + "\n" + var14 : var14 + "\n" + var15);
      }
   }

   private static String a(double var0, int var2) {
      int var3 = Math.max(0, Math.min(2, var2));
      return String.format(Locale.ROOT, "%." + var3 + "f", var0);
   }

   private void cp(int var1) {
      or var2 = this.cwj.remove(var1);
      if (var2 != null) {
         this.c(var2);
      }
   }

   private void b(or var1) {
      if (var1 != null) {
         this.cwj.remove(var1.cwo, var1);
         this.c(var1);
      }
   }

   private void c(or var1) {
      ScheduledTask var2 = var1.aOf;
      if (var2 != null) {
         var2.cancel();
      }

      UUID var3 = var1.cwq.getUniqueId();
      ot var4 = ot.ae(var1.cwq);
      Runnable var5 = () -> {
         if (var1.cwq.isValid()) {
            var1.cwq.remove();
         }
      };
      boolean var6 = false;

      try {
         if (!var1.cwq.isValid()) {
            var6 = true;
         } else if (var1.cwq.getVehicle() == var1.cwp && Bukkit.isOwnedByCurrentRegion(var1.cwp)) {
            var1.cwp.removePassenger(var1.cwq);
            var5.run();
            var6 = !var1.cwq.isValid();
         } else if (Bukkit.isOwnedByCurrentRegion(var1.cwq)) {
            var5.run();
            var6 = !var1.cwq.isValid();
         }
      } catch (RuntimeException var8) {
      }

      if (!var6 && this.cwf.BD() != null) {
         this.cwf.BD().c(var1.cwq, var5);
      }

      this.a(var1.cwo, var3, var4);
   }

   private void a(int var1, UUID var2, ot var3) {
      if (this.cwf.BD() != null && var3 != null && var3.cwD != null) {
         World var4 = Bukkit.getWorld(var3.cwD);
         if (var4 != null) {
            Location var5 = new Location(var4, var3.cwE, var3.cwF, var3.cwG);
            this.cwf.BD().b(var5, () -> {
               Entity var3x = var4.getEntity(var2);
               if (a(var3x, var1)) {
                  var3x.remove();
               }
            }, 1L);
         }
      }
   }

   private static boolean a(Entity var0, int var1) {
      return var0 instanceof TextDisplay
         && var0.getScoreboardTags().contains("practicebot_nameplate")
         && var0.getScoreboardTags().contains("practicebot_nameplate_npc_" + var1);
   }

   private void df(String var1) {
      if (this.cwm.compareAndSet(false, true)) {
         this.cwf.getLogger().warning("Could not create a bot TextDisplay nameplate: " + var1);
      }
   }
}
