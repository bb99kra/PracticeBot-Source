package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

final class ev {
   private final Map<String, ew> qb;
   private final List<ew> commands;

   ev() {
      List var1 = Arrays.asList(
         a(qc, qd, qe, qf),
         a(qg, qh, qi, qj),
         a(qk, ql, qm, qn),
         a(qo, qp, qq, qr),
         a(qs, qt, qu, qv),
         a(qw, qx, qy, qz),
         a(qA, qB, qC, qD),
         a(qE, qF, qG, qH),
         a(qI, qJ, qK, qL),
         a(qM, qN, qO, qP),
         a(qQ, qR, qS, qT),
         a(qU, qV, qW, qX),
         a(qY, qZ, ra, rb),
         a(rc, rd, re, rf),
         a(rg, rh, ri, rj),
         a(rk, rl, rm, rn),
         a(ro, rp, rq, qf),
         a(rr, rs, rt, ru),
         a(rv, rw, rx, ry),
         a(rz, rA, rB, rC),
         a(rD, rE, rF, rG),
         a(rH, rI, rJ, rK),
         a(rL, rM, rN, qL),
         a(rO, rP, rQ, qj),
         a(rR, rS, rT, qf),
         a(rU, rV, rW, rX),
         a(rY, rZ, sa, sc),
         a(sd, se, sf, sc),
         a(sg, sh, si, sj),
         a(sk, sl, sm, qv),
         a(sn, so, sp, sq),
         a(sr, ss, st, sc),
         a(su, sv, sw, sx),
         a(sy, sz, sA, sB),
         a(sC, sD, sE, sF),
         a(sG, sH, sI, sJ),
         a(sK, sL, sM, sN),
         a(sO, sP, sQ, qn),
         a(sR, sS, sT, sU),
         a(sV, sW, sX, sY),
         a(sZ, ta, tb, tc),
         a(td, te, tf, tg),
         a(th, ti, tj, qP),
         a(tk, tl, tm, tn),
         a(to, tp, tq, tr),
         a(ts, tt, tu, tr),
         a(tv, tw, tA, tB),
         a(tC, tD, tE, tF),
         a(tG, tH, tI, tJ),
         a(tK, tL, tM, rC),
         a(tN, tO, tP, tQ),
         a(tR, tS, tT, tU)
      );
      LinkedHashMap var2 = new LinkedHashMap();

      for (ew var4 : var1) {
         var2.put(normalize(var4.name()), var4);

         for (String var6 : var4.fL()) {
            var2.put(normalize(var6), var4);
         }
      }

      this.commands = Collections.unmodifiableList(new ArrayList<>(var1));
      this.qb = Collections.unmodifiableMap(var2);
   }

   List<ew> fJ() {
      return this.commands;
   }

   ew g(String var1) {
      return var1 == null ? null : this.qb.get(normalize(var1));
   }

   List<String> fK() {
      ArrayList var1 = new ArrayList();

      for (ew var3 : this.commands) {
         var1.add(var3.name());
      }

      return var1;
   }

   private static String normalize(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   private static ew a(String var0, String var1, String var2, String var3, String... var4) {
      return new ew(var0, var1, var2, tV + var0, var3, Arrays.asList(var4));
   }
}
