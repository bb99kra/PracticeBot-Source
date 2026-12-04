/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qB;
import com.sheldera.practicebot.x.qC;
import com.sheldera.practicebot.x.qE;
import com.sheldera.practicebot.x.wc;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class qD
extends Record {
    final String cJW;
    final String cJX;
    final String cJY;
    final qE cJZ;
    final Object cKa;
    private final double cKb;
    private final double cKc;
    final qC cKd;

    qD(String string, String string2, String string3, qE qE2, Object object, double d2, double d3, qC qC2) {
        this.cJW = string;
        this.cJX = string2;
        this.cJY = string3;
        this.cJZ = qE2;
        this.cKa = object;
        this.cKb = d2;
        this.cKc = d3;
        this.cKd = qC2;
    }

    Object parse(String string) {
        String string2 = string == null ? "" : string.trim();
        return switch (this.cJZ.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if (!string2.equalsIgnoreCase("true") && !string2.equalsIgnoreCase("false")) {
                    throw new IllegalArgumentException("expected true or false");
                }
                Boolean var3_3 = Boolean.parseBoolean(string2);
                yield var3_3;
            }
            case 1 -> {
                int var4_7;
                try {
                    var4_7 = Integer.parseInt(string2);
                }
                catch (NumberFormatException var5_10) {
                    throw new IllegalArgumentException("expected a whole number from " + (int)this.cKb + " to " + (int)this.cKc);
                }
                if ((double)var4_7 < this.cKb || (double)var4_7 > this.cKc) {
                    throw new IllegalArgumentException("expected " + (int)this.cKb + " to " + (int)this.cKc);
                }
                Integer var3_4 = var4_7;
                yield var3_4;
            }
            case 2 -> {
                double var4_8;
                try {
                    var4_8 = Double.parseDouble(string2);
                }
                catch (NumberFormatException var6_11) {
                    throw new IllegalArgumentException("expected a number from " + this.cKb + " to " + this.cKc);
                }
                if (!Double.isFinite(var4_8) || var4_8 < this.cKb || var4_8 > this.cKc) {
                    throw new IllegalArgumentException("expected " + this.cKb + " to " + this.cKc);
                }
                Double var3_5 = var4_8;
                yield var3_5;
            }
            case 3 -> {
                String var4_9 = string2.equalsIgnoreCase("none") || string2.equalsIgnoreCase("empty") ? "" : string2.replace("{space}", " ");
                var4_9 = wc.K(var4_9).replace("\n", "").replace("\r", "");
                if (var4_9.length() > (int)this.cKc) {
                    throw new IllegalArgumentException("maximum length is " + (int)this.cKc + " characters");
                }
                String var3_6 = var4_9;
                yield var3_6;
            }
        };
    }

    String Hg() {
        return switch (this.cJZ.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> "true / false";
            case 1 -> (int)this.cKb + ".." + (int)this.cKc;
            case 2 -> qB.ay(this.cKb) + ".." + qB.ay(this.cKc);
            case 3 -> "max " + (int)this.cKc + " chars";
        };
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qD.class, "category;path;description;type;defaultValue;minimum;maximum;impact", "cJW", "cJX", "cJY", "cJZ", "cKa", "cKb", "cKc", "cKd"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qD.class, "category;path;description;type;defaultValue;minimum;maximum;impact", "cJW", "cJX", "cJY", "cJZ", "cKa", "cKb", "cKc", "cKd"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qD.class, "category;path;description;type;defaultValue;minimum;maximum;impact", "cJW", "cJX", "cJY", "cJZ", "cKa", "cKb", "cKc", "cKd"}, this, object);
    }

    public String Hh() {
        return this.cJW;
    }

    public String Hi() {
        return this.cJX;
    }

    public String fM() {
        return this.cJY;
    }

    public qE Hj() {
        return this.cJZ;
    }

    public Object defaultValue() {
        return this.cKa;
    }

    public double Hk() {
        return this.cKb;
    }

    public double Hl() {
        return this.cKc;
    }

    public qC Hm() {
        return this.cKd;
    }
}

