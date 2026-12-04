/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemFlag
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.td;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;

public class tc {
    private final String dij;
    private int dik;
    private Material aBB;
    private String name;
    private List<String> dil;
    private int dim;
    private boolean din;
    private String dio;
    private String tY;
    private String dip;
    private float diq;
    private float dir;
    private int dis;
    private List<ItemFlag> dit;
    private Map<String, String> diu;
    private Map<String, td> deA;

    public tc(String string) {
        this.dij = string;
        this.dik = 0;
        this.aBB = Material.STONE;
        this.name = "&fItem";
        this.dil = new ArrayList<String>();
        this.dim = 1;
        this.din = false;
        this.dio = "none";
        this.tY = null;
        this.dip = null;
        this.diq = 0.8f;
        this.dir = 1.1f;
        this.dis = -1;
        this.dit = new ArrayList<ItemFlag>();
        this.diu = new HashMap<String, String>();
        this.deA = new LinkedHashMap<String, td>();
    }

    public tc Mo() {
        tc tc2 = new tc(this.dij);
        tc2.dik = this.dik;
        tc2.aBB = this.aBB;
        tc2.name = this.name;
        tc2.dil = new ArrayList<String>(this.dil);
        tc2.dim = this.dim;
        tc2.din = this.din;
        tc2.dio = this.dio;
        tc2.tY = this.tY;
        tc2.dip = this.dip;
        tc2.diq = this.diq;
        tc2.dir = this.dir;
        tc2.dis = this.dis;
        tc2.dit = new ArrayList<ItemFlag>(this.dit);
        tc2.diu = new HashMap<String, String>(this.diu);
        for (Map.Entry<String, td> entry : this.deA.entrySet()) {
            tc2.deA.put(entry.getKey(), entry.getValue().ME());
        }
        return tc2;
    }

    public tc et(String string) {
        tc tc2 = this.Mo();
        if (string == null) {
            return tc2;
        }
        td td2 = this.deA.get(tc.ev(string));
        if (td2 == null) {
            return tc2;
        }
        if (td2.Mq() != null) {
            tc2.ad(td2.Mq());
        }
        if (td2.jx() != null) {
            tc2.s0(td2.jx());
        }
        if (td2.Mr() != null) {
            tc2.n(td2.Mr());
        }
        if (td2.MF() != null) {
            tc2.de(td2.MF());
        }
        if (td2.MG() != null) {
            tc2.Y(td2.MG());
        }
        if (td2.MH() != null) {
            tc2.df(td2.MH());
        }
        if (td2.MA() != null) {
            tc2.o(td2.MA());
        }
        return tc2;
    }

    public td eu(String string) {
        return string == null ? null : this.deA.get(tc.ev(string));
    }

    public void b(String string, td td2) {
        if (string == null || string.isBlank() || td2 == null) {
            return;
        }
        this.deA.put(tc.ev(string), td2);
    }

    private static String ev(String string) {
        return string.trim().toLowerCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
    }

    public String getKey() {
        return this.dij;
    }

    public int Mp() {
        return this.dik;
    }

    public Material Mq() {
        return this.aBB;
    }

    public String jx() {
        return this.name;
    }

    public List<String> Mr() {
        return this.dil;
    }

    public int Ms() {
        return this.dim;
    }

    public boolean Mt() {
        return this.din;
    }

    public String Mu() {
        return this.dio;
    }

    public String Mv() {
        return this.tY;
    }

    public String Mw() {
        return this.dip;
    }

    public float Mx() {
        return this.diq;
    }

    public float My() {
        return this.dir;
    }

    public int Mz() {
        return this.dis;
    }

    public List<ItemFlag> MA() {
        return this.dit;
    }

    public Map<String, String> MB() {
        return this.diu;
    }

    public Map<String, td> MC() {
        return Collections.unmodifiableMap(this.deA);
    }

    public void dd(int n2) {
        this.dik = n2;
    }

    public void ad(Material material) {
        this.aBB = material;
    }

    public void s0(String string) {
        this.name = string;
    }

    public void n(List<String> arrayList) {
        this.dil = arrayList != null ? arrayList : new ArrayList();
    }

    public void de(int n2) {
        this.dim = Math.max(1, Math.min(64, n2));
    }

    public void Y(boolean bl2) {
        this.din = bl2;
    }

    public void ew(String string) {
        this.dio = string != null ? string : "none";
    }

    public void aO(String string) {
        this.tY = string;
    }

    public void ex(String string) {
        this.dip = string;
    }

    public void t(float f2) {
        this.diq = Math.max(0.0f, Math.min(4.0f, f2));
    }

    public void u(float f2) {
        this.dir = Math.max(0.5f, Math.min(2.0f, f2));
    }

    public void df(int n2) {
        this.dis = n2;
    }

    public void o(List<ItemFlag> arrayList) {
        this.dit = arrayList != null ? arrayList : new ArrayList();
    }

    public void g(Map<String, String> hashMap) {
        this.diu = hashMap != null ? hashMap : new HashMap();
    }

    public void h(Map<String, td> map) {
        this.deA = new LinkedHashMap<String, td>();
        if (map == null) {
            return;
        }
        for (Map.Entry<String, td> entry : map.entrySet()) {
            this.b(entry.getKey(), entry.getValue());
        }
    }

    public void ey(String string) {
        this.dil.add(string);
    }

    public void dg(int n2) {
        if (n2 >= 0 && n2 < this.dil.size()) {
            this.dil.remove(n2);
        }
    }

    public void MD() {
        this.dil.clear();
    }

    public void a(ItemFlag itemFlag) {
        if (!this.dit.contains(itemFlag)) {
            this.dit.add(itemFlag);
        }
    }

    public void b(ItemFlag itemFlag) {
        this.dit.remove(itemFlag);
    }

    public String toString() {
        return "GuiItem{key='" + this.dij + "', slot=" + this.dik + ", material=" + String.valueOf(this.aBB) + ", name='" + this.name + "', action='" + this.dio + "'}";
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        tc tc2 = (tc)object;
        return Objects.equals(this.dij, tc2.dij);
    }

    public int hashCode() {
        return Objects.hash(this.dij);
    }
}

