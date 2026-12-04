/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rD;
import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.ry;
import com.sheldera.practicebot.x.rz;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.ud;
import java.util.Random;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class rE {
    static final double cQC = 4.5;
    static final double cQD = 4.5;
    static final double cQE = 3.0;
    static final int cQF = 3;
    static final long cQG = 125L;
    static final long cQH = 300L;
    static final double cQI = 3.0;
    static final long cQJ = 500L;
    static final double cQK = 0.45;
    static final double cQL = 12.0;
    static final double cQM = 13.0;
    private final rl cQN;
    private final PracticeBotPlugin cQO;
    private final Random cQP;
    private final rD cQQ;
    private final ry cQR;
    private final rz cQS;

    public rE(rl rl2) {
        this.cQN = rl2;
        this.cQO = rl2.Ia();
        this.cQP = rl2.Ib();
        this.cQQ = new rD(this);
        this.cQR = new ry(this);
        this.cQS = new rz(this);
    }

    rl HZ() {
        return this.cQN;
    }

    PracticeBotPlugin Ia() {
        return this.cQO;
    }

    Random Ib() {
        return this.cQP;
    }

    EnderCrystal ak(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQQ.ak(player, player2, qQ2, sR2, l2);
    }

    public int c(Location location, int n2, int n3) {
        return this.cQQ.c(location, n2, n3);
    }

    public int b(Location location, int n2, int n3, int n4) {
        return this.cQQ.b(location, n2, n3, n4);
    }

    public int e(Location location, double d2) {
        return this.cQQ.e(location, d2);
    }

    public int a(Location location, double d2, sR sR2, qQ qQ2, long l2) {
        return this.cQQ.a(location, d2, sR2, qQ2, l2);
    }

    public int b(Player player, double d2) {
        return this.cQQ.b(player, d2);
    }

    public EnderCrystal b(Player player, qQ qQ2) {
        return this.cQQ.b(player, qQ2);
    }

    public boolean a(ud ud2, Player player, qQ qQ2, sR sR2, long l2) {
        return this.cQR.a(ud2, player, qQ2, sR2, l2);
    }

    public boolean y1(Player player) {
        return this.cQS.y1(player);
    }

    public boolean aa(Player player, Player player2) {
        return this.cQS.aa(player, player2);
    }

    public long a(qQ qQ2, boolean bl2) {
        return this.cQS.a(qQ2, bl2);
    }

    public long b(qQ qQ2, boolean bl2) {
        return this.cQS.b(qQ2, bl2);
    }

    public long e(qQ qQ2, sR sR2) {
        return this.cQS.e(qQ2, sR2);
    }

    public long f(qQ qQ2, sR sR2) {
        return this.cQS.f(qQ2, sR2);
    }

    public void c(qQ qQ2, sR sR2) {
        this.cQS.c(qQ2, sR2);
    }

    public void d(qQ qQ2, sR sR2) {
        this.cQS.d(qQ2, sR2);
    }

    public boolean a(qQ qQ2, sR sR2, long l2, String string, boolean bl2) {
        return this.cQS.a(qQ2, sR2, l2, string, bl2);
    }

    public void s(sR sR2) {
        this.cQS.s(sR2);
    }

    public boolean a(Entity entity, sR sR2, qQ qQ2, long l2) {
        return this.cQQ.a(entity, sR2, qQ2, l2);
    }

    public boolean b(Player player, Player player2, qQ qQ2, sR sR2, EnderCrystal enderCrystal, long l2) {
        return this.cQQ.b(player, player2, qQ2, sR2, enderCrystal, l2);
    }

    public int a(Location location, double d2, Player player, Player player2, sR sR2, qQ qQ2, long l2) {
        return this.cQQ.a(location, d2, player, player2, sR2, qQ2, l2);
    }

    public boolean a(Player player, Player player2, sR sR2, qQ qQ2, long l2) {
        return this.cQQ.a(player, player2, sR2, qQ2, l2);
    }

    public boolean j(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQQ.j(player, player2, qQ2, sR2, l2);
    }

    public EnderCrystal y0(Player player) {
        return this.cQQ.y0(player);
    }

    public boolean a(ud ud2, Player player, Player player2, EnderCrystal enderCrystal, qQ qQ2, sR sR2, long l2) {
        return this.cQR.a(ud2, player, player2, enderCrystal, qQ2, sR2, l2);
    }

    public boolean k(Player player, Block block) {
        return this.cQS.k(player, block);
    }

    public boolean ab(Block block) {
        return this.cQS.ab(block);
    }

    public boolean ac(Block block) {
        return this.cQS.ac(block);
    }

    public rF h(Player player, Player player2, Block block) {
        return this.cQS.h(player, player2, block);
    }

    public boolean b(Player player, Location location, Block block) {
        return this.cQS.b(player, location, block);
    }

    public boolean j(Player player, Block block) {
        return this.cQS.j(player, block);
    }

    public boolean e(Player player, Location location) {
        return this.cQS.e(player, location);
    }

    public boolean l(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQR.l(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean m(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQR.m(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean v(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQR.v(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean a(ud ud2, Player player, EnderCrystal enderCrystal, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQR.a(ud2, player, enderCrystal, player2, qQ2, sR2, l2);
    }

    public boolean o(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQR.o(ud2, player, player2, qQ2, sR2, l2);
    }

    public void f(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        this.cQS.f(player, player2, qQ2, sR2, l2);
    }

    public boolean x(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.x(player, player2, qQ2, sR2, l2);
    }

    public boolean g(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.g(player, player2, qQ2, sR2, l2);
    }

    public boolean y(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.y(player, player2, qQ2, sR2, l2);
    }

    public boolean z(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.z(player, player2, qQ2, sR2, l2);
    }

    public boolean h(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.h(player, player2, qQ2, sR2, l2);
    }

    public boolean a(Player player, Player player2, qQ qQ2, EnderCrystal enderCrystal, sR sR2, long l2) {
        return this.cQS.a(player, player2, qQ2, enderCrystal, sR2, l2);
    }

    public boolean i(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.i(player, player2, qQ2, sR2, l2);
    }

    public boolean ao(double d2) {
        return this.cQS.ao(d2);
    }

    public boolean aa(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.aa(player, player2, qQ2, sR2, l2);
    }

    public boolean ab(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.ab(player, player2, qQ2, sR2, l2);
    }

    public boolean ac(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.ac(player, player2, qQ2, sR2, l2);
    }

    public sc n(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.n(ud2, player, player2, qQ2, sR2, l2);
    }

    public sc k(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.k(player, player2, qQ2, sR2, l2);
    }

    public boolean m(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.m(player, player2, qQ2, sR2, l2);
    }

    public boolean n(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.n(player, player2, qQ2, sR2, l2);
    }

    public boolean o(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.o(player, player2, qQ2, sR2, l2);
    }

    public boolean q(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.q(player, player2, qQ2, sR2, l2);
    }

    public boolean r(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.r(player, player2, qQ2, sR2, l2);
    }

    public boolean p(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQS.p(player, player2, qQ2, sR2, l2);
    }

    public boolean e(Player player, Player player2, sR sR2, long l2, boolean bl2) {
        return this.cQS.e(player, player2, sR2, l2, bl2);
    }
}

