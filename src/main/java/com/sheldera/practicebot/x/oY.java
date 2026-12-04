/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.pa;
import com.sheldera.practicebot.x.pb;
import com.sheldera.practicebot.x.pc;
import com.sheldera.practicebot.x.pd;
import com.sheldera.practicebot.x.pe;
import com.sheldera.practicebot.x.pf;
import com.sheldera.practicebot.x.pg;
import com.sheldera.practicebot.x.ph;
import com.sheldera.practicebot.x.pi;
import com.sheldera.practicebot.x.pj;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class oY {
    private oY() {
    }

    public static pg a(pb pb2) {
        Objects.requireNonNull(pb2, "context");
        pa pa2 = pb2.Ez();
        double d2 = pa2.En() + pa2.Eo();
        double d3 = d2 - pa2.Ep();
        if (pa2.En() <= 4.0 || d2 <= 6.0 || d3 <= 2.0) {
            return pg.CRITICAL;
        }
        if (pa2.En() <= 8.0 || d2 <= 10.0 || d3 <= 5.0 || pa2.Eu() && !pa2.Ev()) {
            return pg.HIGH;
        }
        if (pa2.En() <= 13.0 || pa2.Es() || pa2.Eu()) {
            return pg.MODERATE;
        }
        return pg.CONTROLLED;
    }

    public static pe b(pb pb2) {
        pg pg2 = oY.a(pb2);
        pa pa2 = pb2.Ez();
        if (pg2 == pg.CRITICAL) {
            return pa2.Ew() ? pe.EMERGENCY_HEAL : pe.ESCAPE;
        }
        if (pg2 == pg.HIGH) {
            boolean bl2 = pa2.Ew() && pa2.cZ() >= 7.0 && !pa2.Er() && !pa2.Eu();
            return bl2 ? pe.HEAL : pe.DEFEND;
        }
        return pe.CONTINUE;
    }

    public static pi c(pb pb2) {
        Objects.requireNonNull(pb2, "context");
        pa pa2 = pb2.Ez();
        if (pa2.Eu()) {
            return pi.EVADE_CART;
        }
        pg pg2 = oY.a(pb2);
        if ((pg2 == pg.CRITICAL || pg2 == pg.HIGH) && pa2.Es()) {
            return pi.CREATE_SPACE;
        }
        double d2 = 3.55 - (double)pb2.aggression() * 0.12;
        double d3 = 7.25 + (double)pb2.skillLevel() * 0.2 - (double)pb2.aggression() * 0.15;
        if (pa2.cZ() < d2) {
            return pi.CREATE_SPACE;
        }
        if (pa2.cZ() > d3) {
            return pi.CLOSE_DISTANCE;
        }
        return pi.HOLD;
    }

    public static boolean a(pO pO2, pb pb2) {
        boolean bl2;
        Objects.requireNonNull(pO2, "technique");
        Objects.requireNonNull(pb2, "context");
        pf pf2 = pb2.Ex();
        pj pj2 = pb2.Ey();
        pa pa2 = pb2.Ez();
        boolean bl3 = bl2 = pa2.Eq() && pf2.EG() >= 1 && pf2.EH() >= 1 && pj2.EP() && pj2.EQ() && pj2.DC() && pj2.Do();
        if (!bl2) {
            return false;
        }
        double d2 = pa2.cZ();
        boolean bl4 = Math.abs(pj2.EU()) <= 3;
        return switch (pO2) {
            default -> throw new MatchException(null, null);
            case pO.PRE_CART -> {
                if (pf2.EL() && pf2.EK() >= 1 && bl4 && oY.e(d2, 3.6, 10.0)) {
                    yield true;
                }
                yield false;
            }
            case pO.PRE_RAIL -> {
                if (pb2.skillLevel() >= 1 && pf2.EL() && pf2.EK() >= 1 && bl4 && oY.e(d2, 3.35, 9.0)) {
                    yield true;
                }
                yield false;
            }
            case pO.INSTA -> {
                if (pb2.skillLevel() >= 2 && pf2.EL() && pf2.EK() >= 1 && bl4 && oY.e(d2, 3.2, 6.75)) {
                    yield true;
                }
                yield false;
            }
            case pO.XBOW -> {
                if (pb2.skillLevel() >= 2 && pf2.EM() && pf2.EN() && bl4 && oY.e(d2, 3.0, 8.5)) {
                    yield true;
                }
                yield false;
            }
            case pO.PEARL_CART -> {
                if (pb2.skillLevel() >= 2 && pf2.EL() && pf2.EK() >= 1 && pf2.EJ() >= 1 && pj2.ET() && oY.e(d2, 4.0, 18.0) && (d2 >= 7.0 || pa2.Es())) {
                    yield true;
                }
                yield false;
            }
            case pO.BLOCK_CART -> {
                if (pb2.skillLevel() >= 1 && pf2.EL() && pf2.EK() >= 1 && pf2.EI() >= 1 && pj2.ER() && oY.e(d2, 2.4, 5.5)) {
                    yield true;
                }
                yield false;
            }
            case pO.LEDGE -> {
                if (pb2.skillLevel() >= 1 && pf2.EL() && pf2.EK() >= 1 && pj2.ES() && oY.e(d2, 2.75, 9.0)) {
                    yield true;
                }
                yield false;
            }
            case pO.CHAIN -> pb2.skillLevel() >= 2 && pf2.EL() && pf2.EG() >= 2 && pf2.EH() >= 2 && pf2.EK() >= 2 && oY.e(d2, 3.0, 8.5) && (pa2.Et() || pb2.aggression() >= 2 && pa2.Es() || pb2.skillLevel() >= 3 && pb2.aggression() >= 2 && oY.e(d2, 4.0, 7.25));
        };
    }

    public static boolean d(pb pb2) {
        Objects.requireNonNull(pb2, "context");
        pf pf2 = pb2.Ex();
        pj pj2 = pb2.Ey();
        pa pa2 = pb2.Ez();
        return pb2.skillLevel() >= 2 && pa2.Eq() && pf2.EG() >= 2 && pf2.EH() >= 2 && pf2.EK() >= 2 && pf2.EL() && pj2.EP() && pj2.EQ() && pj2.DC() && pj2.Do() && oY.e(pa2.cZ(), 2.75, 8.5);
    }

    public static List<pO> e(pb pb2) {
        Objects.requireNonNull(pb2, "context");
        ArrayList<ph> arrayList = new ArrayList<ph>();
        for (pO pO2 : pO.values()) {
            if (!oY.a(pO2, pb2)) continue;
            arrayList.add(new ph(pO2, oY.b(pO2, pb2)));
        }
        arrayList.sort(Comparator.comparingInt(ph::EO).reversed().thenComparingInt(ph2 -> ph2.EC().ordinal()));
        return arrayList.stream().map(ph::EC).toList();
    }

    public static Optional<pO> a(pb pb2, double d2) {
        oY.a(d2, "normalizedRoll");
        ArrayList<ph> arrayList = new ArrayList<ph>();
        for (Object object : pO.values()) {
            if (!oY.a(object, pb2)) continue;
            arrayList.add(new ph((pO)((Object)object), oY.b(object, pb2)));
        }
        arrayList.sort(Comparator.comparingInt(ph::EO).reversed().thenComparingInt(ph2 -> ph2.EC().ordinal()));
        if (arrayList.isEmpty()) {
            return Optional.empty();
        }
        int n2 = arrayList.stream().mapToInt(ph::EO).sum();
        double d3 = d2 * (double)n2;
        for (ph ph3 : arrayList) {
            if (!((d3 -= (double)ph3.EO()) < 0.0)) continue;
            return Optional.of(ph3.EC());
        }
        return Optional.of(((ph)arrayList.get(arrayList.size() - 1)).EC());
    }

    public static pc b(pb pb2, double d2) {
        Objects.requireNonNull(pb2, "context");
        oY.a(d2, "normalizedRoll");
        pg pg2 = oY.a(pb2);
        pe pe2 = oY.b(pb2);
        pi pi2 = oY.c(pb2);
        if (pb2.Ez().Eu()) {
            return oY.a(pd.EVADE_CART, pg2, pe2, pi2);
        }
        if (pe2 == pe.EMERGENCY_HEAL || pe2 == pe.HEAL) {
            return oY.a(pd.HEAL, pg2, pe2, pi2);
        }
        if (pe2 == pe.ESCAPE) {
            return oY.a(pd.ESCAPE, pg2, pe2, pi2);
        }
        if (!pb2.Ez().Eq()) {
            return oY.a(pd.REACQUIRE_TARGET, pg2, pe2, pi2);
        }
        if (pe2 == pe.DEFEND) {
            return oY.a(pd.DEFEND, pg2, pe2, pi2);
        }
        Optional<pO> optional = oY.a(pb2, d2);
        if (optional.isPresent()) {
            return new pc(pd.EXECUTE_TECHNIQUE, optional.get(), pg2, pe2, pi2);
        }
        pd pd2 = switch (pi2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> pd.CREATE_SPACE;
            case 2 -> pd.CLOSE_DISTANCE;
            case 3 -> pd.EVADE_CART;
            case 0 -> pd.HOLD;
        };
        return oY.a(pd2, pg2, pe2, pi2);
    }

    private static int b(pO pO2, pb pb2) {
        pa pa2 = pb2.Ez();
        int n2 = pb2.skillLevel();
        int n3 = pb2.aggression();
        return switch (pO2) {
            default -> throw new MatchException(null, null);
            case pO.PRE_CART -> 34 + (3 - n2) * 5;
            case pO.PRE_RAIL -> 36 + n2 * 5;
            case pO.INSTA -> 42 + n2 * 9 + n3 * 4;
            case pO.XBOW -> 38 + n2 * 7 + (pa2.Es() ? 10 : 0);
            case pO.PEARL_CART -> 25 + n2 * 7 + (pa2.cZ() >= 9.0 ? 42 : 0) + (pa2.Es() ? 18 : 0);
            case pO.BLOCK_CART -> 30 + n2 * 6 + (pa2.Es() ? 42 : 0) + (pa2.cZ() < 3.6 ? 14 : 0);
            case pO.LEDGE -> 78 + n2 * 6;
            case pO.CHAIN -> 34 + n2 * 8 + n3 * 7 + (pa2.Et() ? 48 : 0);
        };
    }

    private static pc a(pd pd2, pg pg2, pe pe2, pi pi2) {
        return new pc(pd2, null, pg2, pe2, pi2);
    }

    private static boolean e(double d2, double d3, double d4) {
        return d2 >= d3 && d2 <= d4;
    }

    static int cx(int n2) {
        return Math.max(0, Math.min(3, n2));
    }

    private static void a(double d2, String string) {
        if (!Double.isFinite(d2) || d2 < 0.0 || d2 > 1.0) {
            throw new IllegalArgumentException(string + " must be in [0, 1]");
        }
    }

    static void b(double d2, String string) {
        if (!Double.isFinite(d2) || d2 < 0.0) {
            throw new IllegalArgumentException(string + " must be finite and non-negative");
        }
    }
}

