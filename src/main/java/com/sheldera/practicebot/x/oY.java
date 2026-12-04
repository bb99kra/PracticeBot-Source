package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class oY {
   private oY() {
   }

   public static pg a(pb var0) {
      Objects.requireNonNull(var0, "context");
      pa var1 = var0.Ez();
      double var2 = var1.En() + var1.Eo();
      double var4 = var2 - var1.Ep();
      if (!(var1.En() <= 4.0) && !(var2 <= 6.0) && !(var4 <= 2.0)) {
         if (!(var1.En() <= 8.0) && !(var2 <= 10.0) && !(var4 <= 5.0) && (!var1.Eu() || var1.Ev())) {
            return !(var1.En() <= 13.0) && !var1.Es() && !var1.Eu() ? pg.CONTROLLED : pg.MODERATE;
         } else {
            return pg.HIGH;
         }
      } else {
         return pg.CRITICAL;
      }
   }

   public static pe b(pb var0) {
      pg var1 = a(var0);
      pa var2 = var0.Ez();
      if (var1 == pg.CRITICAL) {
         return var2.Ew() ? pe.EMERGENCY_HEAL : pe.ESCAPE;
      } else if (var1 != pg.HIGH) {
         return pe.CONTINUE;
      } else {
         boolean var3 = var2.Ew() && var2.cZ() >= 7.0 && !var2.Er() && !var2.Eu();
         return var3 ? pe.HEAL : pe.DEFEND;
      }
   }

   public static pi c(pb var0) {
      Objects.requireNonNull(var0, "context");
      pa var1 = var0.Ez();
      if (var1.Eu()) {
         return pi.EVADE_CART;
      } else {
         pg var2 = a(var0);
         if ((var2 == pg.CRITICAL || var2 == pg.HIGH) && var1.Es()) {
            return pi.CREATE_SPACE;
         } else {
            double var3 = 3.55 - var0.aggression() * 0.12;
            double var5 = 7.25 + var0.skillLevel() * 0.2 - var0.aggression() * 0.15;
            if (var1.cZ() < var3) {
               return pi.CREATE_SPACE;
            } else {
               return var1.cZ() > var5 ? pi.CLOSE_DISTANCE : pi.HOLD;
            }
         }
      }
   }

   public static boolean a(pO var0, pb var1) {
      Objects.requireNonNull(var0, "technique");
      Objects.requireNonNull(var1, "context");
      pf var2 = var1.Ex();
      pj var3 = var1.Ey();
      pa var4 = var1.Ez();
      boolean var5 = var4.Eq() && var2.EG() >= 1 && var2.EH() >= 1 && var3.EP() && var3.EQ() && var3.DC() && var3.Do();
      if (!var5) {
         return false;
      } else {
         double var6 = var4.cZ();
         boolean var8 = Math.abs(var3.EU()) <= 3;

         return switch (var0) {
            case PRE_CART -> var2.EL() && var2.EK() >= 1 && var8 && e(var6, 3.6, 10.0);
            case PRE_RAIL -> var1.skillLevel() >= 1 && var2.EL() && var2.EK() >= 1 && var8 && e(var6, 3.35, 9.0);
            case INSTA -> var1.skillLevel() >= 2 && var2.EL() && var2.EK() >= 1 && var8 && e(var6, 3.2, 6.75);
            case XBOW -> var1.skillLevel() >= 2 && var2.EM() && var2.EN() && var8 && e(var6, 3.0, 8.5);
            case PEARL_CART -> var1.skillLevel() >= 2
               && var2.EL()
               && var2.EK() >= 1
               && var2.EJ() >= 1
               && var3.ET()
               && e(var6, 4.0, 18.0)
               && (var6 >= 7.0 || var4.Es());
            case BLOCK_CART -> var1.skillLevel() >= 1 && var2.EL() && var2.EK() >= 1 && var2.EI() >= 1 && var3.ER() && e(var6, 2.4, 5.5);
            case LEDGE -> var1.skillLevel() >= 1 && var2.EL() && var2.EK() >= 1 && var3.ES() && e(var6, 2.75, 9.0);
            case CHAIN -> var1.skillLevel() >= 2
               && var2.EL()
               && var2.EG() >= 2
               && var2.EH() >= 2
               && var2.EK() >= 2
               && e(var6, 3.0, 8.5)
               && (var4.Et() || var1.aggression() >= 2 && var4.Es() || var1.skillLevel() >= 3 && var1.aggression() >= 2 && e(var6, 4.0, 7.25));
         };
      }
   }

   public static boolean d(pb var0) {
      Objects.requireNonNull(var0, "context");
      pf var1 = var0.Ex();
      pj var2 = var0.Ey();
      pa var3 = var0.Ez();
      return var0.skillLevel() >= 2
         && var3.Eq()
         && var1.EG() >= 2
         && var1.EH() >= 2
         && var1.EK() >= 2
         && var1.EL()
         && var2.EP()
         && var2.EQ()
         && var2.DC()
         && var2.Do()
         && e(var3.cZ(), 2.75, 8.5);
   }

   public static List<pO> e(pb var0) {
      Objects.requireNonNull(var0, "context");
      ArrayList var1 = new ArrayList();

      for (pO var5 : pO.values()) {
         if (a(var5, var0)) {
            var1.add(new ph(var5, b(var5, var0)));
         }
      }

      var1.sort(Comparator.comparingInt(ph::EO).reversed().thenComparingInt(var0x -> var0x.EC().ordinal()));
      return var1.stream().map(ph::EC).toList();
   }

   public static Optional<pO> a(pb var0, double var1) {
      a(var1, "normalizedRoll");
      ArrayList var3 = new ArrayList();

      for (pO var7 : pO.values()) {
         if (a(var7, var0)) {
            var3.add(new ph(var7, b(var7, var0)));
         }
      }

      var3.sort(Comparator.comparingInt(ph::EO).reversed().thenComparingInt(var0x -> var0x.EC().ordinal()));
      if (var3.isEmpty()) {
         return Optional.empty();
      } else {
         int var9 = var3.stream().mapToInt(ph::EO).sum();
         double var10 = var1 * var9;

         for (ph var8 : var3) {
            var10 -= var8.EO();
            if (var10 < 0.0) {
               return Optional.of(var8.EC());
            }
         }

         return Optional.of(((ph)var3.get(var3.size() - 1)).EC());
      }
   }

   public static pc b(pb var0, double var1) {
      Objects.requireNonNull(var0, "context");
      a(var1, "normalizedRoll");
      pg var3 = a(var0);
      pe var4 = b(var0);
      pi var5 = c(var0);
      if (var0.Ez().Eu()) {
         return a(pd.EVADE_CART, var3, var4, var5);
      } else if (var4 == pe.EMERGENCY_HEAL || var4 == pe.HEAL) {
         return a(pd.HEAL, var3, var4, var5);
      } else if (var4 == pe.ESCAPE) {
         return a(pd.ESCAPE, var3, var4, var5);
      } else if (!var0.Ez().Eq()) {
         return a(pd.REACQUIRE_TARGET, var3, var4, var5);
      } else if (var4 == pe.DEFEND) {
         return a(pd.DEFEND, var3, var4, var5);
      } else {
         Optional var6 = a(var0, var1);
         if (var6.isPresent()) {
            return new pc(pd.EXECUTE_TECHNIQUE, (pO)var6.get(), var3, var4, var5);
         } else {
            pd var7 = switch (var5) {
               case HOLD -> pd.HOLD;
               case CREATE_SPACE -> pd.CREATE_SPACE;
               case CLOSE_DISTANCE -> pd.CLOSE_DISTANCE;
               case EVADE_CART -> pd.EVADE_CART;
            };
            return a(var7, var3, var4, var5);
         }
      }
   }

   private static int b(pO var0, pb var1) {
      pa var2 = var1.Ez();
      int var3 = var1.skillLevel();
      int var4 = var1.aggression();

      return switch (var0) {
         case PRE_CART -> 34 + (3 - var3) * 5;
         case PRE_RAIL -> 36 + var3 * 5;
         case INSTA -> 42 + var3 * 9 + var4 * 4;
         case XBOW -> 38 + var3 * 7 + (var2.Es() ? 10 : 0);
         case PEARL_CART -> 25 + var3 * 7 + (var2.cZ() >= 9.0 ? 42 : 0) + (var2.Es() ? 18 : 0);
         case BLOCK_CART -> 30 + var3 * 6 + (var2.Es() ? 42 : 0) + (var2.cZ() < 3.6 ? 14 : 0);
         case LEDGE -> 78 + var3 * 6;
         case CHAIN -> 34 + var3 * 8 + var4 * 7 + (var2.Et() ? 48 : 0);
      };
   }

   private static pc a(pd var0, pg var1, pe var2, pi var3) {
      return new pc(var0, null, var1, var2, var3);
   }

   private static boolean e(double var0, double var2, double var4) {
      return var0 >= var2 && var0 <= var4;
   }

   static int cx(int var0) {
      return Math.max(0, Math.min(3, var0));
   }

   private static void a(double var0, String var2) {
      if (!Double.isFinite(var0) || var0 < 0.0 || var0 > 1.0) {
         throw new IllegalArgumentException(var2 + " must be in [0, 1]");
      }
   }

   static void b(double var0, String var2) {
      if (!Double.isFinite(var0) || var0 < 0.0) {
         throw new IllegalArgumentException(var2 + " must be finite and non-negative");
      }
   }
}
