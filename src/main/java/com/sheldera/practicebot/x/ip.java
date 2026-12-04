/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.im;
import com.sheldera.practicebot.x.io;
import com.sheldera.practicebot.x.lp;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.bukkit.inventory.ItemStack;

public class ip {
    String bnr;
    int bns;
    double cost = -1.0;
    int delay;
    int experienceCost = -1;
    int bnt;
    int bnu = -1;
    im bnv;
    List<ItemStack> bnw = new ArrayList<ItemStack>();
    int aPp = -1;
    boolean bnx;
    boolean op;
    List<String> bny = new ArrayList<String>();
    boolean bnz;

    public ip(String string, im im2) {
        this.bnr = string;
        this.bnv = im2;
    }

    public ip aL(String string) {
        this.bny.add(string);
        return this;
    }

    public ip j(List<String> list) {
        this.bny.addAll(list);
        return this;
    }

    public io X(int n2) {
        return new io(n2, this.bnr, this.bnv, this.bnz, this.op, this.bns, this.bny, this.aPp, this.bnu, this.delay, this.bnt, this.cost, this.experienceCost, this.bnw, this.bnx);
    }

    public ip aM(String string) {
        this.bnr = string;
        return this;
    }

    public ip a(Duration duration) {
        return this.Y(lp.a(TimeUnit.SECONDS, duration));
    }

    public ip Y(int n2) {
        this.bns = n2;
        return this;
    }

    public ip r(double d2) {
        this.cost = d2;
        return this;
    }

    public ip b(Duration duration) {
        this.delay = SpigotUtil.toTicks(duration);
        return this;
    }

    public ip Z(int n2) {
        this.experienceCost = n2;
        return this;
    }

    public ip c(Duration duration) {
        return this.aA(lp.a(TimeUnit.SECONDS, duration));
    }

    public ip aA(int n2) {
        this.bnt = n2;
        return this;
    }

    public ip aB(int n2) {
        this.bnu = n2;
        return this;
    }

    public ip k(List<ItemStack> list) {
        this.bnw = list;
        return this;
    }

    public ip aC(int n2) {
        this.aPp = n2;
        return this;
    }

    public ip ai(boolean bl2) {
        this.bnx = bl2;
        return this;
    }

    public ip aj(boolean bl2) {
        this.op = bl2;
        return this;
    }

    public ip ak(boolean bl2) {
        this.bnz = bl2;
        return this;
    }
}

