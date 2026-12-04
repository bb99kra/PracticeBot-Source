/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sS;
import com.sheldera.practicebot.x.sg;
import com.sheldera.practicebot.x.sh;
import com.sheldera.practicebot.x.sk;
import com.sheldera.practicebot.x.sl;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class so {
    static final double cWa = 4.5;
    static final double cWb = 1.55;
    static final double cWc = 2.55;
    static final double cWd = 2.1;
    static final double cWe = 1.15;
    static final long cWf = 900L;
    static final double cWg = 0.55;
    static final double cWh = 1.35;
    static final long cWi = 700L;
    static final long cWj = 50L;
    static final double cWk = 0.215;
    static final double cWl = 0.18;
    static final double cWm = 0.215;
    static final double cWn = 0.45;
    static final double cWo = 1.15;
    static final double cWp = 0.34;
    static final long cWq = 650L;
    static final long cWr = 1200L;
    static final int cWs = 20;
    static final double cWt = 0.45;
    static final long cWu = 600L;
    static final double cWv = 12.0;
    static final double cWw = 4.0;
    static final double cWx = 10.0;
    static final long cWy = 600L;
    private final rl cWz;
    private final PracticeBotPlugin cWA;
    private final sh cWB;
    private final sg cWC;
    private final sk cWD;
    private final sl cWE;

    public so(rl rl2) {
        this.cWz = rl2;
        this.cWA = rl2.Ia();
        this.cWE = new sl(rl2);
        this.cWB = new sh(this);
        this.cWC = new sg(this);
        this.cWD = new sk(this);
    }

    rl HZ() {
        return this.cWz;
    }

    PracticeBotPlugin Ia() {
        return this.cWA;
    }

    sl KT() {
        return this.cWE;
    }

    void a(ud ud2, sR sR2, sS sS2, long l2) {
        boolean bl2;
        if (ud2 == null || sR2 == null || sS2 == null) {
            return;
        }
        ub ub2 = ud2.ah(ub.class);
        boolean bl3 = bl2 = sR2.dcR == sS.NATIVE_PATH || sR2.dcM != null || ud2.NX().isNavigating() || ub2 != null && ub2.getFollowing() != null;
        if (bl2) {
            Vector vector = ud2.nv() && ud2.jw() != null ? ud2.jw().getVelocity().clone() : null;
            this.cWz.an(ud2);
            ud2.NX().cancelNavigation();
            if (vector != null && ud2.nv() && ud2.jw() != null) {
                ud2.jw().setVelocity(vector);
            }
        }
        sR2.dcM = null;
        sR2.dcN = null;
        sR2.dcP = l2;
        if (sR2.dcR != sS2) {
            sR2.dcR = sS2;
            sR2.dcS = l2;
        }
    }

    void aa(sR sR2, long l2) {
        if (sR2 == null) {
            return;
        }
        if (sR2.dcR != sS.NATIVE_PATH) {
            sR2.dcR = sS.NATIVE_PATH;
            sR2.dcS = l2;
        }
    }

    public Block a(Player player, Vector vector, World world, double d2) {
        return this.cWB.a(player, vector, world, d2);
    }

    public boolean l(Player player, Block block) {
        return this.cWB.l(player, block);
    }

    public boolean a(Player player, Vector vector, World world) {
        return this.cWB.a(player, vector, world);
    }

    public boolean ad(Player player, Player player2) {
        return this.cWB.ad(player, player2);
    }

    public boolean am(Player player, Player player2) {
        return this.cWB.am(player, player2);
    }

    public boolean b(Player player, Vector vector, World world) {
        return this.cWB.b(player, vector, world);
    }

    public Vector f(Player player, Player player2, sR sR2) {
        return this.cWD.f(player, player2, sR2);
    }

    public Location e(Player player, Player player2, sR sR2) {
        return this.cWD.e(player, player2, sR2);
    }

    public Vector b(Location location, Location location2, Vector vector) {
        return this.cWD.b(location, location2, vector);
    }

    public boolean a(ud ud2, Player player, Player player2, sR sR2, Location location, double d2) {
        return this.cWD.a(ud2, player, player2, sR2, location, d2);
    }

    public Vector a(Location location, Location location2, sR sR2) {
        return this.cWD.a(location, location2, sR2);
    }

    public boolean a(Player player, Vector vector, double d2) {
        return this.cWC.a(player, vector, d2);
    }

    public Vector g(Player player, Vector vector) {
        return this.cWC.a(player, vector, null);
    }

    Vector a(Player player, Vector vector, sR sR2) {
        return this.cWC.a(player, vector, sR2);
    }

    public Location ae(Block block) {
        return this.cWB.ae(block);
    }

    public Location b(Player player, Block block, Vector vector) {
        return this.cWB.b(player, block, vector);
    }

    public Block a(Player player, Player player2, Vector vector, World world) {
        return this.cWB.a(player, player2, vector, world);
    }

    public Vector a(Player player, Block block, Vector vector) {
        return this.cWB.a(player, block, vector);
    }

    public Vector a(Player player, Vector vector) {
        return this.cWB.a(player, vector);
    }

    public boolean a(Block block, sR sR2, long l2) {
        return this.cWB.a(block, sR2, l2);
    }

    public boolean c(Player player, Block block, Vector vector) {
        return this.cWB.c(player, block, vector);
    }

    public void ac(sR sR2) {
        this.cWB.ac(sR2);
    }

    public void s(sR sR2, long l2) {
        this.cWB.s(sR2, l2);
    }

    public void f(Player player, sR sR2, long l2) {
        this.cWB.f(player, sR2, l2);
    }

    public void j(Player player, sR sR2) {
        this.cWB.j(player, sR2);
    }

    public boolean e(Player player, sR sR2, long l2) {
        return this.cWB.e(player, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Block block, Vector vector, sR sR2, long l2) {
        return this.cWB.a(ud2, player, block, vector, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Player player2, Vector vector, sR sR2, long l2) {
        return this.cWC.a(ud2, player, player2, vector, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Player player2, Location location, sR sR2, long l2) {
        return this.cWC.a(ud2, player, player2, location, sR2, l2);
    }

    public boolean c(Player player, Vector vector) {
        return this.cWC.c(player, vector);
    }

    public boolean b(Player player, Vector vector) {
        return this.cWB.b(player, vector);
    }

    public boolean d(Player player, Vector vector) {
        return this.cWC.d(player, vector);
    }

    public boolean a(Player player, Player player2, sR sR2, double d2) {
        return this.cWC.a(player, player2, sR2, d2);
    }

    public boolean q(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cWD.q(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean r(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cWD.r(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean b(Player player, Player player2, Vector vector) {
        return this.cWD.b(player, player2, vector);
    }

    public boolean S(Player player) {
        return this.cWC.S(player);
    }

    public boolean B(Player player) {
        return this.cWC.B(player);
    }

    public boolean b(Player player, Player player2, double d2) {
        return this.cWC.b(player, player2, d2);
    }

    public Block c(Player player, Vector vector, World world) {
        return this.cWB.c(player, vector, world);
    }
}

