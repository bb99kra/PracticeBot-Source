/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.uI;
import org.bukkit.inventory.ItemStack;

public final class uO {
    private final String dsA;
    private final String dsB;
    private final String dsC;
    private final String dsD;
    private final String dsE;
    private final String dsF;
    private final String dsG;
    private final String dsH;
    private final String dsI;
    private final int dsJ;
    private final boolean dsK;
    private final boolean dsL;
    private final ItemStack dsM;
    private final uI dsN;
    private final uI dsO;
    private final uI dsP;
    private final uI dsQ;

    public uO(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n2, ItemStack itemStack, uI uI2, uI uI3, uI uI4, uI uI5) {
        this(string, string2, string3, string4, string5, string6, string7, string8, string9, n2, true, true, itemStack, uI2, uI3, uI4, uI5);
    }

    public uO(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, int n2, boolean bl2, boolean bl3, ItemStack itemStack, uI uI2, uI uI3, uI uI4, uI uI5) {
        this.dsA = string;
        this.dsB = string2;
        this.dsC = string3;
        this.dsD = string4;
        this.dsE = string5;
        this.dsF = string6;
        this.dsG = string7;
        this.dsH = string8;
        this.dsI = string9;
        this.dsJ = n2;
        this.dsK = bl2;
        this.dsL = bl3;
        this.dsM = itemStack != null ? itemStack.clone() : null;
        this.dsN = uI2 != null ? new uI(uI2) : uI.OU();
        this.dsO = uI3 != null ? new uI(uI3) : uI.OU();
        this.dsP = uI4 != null ? new uI(uI4) : uI.OU();
        this.dsQ = uI5 != null ? new uI(uI5) : uI.OU();
    }

    public uO(uO uO2) {
        this(uO2.dsA, uO2.dsB, uO2.dsC, uO2.dsD, uO2.dsE, uO2.dsF, uO2.dsG, uO2.dsH, uO2.dsI, uO2.dsJ, uO2.dsK, uO2.dsL, uO2.dsM, uO2.dsN, uO2.dsO, uO2.dsP, uO2.dsQ);
    }

    public String vY() {
        return this.dsB;
    }

    public String vZ() {
        return this.dsA;
    }

    public String wa() {
        return this.dsB;
    }

    public String wb() {
        return this.dsE;
    }

    public String wc() {
        return this.dsF;
    }

    public String wd() {
        return this.dsG;
    }

    public String we() {
        return this.dsH;
    }

    public String wf() {
        return this.dsC;
    }

    public String wg() {
        return this.dsD;
    }

    public String wi() {
        return this.dsI;
    }

    public int wj() {
        return this.dsJ;
    }

    public boolean uk() {
        return this.dsK;
    }

    public boolean ul() {
        return this.dsL;
    }

    public ItemStack wl() {
        return this.dsM != null ? this.dsM.clone() : null;
    }

    public uI PS() {
        return new uI(this.dsN);
    }

    public uI PT() {
        return new uI(this.dsO);
    }

    public uI PU() {
        return new uI(this.dsP);
    }

    public uI PV() {
        return new uI(this.dsQ);
    }
}

