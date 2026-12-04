package com.sheldera.practicebot.x;

import java.util.Objects;

public final class pC {
   private pC() {
   }

   public static pE a(pK var0, pG var1) {
      Objects.requireNonNull(var1, "frame");
      if (var0 == null) {
         if (var1.Fv()) {
            return new pE(pF.HOLD, null, pD.SURVIVAL_OVERRIDE, pJ.DISENGAGE_HEAL);
         } else {
            return var1.Fu() == null ? new pE(pF.HOLD, null, pD.NONE, pJ.NONE) : new pE(pF.START, var1.Fu(), pD.NONE, pJ.NONE);
         }
      } else if (var1.Fv()) {
         return new pE(pF.YIELD_SURVIVAL, var0.EC(), pD.SURVIVAL_OVERRIDE, a(var0, true));
      } else if (var1.FA()) {
         return new pE(pF.COMPLETE, var0.EC(), pD.NONE, pJ.NONE);
      } else {
         pD var2 = b(var0, var1);
         if (var2 != pD.NONE) {
            return !var0.FJ() ? new pE(pF.CANCEL, null, var2, pJ.NONE) : new pE(pF.RECOVER, var0.EC(), var2, a(var0, false));
         } else {
            return new pE(pF.CONTINUE, var0.EC(), pD.NONE, pJ.NONE);
         }
      }
   }

   public static long t(long var0, long var2) {
      if (var0 >= 0L && var2 >= 1L) {
         return var0 > Long.MAX_VALUE - var2 ? Long.MAX_VALUE : var0 + var2;
      } else {
         throw new IllegalArgumentException("invalid sequence duration");
      }
   }

   private static pD b(pK var0, pG var1) {
      if (var1.FB() > var0.FM()) {
         return pD.DEADLINE_EXPIRED;
      } else if (var1.Fz()) {
         return pD.TECHNICAL_FAILURE;
      } else if (!var1.Fx()) {
         return pD.RESOURCE_INVALIDATED;
      } else if (!var1.Fy()) {
         return pD.TERRAIN_INVALIDATED;
      } else {
         return !var1.Fw() ? pD.TARGET_WINDOW_LOST : pD.NONE;
      }
   }

   private static pJ a(pK var0, boolean var1) {
      pH var2 = var0.FN();
      if (var2.FF()) {
         return pJ.EVADE_OWN_CART;
      } else if (var2.FG()) {
         return pJ.STABILIZE_PEARL_LANDING;
      } else if (var0.EC() == pO.XBOW && var2.FI()) {
         return pJ.RELOAD_XBOW;
      } else {
         return var1 ? pJ.DISENGAGE_HEAL : pJ.REACQUIRE_SPACING;
      }
   }
}
