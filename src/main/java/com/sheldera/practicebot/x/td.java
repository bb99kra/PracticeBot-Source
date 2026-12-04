/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemFlag
 */
package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;

public final class td {
    private Material aBB;
    private String name;
    private List<String> dil;
    private Integer div;
    private Boolean diw;
    private Integer dix;
    private List<ItemFlag> dit;

    public td ME() {
        td td2 = new td();
        td2.aBB = this.aBB;
        td2.name = this.name;
        td2.dil = this.dil == null ? null : new ArrayList<String>(this.dil);
        td2.div = this.div;
        td2.diw = this.diw;
        td2.dix = this.dix;
        td2.dit = this.dit == null ? null : new ArrayList<ItemFlag>(this.dit);
        return td2;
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

    public Integer MF() {
        return this.div;
    }

    public Boolean MG() {
        return this.diw;
    }

    public Integer MH() {
        return this.dix;
    }

    public List<ItemFlag> MA() {
        return this.dit;
    }

    public void ad(Material material) {
        this.aBB = material;
    }

    public void s0(String string) {
        this.name = string;
    }

    public void n(List<String> list) {
        this.dil = list == null ? null : new ArrayList<String>(list);
    }

    public void c(Integer n2) {
        this.div = n2 == null ? null : Integer.valueOf(Math.max(1, Math.min(64, n2)));
    }

    public void e(Boolean bl2) {
        this.diw = bl2;
    }

    public void d(Integer n2) {
        this.dix = n2;
    }

    public void o(List<ItemFlag> list) {
        this.dit = list == null ? null : new ArrayList<ItemFlag>(list);
    }
}

