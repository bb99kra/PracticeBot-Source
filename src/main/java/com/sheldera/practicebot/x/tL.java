/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Particle
 *  org.bukkit.Registry
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.block.Block
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Damageable
 *  org.bukkit.entity.EnderPearl
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.ThrownPotion
 *  org.bukkit.entity.WindCharge
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.Damageable
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.PotionMeta
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.pZ;
import com.sheldera.practicebot.x.qd;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.qk;
import com.sheldera.practicebot.x.tM;
import com.sheldera.practicebot.x.tN;
import com.sheldera.practicebot.x.tO;
import com.sheldera.practicebot.x.tP;
import com.sheldera.practicebot.x.tQ;
import com.sheldera.practicebot.x.tR;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.um;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.entity.WindCharge;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public class tL {
    private static final double dlx = 2.95;
    private static final double dly = 3.05;
    private static final double dlz = 8.0;
    private static final double dlA = 28.0;
    private static final double dlB = 3.6;
    private static final double dlC = 12.0;
    private static final double dlD = 1.35;
    private static final double dlE = 9.0;
    private static final long dlF = 1450L;
    private static final long dlG = 500L;
    private static final int dlH = 10;
    private static final long dlI = 4200L;
    private static final long dlJ = 780L;
    private static final long dlK = 520L;
    private static final long dlL = 900L;
    private static final long dlM = 850L;
    private static final long dlN = 1400L;
    private static final long dlO = 900L;
    private static final long dlP = 250L;
    private static final long dlQ = 5000L;
    private static final long dlR = 1600L;
    private static final double dlS = 0.4;
    private static final double dlT = 4.0;
    private static final int dlU = 20;
    private static final double dlV = 5.5;
    private static final double dlW = 7.0;
    private static final double dlX = 8.0;
    private static final int dlY = 28;
    private static final int dlZ = 18;
    private static final float dma = 0.4f;
    private static final long dmb = 50L;
    private static final double dmc = 3.0;
    private static final int dmd = 0;
    private static final int dme = 1;
    private static final int dmf = 2;
    private static final int dmg = 3;
    private static final int dmh = 1;
    private static final int dmi = 2;
    private static final int dmj = 3;
    private static final long dmk = 3200L;
    private static final long dml = 550L;
    private static final double dmm = 2.35;
    private static final double dmn = 1.25;
    private static final double dmo = 0.72;
    private static final int dmp = 38;
    private static final int dmq = 0;
    private static final int dmr = 1;
    private static final int dms = 2;
    private static final int dmt = 3;
    private static final int dmu = 4;
    private static final int dmv = 5;
    private static final int dmw = 6;
    private static final int dmx = 0;
    private static final int dmy = 1;
    private static final int dmz = 2;
    private static final int dmA = 1;
    private static final int dmB = 2;
    private static final int dmC = 3;
    private static final double dmD = 6.0;
    private static final double dmE = 17.5;
    private static final double dmF = 15.0;
    private static final double dmG = 20.0;
    private static final long dmH = 16000L;
    private static final double dmI = 1.2;
    private static final long dmJ = 2800L;
    private static final long dmK = 6200L;
    private static final long dmL = 5500L;
    private static final double dmM = 20.0;
    private static final double dmN = 0.5;
    private static final double dmO = 0.55;
    private static final int dmP = 10;
    private static final int dmQ = 16;
    private static final int dmR = 24;
    private static final int dmS = 4;
    private static final double dmT = 1.0;
    private static final double dmU = 0.65;
    private static final double dmV = 0.3;
    private static final double dmW = 0.35;
    private static final int dmX = 30;
    private static final double dmY = 0.48;
    private static final double dmZ = 0.55;
    private static final double dna = 0.08;
    private static final double dnb = (double)0.3f;
    private static final double dnc = 1.8;
    private static final double dnd = 0.980000011920929;
    private static final double dne = 9.0;
    private static final double dnf = 24.0;
    private static final double dng = 0.16;
    private static final long dnh = 700L;
    private static final long dni = 7000L;
    private static final long dnj = 9000L;
    private static final long dnk = 450L;
    private static final double dnl = 1.15;
    private static final double dnm = 0.1;
    private static final double dnn = 0.23;
    private static final double dno = 0.6;
    private static final float dnp = 1.4f;
    private final PracticeBotPlugin dnq;

    public tL(PracticeBotPlugin practiceBotPlugin) {
        this.dnq = practiceBotPlugin;
    }

    public void u(Player player, nM nM2) {
        this.dnq.BE().Cn().c(player, nM2);
    }

    public void v(Player player, nM nM2) {
        if (player == null || nM2 == null) {
            return;
        }
        ++nM2.cgd;
        nM2.cfF = 0;
        nM2.cfE = 0L;
        nM2.cfG = 0;
        nM2.cfH = false;
        nM2.cgh = false;
        nM2.cge = false;
        nM2.cfW = false;
        nM2.cfX = 0L;
        nM2.cgi = 0L;
        nM2.cgj = 0L;
        nM2.cgk = 0L;
        nM2.cgl = 0L;
        nM2.cfY = false;
        nM2.cgc = 0L;
        nM2.cfw = 0L;
        nM2.cfx = 0L;
        nM2.cfy = 0L;
        nM2.cfz = 0L;
        nM2.cfK = 0L;
        nM2.cfC = 0L;
        nM2.cgn = 0L;
        nM2.cgo = 0.0;
        nM2.cgp = 0.0;
        this.ag(nM2);
        nM2.cfQ = null;
        nM2.cfR = null;
        this.ak(nM2);
        nM2.cgz = false;
        nM2.cgA = 0L;
        nM2.cgB = 0L;
        nM2.cgC = 0L;
        nM2.cgD = 0;
        nM2.cgE = 0.0f;
        nM2.cgF = 0.0f;
        nM2.cgG = 0L;
        nM2.cgH = 0L;
        nM2.cgI = 0L;
        nM2.cgJ = 0;
        nM2.cgK = 0;
        nM2.cgL = 0L;
        this.aj(nM2);
        nM2.cgW = 0;
        nM2.cgX = 0;
        nM2.cgY = null;
        nM2.cgZ = null;
        nM2.cha = 0;
        nM2.chb = 0L;
        nM2.chc = 0L;
        nM2.chd = 0L;
        this.ai(player, nM2);
        this.am(player, nM2);
        this.ag(player, nM2);
        this.bJ(player);
        player.setFallDistance(0.0f);
    }

    public void p(ud ud2, Player player, nM nM2) {
        if (ud2 == null || player == null || nM2 == null) {
            return;
        }
        this.v(player, nM2);
        this.q(ud2, player, nM2);
    }

    public void i(ud ud2, Player player, Player player2, nM nM2, long l2) {
        boolean bl2;
        boolean bl3;
        if (ud2 == null || player == null || nM2 == null) {
            return;
        }
        this.p(player, nM2, l2);
        this.o(player, nM2, l2);
        this.w(player, nM2);
        this.ac(player, nM2, l2);
        if (this.dnq.By() != null && this.dnq.By().cy(ud2.mY())) {
            this.q(ud2, player, nM2);
            return;
        }
        if (!nM2.uv()) {
            this.q(ud2, player, nM2);
            return;
        }
        if (!this.ap(player, player2)) {
            this.p(ud2, player, nM2);
            return;
        }
        this.ad(player2, nM2);
        boolean bl4 = qi.g1(player);
        if (bl4) {
            this.j(ud2, player, player2, nM2, l2);
            nM2.cfc = true;
            return;
        }
        nM2.cfc = false;
        player.setGravity(true);
        if (this.k(ud2, player, player2, nM2, l2)) {
            return;
        }
        boolean bl5 = this.aj(player, nM2);
        boolean bl6 = nM2.cfH && nM2.cfF == 3 && l2 - nM2.cfC <= 1400L;
        boolean bl7 = nM2.cfF == 1 && !nM2.cgz && l2 - nM2.cfw <= 650L;
        boolean bl8 = nM2.cfH || nM2.cgh || this.bF(player) || nM2.cfF == 3 || nM2.cfF == 5 || nM2.cfF == 6 || l2 < nM2.cgA || nM2.cge && l2 - nM2.cfy <= 750L;
        boolean bl9 = bl5 && nM2.cgz && bl8 && !bl6;
        boolean bl10 = false;
        if (bl9) {
            bl3 = nM2.cfW;
            bl10 = this.b(player, nM2, l2, bl3);
        }
        this.c(player, nM2, bl5);
        if (bl5 && !bl6) {
            this.ad(player, nM2, l2);
        }
        this.a(player, nM2, l2, bl5);
        bl3 = this.c(ud2, player, player2, nM2);
        if (!bl5 && !bl3) {
            this.ae(player, nM2, l2);
        }
        if (bl5) {
            nM2.cgz = false;
            nM2.cfQ = null;
            nM2.cfR = null;
            if (nM2.cfH && this.bG(player)) {
                nM2.cgh = true;
            }
            nM2.cfI = player.getLocation().getY();
            nM2.cfJ = player.getLocation().getY();
            nM2.cfG = 0;
            nM2.cfW = false;
            nM2.cfX = 0L;
            nM2.cge = false;
            if (!bl6 && !bl7 && nM2.cfF != 2 && nM2.cfF != 5) {
                nM2.cfF = 0;
            }
        } else {
            nM2.cgz = true;
            if (nM2.cfH && this.bF(player)) {
                nM2.cgh = false;
                this.af(player, nM2, l2);
            }
            nM2.cfJ = Math.max(nM2.cfJ, player.getLocation().getY());
        }
        if (bl10) {
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            return;
        }
        this.ag(player, nM2, l2);
        boolean bl11 = this.as(player, player2);
        if (bl11) {
            if (nM2.cgt != null) {
                this.a(ud2, player, nM2, bl5);
            }
            if (nM2.cgW != 0) {
                this.x(player, nM2);
            }
        } else {
            if (this.d(ud2, player, player2, nM2, l2, bl5)) {
                return;
            }
            this.f(player, player2, nM2, l2, bl5);
            if (this.a(ud2, player, player2, nM2, l2, bl5)) {
                return;
            }
            if (l2 < nM2.cgc) {
                this.ai(ud2);
                ud2.NX().cancelNavigation();
                return;
            }
            if (nM2.uK() && this.x(player, nM2, l2)) {
                if (nM2.cfY) {
                    this.ab(player, nM2);
                }
                this.ai(ud2);
                ud2.NX().cancelNavigation();
                return;
            }
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d2 = location.distance(location2);
        double d3 = this.h(location, location2);
        double d4 = player.getVelocity().getY();
        double d5 = location.getY() - location2.getY();
        boolean bl12 = !this.bH(player2);
        boolean bl13 = this.h(player, player2, nM2);
        if (!bl5 && d4 > 0.12) {
            nM2.cge = false;
        }
        if (nM2.cfY) {
            if (this.g(player, player2, nM2, l2, bl5)) {
                this.ab(player, nM2);
                this.ag(player, nM2);
            } else {
                this.i(player, player2, nM2, l2);
                return;
            }
        }
        if (nM2.cgM && this.h(ud2, player, player2, nM2, l2, bl5)) {
            return;
        }
        if (nM2.cfH) {
            this.a(ud2, player, player2, nM2, l2, bl5, d2);
        }
        boolean bl14 = this.v(player, player2, nM2, l2);
        if (nM2.uI() && bl14 && this.l(player, player2, nM2, l2, bl5)) {
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            return;
        }
        boolean bl15 = bl2 = nM2.uI() && bl14 && l2 < nM2.cgI && (nM2.cfF == 1 || nM2.cfF == 5 || nM2.cfF == 6);
        if (this.m(ud2, player, player2, nM2, l2)) {
            return;
        }
        if (nM2.uH() && bl14 && !bl2) {
            this.a(player, player2, nM2, l2, 450L);
            this.m(ud2, player, player2, nM2, l2);
            return;
        }
        if (nM2.cdG && l2 - nM2.cdI > 450L) {
            this.ai(player, nM2);
        }
        if (!bl5) {
            if (bl3) {
                return;
            }
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            if (!nM2.cfH || nM2.cfF != 3) {
                this.b(player, player2);
            }
            if (l2 < nM2.cgl && nM2.cfF == 1) {
                this.a(player, player2, nM2, true);
                this.c(player, player2, nM2, l2, d4);
            } else if (nM2.cfF == 1 && !nM2.cfH) {
                this.a(player, player2, nM2, false);
            }
            if (this.b(player, player2, nM2, l2, d4)) {
                return;
            }
            if (nM2.cfG > 0 && nM2.cfF == 1) {
                if (l2 <= nM2.cfE) {
                    this.a(player, player2, nM2, true);
                    return;
                }
                nM2.cfG = 0;
                nM2.cfF = 4;
                nM2.cfE = l2 + 700L;
                this.u(player, player2, nM2, l2);
                return;
            }
            if (nM2.cfH && this.c(player, player2, nM2, l2, d5, d3, d4)) {
                return;
            }
            if (nM2.cfH && this.b(player, player2, nM2, l2, d5, d3, d4)) {
                return;
            }
            if (!bl13 && (location2.getY() > location.getY() + 2.5 || bl12 && location2.getY() > location.getY() + 0.75) && this.h(player, player2, nM2, l2, true)) {
                return;
            }
            if (nM2.cfH) {
                boolean bl16;
                if (nM2.cfF == 3 && d4 > -0.25 && l2 < nM2.cfE) {
                    double d6 = Math.max(0.0, location.getY() - nM2.cfI);
                    boolean bl17 = l2 < nM2.cgA;
                    if (l2 - nM2.cfC >= (bl17 ? 550L : 650L)) {
                        double d7 = bl17 ? 2.5 : 3.5;
                        if (d6 >= d7 && this.h(player, player2, nM2, l2, true)) {
                            return;
                        }
                    }
                    this.au(player, player2);
                    return;
                }
                if (this.d(player, player2, nM2, l2, d5, d3)) {
                    return;
                }
                if (bl12 && d5 < 1.35 && !bl13) {
                    if (d4 < -0.12 && this.h(player, player2, nM2, l2, true)) {
                        return;
                    }
                    this.au(player, player2);
                    return;
                }
                boolean bl18 = bl16 = nM2.cfF == 6 && d5 >= 0.75 || d5 >= 12.0 || bl12 && d5 >= 1.35 && d3 <= 9.0 || bl13 && d3 <= 9.0;
                if (bl16) {
                    this.av(player, player2);
                    this.b(player, player2, nM2, bl13);
                    if (d4 < -0.08 && !nM2.cge && this.j(player, player2, nM2)) {
                        if (this.w(player, player2, nM2, l2)) {
                            if (!nM2.uL()) {
                                this.s(player, player2, nM2, l2);
                            }
                        } else {
                            this.i(player, player2, nM2, l2, this.g(player, player2, nM2));
                        }
                    }
                    return;
                }
                if (d4 < -0.2 && this.d(player, player2, nM2, l2, d5) && this.h(player, player2, nM2, l2, true)) {
                    return;
                }
                this.at(player, player2);
                return;
            }
            if (d4 < -0.08 && !nM2.cge && this.j(player, player2, nM2)) {
                if (this.w(player, player2, nM2, l2)) {
                    if (!nM2.uL()) {
                        this.s(player, player2, nM2, l2);
                    }
                } else {
                    boolean bl19 = this.g(player, player2, nM2);
                    this.i(player, player2, nM2, l2, bl19);
                }
                return;
            }
            if (l2 > nM2.cfE && !nM2.cfH) {
                this.u(player, player2, nM2, l2);
            }
            return;
        }
        if (nM2.cfH || player.isGliding() || this.bF(player)) {
            if (bl6) {
                this.a(ud2, player, player2, nM2, l2, true, d2);
                return;
            }
            this.ad(player, nM2, l2);
        }
        this.am(player, nM2);
        if (this.bb(player, player2)) {
            this.a(ud2, player, player2, nM2, d2, l2);
            return;
        }
        boolean bl20 = this.bc(player2, player);
        boolean bl21 = this.b(nM2, l2);
        if (bl20) {
            if (!bl21) {
                this.b(ud2, player, player2, nM2, d2, l2);
                return;
            }
            if (nM2.cgJ == 0) {
                int n2 = nM2.cgJ = nM2.uL() ? 1 : 2;
            }
            if (nM2.cgJ == 1) {
                nM2.cgK = 0;
                if (l2 >= nM2.cgH && nM2.uE() && d2 <= 8.0 && this.m(player, player2, nM2, l2)) {
                    this.ai(ud2);
                    ud2.NX().cancelNavigation();
                    return;
                }
                if (l2 >= nM2.cgH && nM2.uG() && this.j(player, player2, nM2, l2)) {
                    this.ai(ud2);
                    ud2.NX().cancelNavigation();
                    return;
                }
                if (d2 <= 3.35) {
                    this.i(ud2, player, player2, nM2, l2, true);
                    if (this.k(player, player2, nM2, l2, true)) {
                        this.ai(ud2);
                        ud2.NX().cancelNavigation();
                        return;
                    }
                }
                this.a(ud2, player, player2, nM2, d2, l2);
                return;
            }
            if (nM2.cgK <= 0 && l2 >= nM2.cgL) {
                nM2.cgK = ThreadLocalRandom.current().nextInt(3, 5);
            }
            if (l2 >= nM2.cgH && nM2.uE() && d2 <= 8.0 && this.m(player, player2, nM2, l2)) {
                this.ai(ud2);
                ud2.NX().cancelNavigation();
                return;
            }
            if (l2 >= nM2.cgH && nM2.uG() && this.j(player, player2, nM2, l2)) {
                this.ai(ud2);
                ud2.NX().cancelNavigation();
                return;
            }
            this.a(ud2, player, player2, nM2, d2, l2);
            return;
        }
        nM2.cgJ = 0;
        nM2.cgK = 0;
        if (bl7) {
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            this.b(player, player2);
            return;
        }
        if (nM2.cgh && l2 >= nM2.cgH && nM2.uG() && nM2.uE() && this.bG(player) && this.j(player, player2, nM2, l2)) {
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            return;
        }
        if (nM2.uJ() && this.h(player, player2, nM2, l2)) {
            this.ai(ud2);
            this.bb(ud2);
            this.m(player, player2, nM2, l2, false);
            return;
        }
        if (nM2.cgf && this.a(player, player2, nM2, l2, d2)) {
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            return;
        }
        if (!nM2.uG() && nM2.uE() && l2 >= nM2.cgH && bl21 && d2 >= 3.0 && d2 <= 8.0 && l2 - nM2.cfK >= 1400L && ThreadLocalRandom.current().nextInt(100) < 18 && this.m(player, player2, nM2, l2)) {
            nM2.cfK = l2;
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            return;
        }
        if (nM2.uG() && nM2.uE() && l2 >= nM2.cgH && bl21 && d2 >= 3.6 && this.j(player, player2, nM2, l2)) {
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            return;
        }
        if (d2 <= 2.95 && this.ba(player, player2)) {
            this.i(ud2, player, player2, nM2, l2, bl21);
            if (!bl21) {
                this.b(ud2, player, player2, nM2, d2, l2);
                return;
            }
            if (nM2.uM()) {
                this.n(player, player2, nM2, l2);
            } else {
                this.j(player, player2, nM2, l2, true);
            }
            return;
        }
        if (nM2.uG() && l2 >= nM2.cgH && bl21 && location2.getY() > location.getY() + 3.0 && this.h(player, player2, nM2, l2, true)) {
            this.ai(ud2);
            ud2.NX().cancelNavigation();
            return;
        }
        this.a(ud2, player, player2, nM2, d2, l2);
    }

    private void j(ud ud2, Player player, Player player2, nM nM2, long l2) {
        if (!nM2.cfc) {
            ++nM2.cgd;
            if (!nM2.cfY) {
                this.bL(player);
            } else if (player.getHealth() >= 10.0) {
                this.ab(player, nM2);
            }
        }
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        player.setGravity(true);
        try {
            player.setGliding(false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.am(player, nM2);
        nM2.cfH = false;
        nM2.cgh = false;
        nM2.cgc = 0L;
        nM2.cgA = 0L;
        nM2.cgl = 0L;
        nM2.cfG = 0;
        nM2.cge = false;
        nM2.cfF = 0;
        nM2.cfE = 0L;
        this.ag(player, nM2, l2);
        boolean bl2 = this.g(player, player2, nM2, l2);
        double d2 = this.h(player.getLocation(), player2.getLocation());
        this.e(player, player2, d2 <= 2.95);
        if (!bl2 && d2 <= 2.95 && this.ba(player, player2) && this.b(nM2, l2)) {
            this.r(player, player2, nM2, l2);
        } else if (!bl2) {
            this.ag(player, nM2);
        }
        qk qk2 = bl2 ? qk.RETREAT : (d2 <= 2.95 ? qk.STRAFE : qk.APPROACH);
        qi.a(ud2, player, player2.getLocation(), nM2, qi.a(qk2, d2), nM2.cdP ? 1 : -1, 1.0, bl2, l2);
    }

    private boolean g(Player player, Player player2, nM nM2, long l2) {
        if (player.getHealth() >= 10.0 || !nM2.uJ()) {
            if (nM2.cfY) {
                this.ab(player, nM2);
                this.ag(player, nM2);
            }
            return false;
        }
        if (nM2.cfY) {
            if (l2 - nM2.cfZ >= 1600L) {
                this.aa(player, nM2, l2);
                return false;
            }
            player.setSprinting(false);
            if (player2 != null) {
                this.b(player, player2);
            }
            this.z(player, nM2, l2);
            return true;
        }
        if (l2 - nM2.cfB < 5000L || !this.k(player, Material.GOLDEN_APPLE)) {
            return false;
        }
        this.ai(player, nM2);
        this.bL(player);
        if (!this.s(player, Material.GOLDEN_APPLE)) {
            return false;
        }
        player.setSprinting(false);
        nM2.cfY = true;
        ++nM2.cgb;
        nM2.cfZ = l2;
        nM2.cga = 0L;
        return true;
    }

    public void a(Player player, nM nM2, Player player2) {
        if (player == null || nM2 == null || player2 == null) {
            return;
        }
        if (!nM2.uv()) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (!nM2.cfH && !player.isGliding()) {
            this.m(player, player2, nM2, l2, false);
        }
        if (!nM2.uH()) {
            return;
        }
        if (this.v(player, player2, nM2, l2)) {
            this.a(player, player2, nM2, l2, 450L);
        }
    }

    private boolean k(ud ud2, Player player, Player player2, nM nM2, long l2) {
        boolean bl2;
        boolean bl3 = nM2.an(l2);
        if (!bl3) {
            return false;
        }
        Vector vector = player.getVelocity();
        boolean bl4 = bl2 = !this.bH(player) || vector.getX() * vector.getX() + vector.getZ() * vector.getZ() > 0.0064 || Math.abs(vector.getY()) > 0.08;
        if (!bl2) {
            nM2.wX();
            return false;
        }
        this.ai(ud2);
        this.bb(ud2);
        if (!nM2.cfH && !player.isGliding()) {
            this.m(player, player2, nM2, l2, false);
        } else {
            this.b(player, player2);
        }
        player.setGravity(true);
        return true;
    }

    private void o(Player player, nM nM2, long l2) {
        boolean bl2;
        if (nM2 != null && nM2.tU()) {
            return;
        }
        if (nM2 != null) {
            if (l2 - nM2.cfD < 250L) {
                return;
            }
            nM2.cfD = l2;
        }
        ItemStack itemStack = player.getInventory().getItem(1);
        ItemStack itemStack2 = player.getInventory().getItem(2);
        ItemStack itemStack3 = player.getInventory().getItem(3);
        ItemStack itemStack4 = player.getInventory().getItem(5);
        ItemStack itemStack5 = player.getInventory().getItem(7);
        ItemStack itemStack6 = player.getInventory().getChestplate();
        ItemStack itemStack7 = player.getInventory().getItem(8);
        ItemStack itemStack8 = player.getInventory().getItem(9);
        ItemStack itemStack9 = player.getInventory().getItem(20);
        boolean bl3 = nM2 != null && nM2.cdN > 0L;
        boolean bl4 = nM2 != null && nM2.cfL > l2 && player.getInventory().getItemInMainHand().getType() == Material.SHIELD;
        boolean bl5 = bl2 = !(itemStack != null && itemStack.getType() == Material.MACE || itemStack2 != null && itemStack2.getType() == Material.MACE || itemStack3 != null && itemStack3.getType() == Material.NETHERITE_AXE || itemStack4 != null && itemStack4.getType() == Material.WIND_CHARGE || itemStack8 != null && itemStack8.getType() == Material.SPLASH_POTION || itemStack9 != null && itemStack9.getType() == Material.SPLASH_POTION);
        if (bl2) {
            this.u(player, nM2);
            return;
        }
        if (!this.ag(itemStack) || !this.ah(itemStack)) {
            player.getInventory().setItem(1, this.dnq.BE().Cn().Ch());
        }
        if (itemStack2 == null || itemStack2.getType() != Material.MACE || this.e(itemStack2, "breach") != 4 || !this.ah(itemStack2)) {
            player.getInventory().setItem(2, this.dnq.BE().Cn().Ci());
        }
        if (itemStack3 == null || itemStack3.getType() != Material.NETHERITE_AXE || this.e(itemStack3, "sharpness") != 5 || !this.ah(itemStack3)) {
            player.getInventory().setItem(3, this.dnq.BE().Cn().Cg());
        }
        if (!this.k(player, Material.ENDER_PEARL)) {
            player.getInventory().setItem(4, new ItemStack(Material.ENDER_PEARL, 16));
        }
        if (!this.k(player, Material.WIND_CHARGE)) {
            player.getInventory().setItem(5, new ItemStack(Material.WIND_CHARGE, 64));
        }
        if (!this.a(itemStack5, itemStack6, nM2) && !nM2.cgf) {
            player.getInventory().setItem(7, this.dnq.BE().Cn().B(nM2.uw()));
        }
        if (!(bl3 || bl4 || itemStack7 != null && itemStack7.getType() == Material.SHIELD)) {
            player.getInventory().setItem(8, this.dnq.BE().Cn().e(nM2));
        }
    }

    private boolean a(ItemStack itemStack, ItemStack itemStack2, nM nM2) {
        if (itemStack != null && itemStack.getType() == Material.ELYTRA) {
            return true;
        }
        if (itemStack2 != null && itemStack2.getType() == Material.ELYTRA) {
            return true;
        }
        return nM2 != null && nM2.cgf;
    }

    private boolean ag(ItemStack itemStack) {
        return itemStack != null && itemStack.getType() == Material.MACE && this.e(itemStack, "density") == 5 && this.e(itemStack, "wind_burst") == 1;
    }

    private boolean ah(ItemStack itemStack) {
        return itemStack != null && itemStack.hasItemMeta() && itemStack.getItemMeta().isUnbreakable();
    }

    private void w(Player player, nM nM2) {
        boolean bl2;
        ItemStack itemStack = player.getInventory().getChestplate();
        ItemStack itemStack2 = nM2.tU() ? this.u(player, Material.ELYTRA) : player.getInventory().getItem(7);
        ItemStack itemStack3 = itemStack != null && itemStack.getType() == Material.ELYTRA ? itemStack : itemStack2;
        nM2.cgf = bl2 = this.ai(itemStack3);
        if (bl2) {
            nM2.cgh = false;
        }
        if (bl2 && itemStack != null && itemStack.getType() == Material.ELYTRA) {
            this.am(player, nM2);
        }
    }

    private boolean ai(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType() != Material.ELYTRA) {
            return false;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (!(itemMeta instanceof Damageable)) {
            return false;
        }
        Damageable damageable = (Damageable)itemMeta;
        short s2 = itemStack.getType().getMaxDurability();
        return s2 > 0 && damageable.getDamage() >= s2 - 1;
    }

    private void p(Player player, nM nM2, long l2) {
        if (nM2 == null || !nM2.al(l2)) {
            return;
        }
        if (nM2.tU()) {
            nM2.vW();
            return;
        }
        player.getInventory().setItem(8, this.dnq.BE().Cn().e(nM2));
        nM2.bg(false);
        nM2.bf(false);
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdK = false;
        nM2.cdJ = 0L;
        nM2.cdz = 0L;
        nM2.vW();
        this.ag(player, nM2);
    }

    public boolean ae(nM nM2) {
        return nM2 != null && nM2.us() && nM2.cfF == 5;
    }

    private void q(ud ud2, Player player, nM nM2) {
        this.am(player, nM2);
        this.ai(player, nM2);
        this.ag(player, nM2, System.currentTimeMillis());
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
    }

    private boolean ap(Player player, Player player2) {
        return player2 != null && Bukkit.isOwnedByCurrentRegion((Entity)player2) && nM.am(player2) && player2.getGameMode() != GameMode.SPECTATOR && player2.getGameMode() != GameMode.CREATIVE && player.getWorld().equals((Object)player2.getWorld());
    }

    private void f(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        boolean bl3;
        if (nM2.cgW != 0 || l2 < nM2.chd) {
            return;
        }
        if (nM2.uJ() && player.getHealth() <= 6.0) {
            tR tR2;
            tR tR3 = tR2 = bl2 ? this.h(player.getLocation(), 24.0) : null;
            if (tR2 != null && tR2.NG() < 9.0) {
                this.a(player, player2, nM2, l2, tR2);
                return;
            }
            if (nM2.uG() && !nM2.cgf && this.bG(player) && (!bl2 || this.e(player.getLocation(), 8))) {
                this.a(player, player2, nM2, l2, 1);
            }
            return;
        }
        if (bl2 || !nM2.uG() || nM2.cgf || !this.bG(player)) {
            return;
        }
        boolean bl4 = bl3 = nM2.uK() && this.aZ(player);
        if (bl3) {
            this.a(player, player2, nM2, l2, 2);
        }
    }

    private void a(Player player, Player player2, nM nM2, long l2, tR tR2) {
        ++nM2.cgd;
        nM2.cfF = 4;
        nM2.cfE = l2 + 16000L;
        nM2.cge = false;
        nM2.cfG = 0;
        nM2.cfW = false;
        nM2.cfX = 0L;
        nM2.cgh = false;
        nM2.cgA = 0L;
        nM2.cgW = 1;
        nM2.cgX = 3;
        nM2.cgY = player.getLocation().clone();
        nM2.cgZ = this.f(player.getLocation(), player2.getLocation(), tR2.NG());
        nM2.cha = 2;
        nM2.chb = l2;
        nM2.chc = l2;
        nM2.cgx = 0L;
        this.ab(player, nM2);
        this.ai(player, nM2);
        nM2.cfH = false;
        this.am(player, nM2);
    }

    private void a(Player player, Player player2, nM nM2, long l2, int n2) {
        ++nM2.cgd;
        nM2.cfF = 4;
        nM2.cfE = l2 + 16000L;
        nM2.cge = false;
        nM2.cfG = 0;
        nM2.cfW = false;
        nM2.cfX = 0L;
        nM2.cgh = false;
        nM2.cgA = 0L;
        nM2.cgW = n2;
        nM2.cgX = 1;
        nM2.cgY = player.getLocation().clone();
        nM2.cgZ = n2 == 1 ? this.ar(player, player2) : this.aq(player, player2);
        nM2.cha = n2 == 1 ? 2 : 0;
        nM2.chb = l2;
        nM2.chc = 0L;
        this.ab(player, nM2);
        this.ai(player, nM2);
        if (!this.bF(player)) {
            this.aj(player, nM2, l2);
        } else {
            nM2.cfH = true;
            this.a(player, nM2, 0);
        }
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (nM2.cgW == 0) {
            return false;
        }
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        this.ai(player, nM2);
        if (l2 - nM2.chb > 16000L && bl2) {
            this.u(player, nM2, l2);
            return true;
        }
        if (nM2.cgW == 1) {
            return this.b(ud2, player, player2, nM2, l2, bl2);
        }
        if (nM2.cgX == 1) {
            if (bl2) {
                boolean bl3;
                double d2 = nM2.cgY == null ? 15.0 : this.h(nM2.cgY, player.getLocation());
                boolean bl4 = bl3 = l2 - nM2.chb > 16000L;
                if (!bl3 && d2 < 15.0) {
                    boolean bl5;
                    boolean bl6 = bl5 = this.bF(player) && l2 - nM2.cfC <= 1400L;
                    if (bl5 || this.w(player, nM2, l2)) {
                        return true;
                    }
                    if (!this.d(nM2, l2)) {
                        return true;
                    }
                }
                this.am(player, nM2);
                nM2.cgh = false;
                nM2.cgX = 2;
                nM2.chc = l2 + 150L;
                this.ag(player, nM2);
                return true;
            }
            if (!this.bF(player) && !this.aj(player, nM2, l2)) {
                return true;
            }
            nM2.cfH = true;
            if (!player.isGliding()) {
                try {
                    player.setGliding(true);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            this.z(player, nM2);
            this.af(player, nM2, l2);
            return true;
        }
        if (!bl2) {
            nM2.cgX = 1;
            return true;
        }
        this.am(player, nM2);
        nM2.cgh = false;
        player.setSprinting(false);
        if (this.r(player, nM2, l2)) {
            return true;
        }
        this.u(player, nM2, l2);
        return true;
    }

    private boolean b(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        double d2;
        if (nM2.cha <= 0) {
            this.u(player, nM2, l2);
            return true;
        }
        if (nM2.cgX == 3) {
            return this.c(ud2, player, player2, nM2, l2, bl2);
        }
        if (bl2) {
            tR tR2 = this.h(player.getLocation(), 24.0);
            if (tR2 != null) {
                if (tR2.NG() < 9.0) {
                    this.b(player, player2, nM2, l2, tR2);
                    return this.c(ud2, player, player2, nM2, l2, true);
                }
                this.y(player, nM2);
                return false;
            }
            boolean bl3 = nM2.cfY;
            if (this.w(player, nM2, l2)) {
                if (bl3) {
                    this.s(player, Material.GOLDEN_APPLE);
                }
                return true;
            }
            if (!this.d(nM2, l2)) {
                return true;
            }
            return true;
        }
        if (!this.bF(player) && !this.aj(player, nM2, l2)) {
            return true;
        }
        nM2.cfH = true;
        if (!player.isGliding()) {
            try {
                player.setGliding(true);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.aa(player, nM2);
        this.af(player, nM2, l2);
        double d3 = d2 = nM2.cgY == null ? 15.0 : this.h(nM2.cgY, player.getLocation());
        if (nM2.cgX == 1 && (d2 >= 15.0 || l2 - nM2.chb > 2500L)) {
            nM2.cgX = 2;
            nM2.chc = l2;
        }
        if (nM2.cgX == 2) {
            this.t(player, nM2, l2);
        }
        return true;
    }

    private void b(Player player, Player player2, nM nM2, long l2, tR tR2) {
        ++nM2.cgd;
        nM2.cgX = 3;
        nM2.cgY = player.getLocation().clone();
        nM2.cgZ = this.f(player.getLocation(), player2.getLocation(), tR2.NG());
        nM2.chb = l2;
        nM2.chc = l2;
        nM2.cgx = 0L;
        nM2.cgh = false;
        nM2.cgA = 0L;
        nM2.cfH = false;
        this.am(player, nM2);
    }

    private boolean c(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (!bl2) {
            this.ai(ud2);
            return true;
        }
        if (this.as(player, player2)) {
            this.x(player, nM2);
            return false;
        }
        nM2.cfH = false;
        nM2.cgh = false;
        nM2.cgA = 0L;
        this.am(player, nM2);
        this.ai(player, nM2);
        tR tR2 = this.h(player.getLocation(), 24.0);
        Location location = nM2.cgZ;
        if (tR2 != null && (location == null || location.getWorld() != player.getWorld() || l2 - nM2.chb > 3500L)) {
            location = this.f(player.getLocation(), player2.getLocation(), tR2.NG());
            nM2.cgY = player.getLocation().clone();
            nM2.cgZ = location;
            nM2.chb = l2;
        }
        uf uf2 = ud2.NX();
        this.ai(ud2);
        if (location != null && this.h(player.getLocation(), location) > 1.15) {
            this.a(uf2, nM2.cfY);
            if (!uf2.isNavigating() || l2 >= nM2.cgx) {
                uf2.setTarget(location.clone());
                nM2.cgx = l2 + 450L;
            }
        } else {
            uf2.cancelNavigation();
        }
        this.q(player, nM2, l2);
        return true;
    }

    private void q(Player player, nM nM2, long l2) {
        if (nM2.cfY) {
            if (l2 - nM2.cfZ >= 1600L) {
                this.aa(player, nM2, l2);
                nM2.cha = Math.max(0, nM2.cha - 1);
                nM2.chc = l2 + 150L;
                if (nM2.cha <= 0) {
                    this.v(player, nM2, l2);
                }
            } else {
                player.setSprinting(false);
                this.z(player, nM2, l2);
            }
            return;
        }
        if (l2 < nM2.chc) {
            return;
        }
        if (!this.k(player, Material.GOLDEN_APPLE)) {
            if (nM2.tU()) {
                this.v(player, nM2, l2);
                return;
            }
            player.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
        }
        this.bL(player);
        if (!this.s(player, Material.GOLDEN_APPLE)) {
            this.v(player, nM2, l2);
            return;
        }
        player.setSprinting(false);
        nM2.cfY = true;
        ++nM2.cgb;
        nM2.cfZ = l2;
        nM2.cga = 0L;
    }

    private boolean r(Player player, nM nM2, long l2) {
        if (!nM2.uK()) {
            return false;
        }
        if (l2 < nM2.chc || l2 < nM2.cgc) {
            return true;
        }
        if (this.aZ(player) && this.ah(player, nM2, l2)) {
            nM2.chc = l2 + 550L;
            return true;
        }
        return false;
    }

    private void s(Player player, nM nM2, long l2) {
        if (nM2.cfY) {
            if (l2 - nM2.cfZ >= 1600L) {
                this.aa(player, nM2, l2);
                nM2.cha = Math.max(0, nM2.cha - 1);
                nM2.chc = l2 + 150L;
                if (nM2.cha <= 0) {
                    this.u(player, nM2, l2);
                }
            } else {
                this.i(player, null, nM2, l2);
            }
            return;
        }
        if (nM2.cha <= 0) {
            this.u(player, nM2, l2);
            return;
        }
        if (l2 < nM2.chc) {
            return;
        }
        if (!this.k(player, Material.GOLDEN_APPLE)) {
            if (nM2.tU()) {
                this.u(player, nM2, l2);
                return;
            }
            player.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
        }
        this.ai(player, nM2);
        this.bL(player);
        if (!this.s(player, Material.GOLDEN_APPLE)) {
            this.u(player, nM2, l2);
            return;
        }
        nM2.cfY = true;
        ++nM2.cgb;
        nM2.cfZ = l2;
        nM2.cga = 0L;
    }

    private void t(Player player, nM nM2, long l2) {
        if (nM2.cfY) {
            if (l2 - nM2.cfZ >= 1600L) {
                this.aa(player, nM2, l2);
                nM2.cha = Math.max(0, nM2.cha - 1);
                nM2.chc = l2 + 150L;
                if (nM2.cha <= 0) {
                    this.u(player, nM2, l2);
                }
            } else {
                this.z(player, nM2, l2);
            }
            return;
        }
        if (l2 < nM2.chc) {
            return;
        }
        if (!this.k(player, Material.GOLDEN_APPLE)) {
            if (nM2.tU()) {
                return;
            }
            player.getInventory().setItem(6, new ItemStack(Material.GOLDEN_APPLE, 16));
        }
        this.ai(player, nM2);
        this.bL(player);
        if (!this.s(player, Material.GOLDEN_APPLE)) {
            return;
        }
        nM2.cfY = true;
        ++nM2.cgb;
        nM2.cfZ = l2;
        nM2.cga = 0L;
    }

    private void u(Player player, nM nM2, long l2) {
        int n2 = nM2.cgW;
        this.ab(player, nM2);
        ++nM2.cgd;
        nM2.cgW = 0;
        nM2.cgX = 0;
        nM2.cgY = null;
        nM2.cgZ = null;
        nM2.cha = 0;
        nM2.chb = 0L;
        nM2.chc = 0L;
        nM2.chd = l2 + (n2 == 1 ? 8000L : 1500L);
        nM2.cfF = 0;
        nM2.cfE = 0L;
        nM2.cgA = l2 + 7000L;
        nM2.cgh = nM2.uG() && nM2.uE() && !nM2.cgf && this.bG(player);
        this.ag(player, nM2);
    }

    private void v(Player player, nM nM2, long l2) {
        this.ab(player, nM2);
        ++nM2.cgd;
        this.af(nM2);
        nM2.chd = l2 + 8000L;
        nM2.cgA = 0L;
        nM2.cgh = false;
        nM2.cfH = false;
        this.am(player, nM2);
        this.ag(player, nM2);
    }

    private void x(Player player, nM nM2) {
        this.ab(player, nM2);
        ++nM2.cgd;
        this.af(nM2);
        nM2.chd = System.currentTimeMillis() + 600L;
        nM2.cgA = 0L;
        nM2.cgh = false;
        nM2.cfH = false;
        this.am(player, nM2);
        this.ag(player, nM2);
    }

    private void y(Player player, nM nM2) {
        this.ab(player, nM2);
        ++nM2.cgd;
        this.af(nM2);
        nM2.chd = 0L;
        nM2.cgA = 0L;
        nM2.cgh = false;
        nM2.cfH = false;
        this.am(player, nM2);
        this.ag(player, nM2);
    }

    private void af(nM nM2) {
        nM2.cgW = 0;
        nM2.cgX = 0;
        nM2.cgY = null;
        nM2.cgZ = null;
        nM2.cha = 0;
        nM2.chb = 0L;
        nM2.chc = 0L;
        nM2.cfF = 0;
        nM2.cfE = 0L;
    }

    private Location aq(Player player, Player player2) {
        Location location = player.getLocation();
        Vector vector = location.toVector().subtract(player2.getLocation().toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() < 0.04) {
            vector = player2.getLocation().getDirection().multiply(-1.0);
            vector.setY(0.0);
        }
        if (vector.lengthSquared() < 0.04) {
            vector = new Vector(1.0, 0.0, 0.0);
        }
        vector.normalize();
        double d2 = ThreadLocalRandom.current().nextDouble(-0.22, 0.22);
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX()).multiply(d2);
        Vector vector3 = vector.add(vector2).normalize();
        Location location2 = location.clone().add(vector3.multiply(17.5));
        Location location3 = this.f(location2, location.getY());
        return location3 == null ? location2.add(0.0, -6.0, 0.0) : location3;
    }

    private Location ar(Player player, Player player2) {
        Location location = player.getLocation();
        Location location2 = this.aq(player, player2);
        Vector vector = this.af(location, location2);
        Location location3 = location.clone().add(vector.multiply(32.0));
        location3.setY(location.getY() + 5.0);
        return location3;
    }

    private Location f(Location location, double d2) {
        if (location == null || location.getWorld() == null) {
            return null;
        }
        double[][] dArrayArray = new double[][]{{0.0, 0.0}, {2.0, 0.0}, {-2.0, 0.0}, {0.0, 2.0}, {0.0, -2.0}};
        int n2 = Math.min(location.getWorld().getMaxHeight() - 3, (int)Math.floor(d2 + 8.0));
        int n3 = Math.max(location.getWorld().getMinHeight() + 1, (int)Math.floor(d2 - 32.0));
        for (double[] dArray : dArrayArray) {
            int n4 = (int)Math.floor(location.getX() + dArray[0]);
            int n5 = (int)Math.floor(location.getZ() + dArray[1]);
            for (int i2 = n2; i2 >= n3; --i2) {
                Block block = location.getWorld().getBlockAt(n4, i2 - 1, n5);
                Block block2 = location.getWorld().getBlockAt(n4, i2, n5);
                Block block3 = location.getWorld().getBlockAt(n4, i2 + 1, n5);
                if (!block.getType().isSolid() || !this.an(block2) || !this.an(block3)) continue;
                return new Location(location.getWorld(), (double)n4 + 0.5, (double)i2, (double)n5 + 0.5);
            }
        }
        return null;
    }

    private void z(Player player, nM nM2) {
        Location location = nM2.cgY;
        Location location2 = nM2.cgZ;
        if (location == null || location2 == null || !player.getWorld().equals((Object)location2.getWorld())) {
            return;
        }
        double d2 = this.h(location, player.getLocation());
        if (d2 >= 20.0) {
            Location location3 = this.f(player.getLocation(), player.getLocation().getY());
            if (location3 != null) {
                nM2.cgZ = location3;
                location2 = location3;
            }
            this.p(player, location2.clone().add(0.0, 0.25, 0.0));
            return;
        }
        if (d2 < 15.0 && this.h(player.getLocation(), location2) > 3.0) {
            Location location4 = location2.clone();
            location4.setY(player.getEyeLocation().getY() - 0.2);
            this.p(player, location4);
            return;
        }
        this.p(player, location2.clone().add(0.0, 0.25, 0.0));
    }

    private void aa(Player player, nM nM2) {
        Location location = nM2.cgY;
        Location location2 = nM2.cgZ;
        if (location == null || location2 == null || !player.getWorld().equals((Object)location2.getWorld())) {
            return;
        }
        Vector vector = this.af(location, location2);
        Location location3 = player.getLocation().clone().add(vector.multiply(32.0));
        location3.setY(Math.max(location.getY() + 2.0, player.getEyeLocation().getY() + 0.4));
        this.o(player, location3);
    }

    private boolean w(Player player, nM nM2, long l2) {
        Location location = nM2.cgZ;
        if (!(location != null && this.ai(player, nM2, l2) && this.e(player.getLocation(), 8) && this.aj(player, nM2, l2))) {
            return false;
        }
        player.setSprinting(true);
        player.setRotation(this.ag(player.getLocation(), location), 82.0f);
        if (!this.a(player, nM2, l2, player.getLocation().getDirection().multiply(0.92))) {
            this.am(player, nM2);
            return false;
        }
        nM2.cfI = player.getLocation().getY();
        Location location2 = location.clone();
        location2.setY(player.getEyeLocation().getY() + 3.5);
        this.o(player, location2);
        this.a(player, nM2, 0);
        return true;
    }

    private boolean x(Player player, nM nM2, long l2) {
        if (!this.ak(player, nM2)) {
            return false;
        }
        if (l2 - nM2.cfA < 900L) {
            return false;
        }
        nM2.cfA = l2;
        return this.aZ(player) && this.ah(player, nM2, l2);
    }

    private boolean h(Player player, Player player2, nM nM2, long l2) {
        double d2;
        if (nM2.uG() && !nM2.cgf && (this.bG(player) || nM2.cgh || l2 < nM2.cgA)) {
            return false;
        }
        if (!this.ak(player, nM2)) {
            return false;
        }
        if (player2 == null || player.getLocation().distance(player2.getLocation()) <= 4.0 || l2 < nM2.cgi || l2 < nM2.cgA || nM2.cgh) {
            return false;
        }
        if (l2 - nM2.cfB < 5000L) {
            return false;
        }
        AttributeInstance attributeInstance = player.getAttribute(Attribute.MAX_HEALTH);
        double d3 = d2 = attributeInstance == null ? 20.0 : Math.max(1.0, attributeInstance.getValue());
        if (player.getHealth() / d2 >= 0.4) {
            return false;
        }
        if (nM2.uH() && this.v(player, player2, nM2, l2)) {
            return false;
        }
        if (this.y(player, nM2, l2)) {
            return false;
        }
        this.ai(player, nM2);
        this.bL(player);
        if (!this.s(player, Material.GOLDEN_APPLE)) {
            return false;
        }
        player.setSprinting(false);
        nM2.cfY = true;
        ++nM2.cgb;
        nM2.cfZ = l2;
        nM2.cga = 0L;
        return true;
    }

    private boolean g(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        return !bl2 || l2 < nM2.cgi || l2 < nM2.cgA || nM2.cgh || this.y(player, nM2, l2) || nM2.uH() && this.v(player, player2, nM2, l2);
    }

    private boolean y(Player player, nM nM2, long l2) {
        if (nM2 == null || !nM2.uK()) {
            return false;
        }
        if (l2 < nM2.cgc) {
            return true;
        }
        return this.aZ(player);
    }

    private boolean aZ(Player player) {
        boolean bl2 = !player.hasPotionEffect(PotionEffectType.STRENGTH) || !player.hasPotionEffect(PotionEffectType.SPEED);
        return bl2 && this.e(player, PotionEffectType.STRENGTH) && this.e(player, PotionEffectType.SPEED);
    }

    private boolean e(Player player, PotionEffectType potionEffectType) {
        for (ItemStack itemStack : player.getInventory().getStorageContents()) {
            PotionMeta potionMeta;
            ItemMeta itemMeta;
            if (itemStack == null || itemStack.getType() != Material.SPLASH_POTION || itemStack.getAmount() <= 0 || !((itemMeta = itemStack.getItemMeta()) instanceof PotionMeta) || !(potionMeta = (PotionMeta)itemMeta).getCustomEffects().stream().anyMatch(potionEffect -> potionEffect.getType().equals(potionEffectType))) continue;
            return true;
        }
        return false;
    }

    private void i(Player player, Player player2, nM nM2, long l2) {
        if (!this.ak(player, nM2)) {
            this.ab(player, nM2);
            this.ag(player, nM2);
            return;
        }
        if (l2 - nM2.cfZ >= 1600L) {
            this.aa(player, nM2, l2);
            return;
        }
        player.setSprinting(false);
        if (player2 != null) {
            this.m(player, player2, nM2, l2, false);
            this.dnq.BF().Dd().o(player, player2);
        }
        this.z(player, nM2, l2);
    }

    private void z(Player player, nM nM2, long l2) {
        if (l2 - nM2.cga >= 200L) {
            this.a(player.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.8f, 1.0f + ThreadLocalRandom.current().nextFloat() * 0.2f);
            Location location = player.getEyeLocation().add(player.getLocation().getDirection().multiply(0.3));
            player.getWorld().spawnParticle(Particle.ITEM, location, 5, 0.1, 0.1, 0.1, 0.05, (Object)new ItemStack(Material.GOLDEN_APPLE));
            nM2.cga = l2;
        }
    }

    private void aa(Player player, nM nM2, long l2) {
        this.r(player, Material.GOLDEN_APPLE);
        nM2.cfB = l2;
        pZ.bv(player);
        player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1));
        player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0));
        this.a(player.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.8f, 1.0f);
        if (nM2.cgW != 1) {
            this.ag(player, nM2);
        }
        nM2.cfY = false;
        ++nM2.cgb;
    }

    private void ab(Player player, nM nM2) {
        nM2.cfY = false;
        ++nM2.cgb;
        nM2.cga = 0L;
    }

    private boolean as(Player player, Player player2) {
        if (player == null || player2 == null || player.getWorld() != player2.getWorld()) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        if (Math.abs(location.getY() - location2.getY()) > 1.1 || this.h(location, location2) > 2.95 || !this.ba(player, player2)) {
            return false;
        }
        return this.h(location, 24.0) != null && this.h(location2, 24.0) != null;
    }

    private boolean d(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        Location location;
        if (nM2.cgt != null) {
            return this.e(ud2, player, player2, nM2, l2, bl2);
        }
        if (!bl2 || nM2.cfH || player.isGliding() || nM2.cfY || l2 < nM2.cgc || nM2.cgW != 0 || nM2.cfF == 2 || nM2.cfF == 5 || nM2.cfF == 6) {
            this.ah(nM2);
            return false;
        }
        Location location2 = player.getLocation();
        Location location3 = player2.getLocation();
        double d2 = this.h(location2, location3);
        double d3 = Math.abs(location3.getY() - location2.getY());
        if (d2 <= 3.3000000000000003 && d3 <= 0.8) {
            this.ah(nM2);
            return false;
        }
        tR tR2 = this.h(location2, 24.0);
        if (tR2 == null) {
            this.ah(nM2);
            return false;
        }
        if (nM2.cgq == null || nM2.cgq.getWorld() != location2.getWorld() || this.e(nM2.cgq, location2) >= 0.16) {
            nM2.cgq = location2.clone();
            nM2.cgr = l2;
            return false;
        }
        if (nM2.cgr <= 0L) {
            nM2.cgr = l2;
            return false;
        }
        if (l2 - nM2.cgr < 700L) {
            return false;
        }
        boolean bl3 = tR2.NG() >= 9.0 && nM2.uG() && nM2.uE() && !nM2.cgf && this.bG(player) && this.k(player, Material.WIND_CHARGE);
        Location location4 = location = bl3 ? this.g(location2, location3, tR2.NG()) : null;
        if (location != null) {
            this.a(ud2, player, nM2, location, l2, true);
            return this.e(ud2, player, player2, nM2, l2, bl2);
        }
        location = this.e(location2, location3, tR2.NG());
        if (location == null) {
            nM2.cgr = l2 - 700L + 350L;
            return false;
        }
        this.a(ud2, player, nM2, location, l2, false);
        return this.e(ud2, player, player2, nM2, l2, bl2);
    }

    private void a(ud ud2, Player player, nM nM2, Location location, long l2, boolean bl2) {
        ++nM2.cgd;
        nM2.cfF = 0;
        nM2.cfE = 0L;
        nM2.cge = false;
        nM2.cfW = false;
        nM2.cgh = false;
        nM2.cgs = player.getLocation().clone();
        nM2.cgt = location.clone();
        nM2.cgu = l2;
        nM2.cgv = l2 + (bl2 ? 9000L : 7000L);
        nM2.cgw = 0L;
        nM2.cgx = 0L;
        nM2.cgy = bl2;
        this.ah(nM2);
        this.ab(player, nM2);
        this.ai(player, nM2);
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        if (!bl2) {
            this.am(player, nM2);
            this.ag(player, nM2);
        }
    }

    private boolean e(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        Location location = nM2.cgt;
        if (location == null || location.getWorld() == null || player.getWorld() != location.getWorld()) {
            this.a(ud2, player, nM2, bl2);
            return false;
        }
        if (nM2.cgy) {
            return this.g(ud2, player, player2, nM2, l2, bl2);
        }
        return this.f(ud2, player, player2, nM2, l2, bl2);
    }

    private boolean f(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        Object object;
        boolean bl3;
        Location location = player.getLocation();
        Location location2 = nM2.cgt;
        boolean bl4 = this.h(location, 24.0) == null;
        boolean bl5 = bl3 = this.h(location, location2) <= 1.15;
        if (bl4 || bl3) {
            this.a(ud2, player, nM2, bl2);
            return false;
        }
        if (l2 >= nM2.cgv) {
            Location location3;
            object = this.h(location, 24.0);
            Location location4 = location3 = object == null ? null : this.e(location, player2.getLocation(), ((tR)object).NG());
            if (location3 == null) {
                this.a(ud2, player, nM2, bl2);
                return false;
            }
            nM2.cgs = location.clone();
            nM2.cgt = location3;
            nM2.cgv = l2 + 7000L;
            nM2.cgx = 0L;
            location2 = location3;
        }
        if (!bl2) {
            this.ai(ud2);
            return true;
        }
        player.setGravity(true);
        player.setSprinting(true);
        this.bI(player);
        this.ag(player, nM2);
        object = ud2.NX();
        this.ai(ud2);
        if (!object.isNavigating() || l2 >= nM2.cgx) {
            this.b((uf)object);
            object.setTarget(location2.clone());
            nM2.cgx = l2 + 450L;
        }
        return true;
    }

    private boolean g(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        Location location = nM2.cgt;
        if (nM2.cgw <= 0L) {
            if (this.ai(player, nM2, l2) && this.b(player, nM2, location, l2)) {
                return true;
            }
            if (l2 - nM2.cgu <= 1400L) {
                this.n(player, location);
                return true;
            }
            this.l(ud2, player, player2, nM2, l2);
            return nM2.cgt != null;
        }
        if (bl2) {
            if (l2 - nM2.cgw <= 1400L) {
                this.ac(player, nM2);
                return true;
            }
            this.l(ud2, player, player2, nM2, l2);
            return nM2.cgt != null;
        }
        if (!this.bF(player) || this.ai(player.getInventory().getChestplate())) {
            nM2.cfH = false;
            return true;
        }
        nM2.cfH = true;
        if (!player.isGliding()) {
            try {
                player.setGliding(true);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.af(player, nM2, l2);
        this.ab(player, nM2, l2);
        return true;
    }

    private boolean b(Player player, nM nM2, Location location, long l2) {
        if (!this.aj(player, nM2, l2)) {
            return false;
        }
        this.n(player, location);
        if (!this.a(player, nM2, l2, player.getLocation().getDirection().multiply(0.92))) {
            this.am(player, nM2);
            return false;
        }
        nM2.cgw = l2;
        nM2.cfJ = nM2.cfI = player.getLocation().getY();
        nM2.cfH = true;
        nM2.cfF = 3;
        nM2.cfE = nM2.cgv;
        long l3 = nM2.cgd;
        this.b(player, nM2, l3, 1L);
        this.ac(player, nM2);
        this.a(player.getLocation(), Sound.ENTITY_WIND_CHARGE_WIND_BURST, 1.0f, 0.85f);
        return true;
    }

    private void n(Player player, Location location) {
        player.setRotation(this.ag(player.getLocation(), location), 82.0f);
    }

    private void ac(Player player, nM nM2) {
        Location location = nM2.cgt;
        Location location2 = nM2.cgs;
        if (location == null || location2 == null) {
            return;
        }
        Location location3 = location.clone();
        location3.setY(Math.max(location3.getY() + 3.5, location2.getY() + 4.8));
        this.o(player, location3);
    }

    private void ab(Player player, nM nM2, long l2) {
        Location location = nM2.cgt;
        Location location2 = nM2.cgs;
        if (location == null || location2 == null) {
            return;
        }
        boolean bl2 = this.h(player.getLocation(), 24.0) == null;
        Location location3 = location.clone();
        if (!bl2 && l2 < nM2.cgv) {
            location3.setY(Math.max(location.getY() + 3.5, location2.getY() + 4.8));
            this.o(player, location3);
            return;
        }
        double d2 = this.h(player.getLocation(), location);
        location3.setY(location.getY() + (d2 > 4.0 ? 0.9 : 0.15));
        this.p(player, location3);
    }

    private void l(ud ud2, Player player, Player player2, nM nM2, long l2) {
        Location location;
        this.am(player, nM2);
        this.ag(player, nM2);
        nM2.cfH = false;
        nM2.cfF = 0;
        nM2.cfE = 0L;
        tR tR2 = this.h(player.getLocation(), 24.0);
        Location location2 = location = tR2 == null ? null : this.e(player.getLocation(), player2.getLocation(), tR2.NG());
        if (location == null) {
            this.a(ud2, player, nM2, this.aj(player, nM2));
            return;
        }
        nM2.cgs = player.getLocation().clone();
        nM2.cgt = location;
        nM2.cgu = l2;
        nM2.cgv = l2 + 7000L;
        nM2.cgw = 0L;
        nM2.cgx = 0L;
        nM2.cgy = false;
    }

    private void a(ud ud2, Player player, nM nM2, boolean bl2) {
        ++nM2.cgd;
        ud2.NX().cancelNavigation();
        this.ag(nM2);
        if (bl2) {
            this.am(player, nM2);
            this.ag(player, nM2);
            nM2.cfF = 0;
            nM2.cfE = 0L;
        }
    }

    private void b(uf uf2) {
        uf2.getDefaultParameters().pathfinderType(um.MINECRAFT);
        uf2.getDefaultParameters().straightLineTargetingDistance(0.0f);
        uf2.getDefaultParameters().baseSpeed(1.0f);
        uf2.getDefaultParameters().distanceMargin(1.15);
        uf2.getDefaultParameters().pathDistanceMargin(1.15);
        uf2.getDefaultParameters().fallDistance(3);
        uf2.getDefaultParameters().updatePathRate(8);
        uf2.getDefaultParameters().speedModifier(1.35f);
        try {
            uf2.getLocalParameters().straightLineTargetingDistance(0.0f);
            uf2.getLocalParameters().distanceMargin(1.15);
            uf2.getLocalParameters().pathDistanceMargin(1.15);
            uf2.getLocalParameters().fallDistance(3);
            uf2.getLocalParameters().updatePathRate(8);
            uf2.getLocalParameters().speedModifier(1.35f);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void a(uf uf2, boolean bl2) {
        float f2 = bl2 ? 0.58f : 1.15f;
        uf2.getDefaultParameters().pathfinderType(um.MINECRAFT);
        uf2.getDefaultParameters().straightLineTargetingDistance(0.0f);
        uf2.getDefaultParameters().baseSpeed(1.0f);
        uf2.getDefaultParameters().distanceMargin(1.15);
        uf2.getDefaultParameters().pathDistanceMargin(1.15);
        uf2.getDefaultParameters().fallDistance(3);
        uf2.getDefaultParameters().updatePathRate(8);
        uf2.getDefaultParameters().speedModifier(f2);
        try {
            uf2.getLocalParameters().straightLineTargetingDistance(0.0f);
            uf2.getLocalParameters().distanceMargin(1.15);
            uf2.getLocalParameters().pathDistanceMargin(1.15);
            uf2.getLocalParameters().fallDistance(3);
            uf2.getLocalParameters().updatePathRate(8);
            uf2.getLocalParameters().speedModifier(f2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void ag(nM nM2) {
        nM2.cgq = null;
        nM2.cgr = 0L;
        nM2.cgs = null;
        nM2.cgt = null;
        nM2.cgu = 0L;
        nM2.cgv = 0L;
        nM2.cgw = 0L;
        nM2.cgx = 0L;
        nM2.cgy = false;
    }

    private void ah(nM nM2) {
        nM2.cgq = null;
        nM2.cgr = 0L;
    }

    private boolean h(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        long l3 = bl2 ? 1200L : this.aw(nM2);
        long l4 = this.ax(nM2);
        if (!nM2.uF() || !nM2.uG() || nM2.cgf || l2 - nM2.cfx < l3 || l2 - nM2.cfw < l4 || player.getCooldown(Material.ENDER_PEARL) > 0 || player.getCooldown(Material.WIND_CHARGE) > 0 || nM2.cfF == 5) {
            return false;
        }
        if (!(this.k(player, Material.ENDER_PEARL) && this.k(player, Material.WIND_CHARGE) && this.k(player, Material.ELYTRA) && this.k(player, Material.MACE))) {
            return false;
        }
        if (this.l(player, Material.ENDER_PEARL) < 2 && this.l(player, Material.WIND_CHARGE) < 2) {
            return false;
        }
        double d2 = this.h(player.getLocation(), player2.getLocation());
        if (!bl2 && (d2 < 8.0 || d2 > 28.0) || !this.e(player.getLocation(), bl2 ? 16 : 10) || !bl2 && this.u(player2, 5)) {
            return false;
        }
        tQ tQ2 = this.a(player, player2, d2, bl2);
        player.setRotation(tQ2.yaw(), tQ2.pitch());
        Vector vector = player.getLocation().getDirection().normalize();
        Vector vector2 = vector.clone().multiply(1.55);
        if (!this.a(player.getEyeLocation(), vector2, 7) || this.a(player, player2, vector, bl2) == null) {
            return false;
        }
        boolean bl3 = this.aq(nM2);
        long l5 = ++nM2.cgd;
        EnderPearl enderPearl = this.h(player, vector2);
        if (enderPearl == null) {
            return false;
        }
        nM2.cfx = l2;
        nM2.cfF = 5;
        nM2.cfE = l2 + 1800L;
        this.dnq.BD().b((Entity)player, () -> {
            if (!this.ap(player, player2) || player.isDead() || nM2.cgd != l5) {
                if (enderPearl.isValid()) {
                    enderPearl.remove();
                }
                return;
            }
            player.setRotation(tQ2.yaw(), tQ2.pitch());
            long l3 = System.currentTimeMillis();
            if (!this.a(player, nM2, l3, vector.clone().multiply(2.35))) {
                if (enderPearl.isValid()) {
                    enderPearl.remove();
                }
                nM2.cfF = 4;
                nM2.cfE = System.currentTimeMillis() + 900L;
                return;
            }
            this.b(player, nM2, l5, 2L);
        }, 2L);
        this.dnq.BD().b((Entity)player, () -> {
            if (!this.ap(player, player2) || player.isDead() || nM2.cfF != 5 || nM2.cgd != l5) {
                if (enderPearl.isValid()) {
                    enderPearl.remove();
                }
                return;
            }
            if (!bl3) {
                if (enderPearl.isValid()) {
                    enderPearl.remove();
                }
                nM2.cfF = 4;
                nM2.cfE = System.currentTimeMillis() + 900L;
                this.b(player, nM2, l5, 1L);
                return;
            }
            Location location = this.a(player, player2, vector, bl2);
            if (location == null) {
                if (enderPearl.isValid()) {
                    enderPearl.remove();
                }
                nM2.cfF = 4;
                nM2.cfE = System.currentTimeMillis() + 900L;
                return;
            }
            if (enderPearl.isValid()) {
                enderPearl.remove();
            }
            player.teleportAsync(location).whenComplete((bl2, throwable) -> this.dnq.BD().c((Entity)player, () -> {
                if (!(throwable == null && Boolean.TRUE.equals(bl2) && nM2.cgd == l5 && Bukkit.isOwnedByCurrentRegion((Entity)player2) && this.ap(player, player2))) {
                    nM2.cfF = 4;
                    nM2.cfE = System.currentTimeMillis() + 900L;
                    return;
                }
                long l3 = System.currentTimeMillis();
                Location location = player.getLocation().clone();
                if (!this.aj(player, nM2, l3)) {
                    nM2.cfF = 4;
                    nM2.cfE = l3 + 900L;
                    return;
                }
                nM2.cfJ = location.getY();
                nM2.cfI = Math.min(nM2.cfI, location.getY() - 5.0);
                nM2.cfW = false;
                nM2.cfX = 0L;
                nM2.cge = false;
                nM2.cgA = 0L;
                nM2.cfF = 6;
                nM2.cfE = l3 + 5200L;
                if (!this.k(player, player2, nM2, l3)) {
                    this.aw(player, player2);
                }
            }));
        }, 6L);
        return true;
    }

    private boolean j(Player player, Player player2, nM nM2, long l2) {
        if (nM2.cgf || !nM2.cgh && l2 - nM2.cfC < 850L || !this.ai(player, nM2, l2) || !this.e(player.getLocation(), 10)) {
            return false;
        }
        if (!this.aj(player, nM2, l2)) {
            return false;
        }
        long l3 = ++nM2.cgd;
        player.setSprinting(true);
        float f2 = this.ag(player.getLocation(), player2.getLocation());
        player.setRotation(f2, 82.0f);
        if (!this.a(player, nM2, l2, player.getLocation().getDirection().multiply(0.92))) {
            this.am(player, nM2);
            nM2.cgh = this.bG(player);
            return false;
        }
        nM2.cgh = false;
        if (nM2.cgA > l2) {
            nM2.cgA = Math.max(nM2.cgA, l2 + 7000L);
        }
        nM2.cfI = player.getLocation().getY();
        Vector vector = this.af(player.getLocation(), player2.getLocation());
        Vector vector2 = vector.clone().multiply(0.9);
        vector2.setY(0.42);
        this.j(player, vector2);
        nM2.cfF = 3;
        nM2.cfE = l2 + 4800L;
        this.c(nM2, l2);
        this.b(player, nM2, l3, 1L);
        this.dnq.BD().b((Entity)player, () -> {
            if (!this.ap(player, player2) || player.isDead() || nM2.cgd != l3 || !nM2.cfH || !this.bF(player)) {
                return;
            }
            this.au(player, player2);
            if (!this.bH(player)) {
                try {
                    player.setGliding(true);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }, 1L);
        this.dnq.BD().b((Entity)player, () -> this.b(player, player2, nM2, l3, 0), 8L);
        this.a(player.getLocation(), Sound.ENTITY_WIND_CHARGE_WIND_BURST, 1.0f, 0.85f);
        return true;
    }

    static int aB(boolean bl2) {
        return bl2 ? 20 : 50;
    }

    private boolean ai(nM nM2) {
        return nM2.uG() && ThreadLocalRandom.current().nextInt(100) < tL.aB(nM2.uL());
    }

    private boolean k(Player player, Player player2, nM nM2, long l2) {
        if (!(this.bN(player2) && this.ai(nM2) && this.bF(player))) {
            return false;
        }
        Vector vector = tL.r(player2.getEyeLocation().getDirection());
        int n2 = this.c(player, player2, vector);
        if (n2 == 0) {
            return false;
        }
        nM2.cgM = true;
        nM2.cgN = player2.getUniqueId();
        nM2.cgO = n2;
        nM2.cgT = vector;
        nM2.cgQ = l2;
        nM2.cgR = 0L;
        nM2.cgS = l2 + 3200L;
        nM2.cgJ = 3;
        nM2.cgK = 0;
        nM2.cge = false;
        nM2.cgU = ThreadLocalRandom.current().nextInt(100) < 38;
        nM2.cgV = false;
        double d2 = tL.d(player.getLocation().toVector().subtract(player2.getLocation().toVector()), vector);
        nM2.cgP = d2 >= 1.15 ? 2 : 1;
        Location location = this.a(player2, vector, n2, nM2.cgP == 1);
        this.a(player, player2, nM2, location);
        return true;
    }

    private boolean h(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        boolean bl3;
        double d2;
        Location location;
        if (!nM2.cgM || nM2.cgN == null || !nM2.cgN.equals(player2.getUniqueId()) || l2 >= nM2.cgS || nM2.cfF != 6 || nM2.cgT == null || qi.g1(player)) {
            this.aj(nM2);
            return false;
        }
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        if (bl2) {
            this.aj(nM2);
            return false;
        }
        if (!this.bF(player) || this.ai(player.getInventory().getChestplate())) {
            this.aj(nM2);
            return false;
        }
        nM2.cfH = true;
        if (!player.isGliding()) {
            try {
                player.setGliding(true);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        Vector vector = tL.r(nM2.cgT);
        Vector vector2 = player.getLocation().toVector().subtract(player2.getLocation().toVector());
        double d3 = tL.d(vector2, vector);
        double d4 = player.getLocation().distance(player2.getLocation());
        if (nM2.cgP == 1) {
            location = this.a(player2, vector, nM2.cgO, true);
            d2 = this.h(player.getLocation(), location);
            double d5 = player.getLocation().getY() - player2.getLocation().getY();
            if (d3 >= 1.15 && (d2 <= 1.6 || d5 <= 4.2)) {
                nM2.cgP = 2;
            } else {
                this.a(player, player2, nM2, location);
                return true;
            }
        }
        if (nM2.cgP == 2) {
            if (nM2.cgU && !nM2.cgV && d3 <= 0.9 && d3 >= -0.15 && d4 <= 3.15) {
                this.a(player, this.dnq.BE().Cn().Ch(), false);
                this.o(player, player2.getEyeLocation());
                player.swingMainHand();
                nM2.cgV = true;
            }
            if (d3 <= -0.45 && d4 <= 2.65) {
                nM2.cgP = 3;
                nM2.cgR = l2;
            } else {
                location = this.a(player2, vector, nM2.cgO, false);
                this.a(player, player2, nM2, location);
                return true;
            }
        }
        if (nM2.cgP != 3) {
            this.aj(nM2);
            return false;
        }
        if (l2 - nM2.cgR > 550L) {
            this.aj(nM2);
            return false;
        }
        boolean bl4 = bl3 = !this.dnq.BF().Dc().a(player2, (LivingEntity)player);
        if (bl3 && d4 <= this.bD(player) + 0.08 && player.getVelocity().getY() < -0.08) {
            this.b(player, player2, nM2, true);
            this.k(player, player2, nM2);
            d2 = this.b(player, nM2, true);
            if (!this.dnq.BF().Dc().a(player2, (LivingEntity)player) && d2 >= 0.75 && this.j(player, player2, nM2)) {
                this.aj(nM2);
                this.i(player, player2, nM2, l2, this.g(player, player2, nM2));
                return true;
            }
        }
        this.av(player, player2);
        return true;
    }

    private int c(Player player, Player player2, Vector vector) {
        double d2;
        boolean bl2 = this.a(player, player2, vector, -1);
        boolean bl3 = this.a(player, player2, vector, 1);
        if (!bl2 && !bl3) {
            return 0;
        }
        if (bl2 != bl3) {
            return bl2 ? -1 : 1;
        }
        Location location = this.a(player2, vector, -1, true);
        Location location2 = this.a(player2, vector, 1, true);
        double d3 = player.getLocation().distanceSquared(location);
        if (Math.abs(d3 - (d2 = player.getLocation().distanceSquared(location2))) > 0.25) {
            return d3 < d2 ? -1 : 1;
        }
        return ThreadLocalRandom.current().nextBoolean() ? -1 : 1;
    }

    private Location a(Player player, Vector vector, int n2, boolean bl2) {
        Location location = player.getLocation().clone();
        Vector vector2 = bl2 ? tL.a(vector, n2) : tL.b(vector, n2);
        location.add(vector2);
        location.setY(player.getLocation().getY() + (bl2 ? 2.55 : 0.2));
        return location;
    }

    static Vector a(Vector vector, int n2) {
        Vector vector2 = tL.r(vector);
        return vector2.clone().multiply(2.35).add(tL.c(vector2, n2));
    }

    static Vector b(Vector vector, int n2) {
        Vector vector2 = tL.r(vector);
        return vector2.clone().multiply(-1.25).add(tL.c(vector2, n2));
    }

    private static Vector c(Vector vector, int n2) {
        return new Vector(-vector.getZ(), 0.0, vector.getX()).multiply(n2 < 0 ? -0.72 : 0.72);
    }

    static double d(Vector vector, Vector vector2) {
        if (vector == null) {
            return 0.0;
        }
        Vector vector3 = vector.clone();
        vector3.setY(0.0);
        return vector3.dot(tL.r(vector2));
    }

    private static Vector r(Vector vector) {
        Vector vector2 = vector == null ? new Vector(0.0, 0.0, 1.0) : vector.clone();
        vector2.setY(0.0);
        if (vector2.lengthSquared() < 1.0E-6) {
            vector2.setZ(1.0);
        }
        return vector2.normalize();
    }

    private boolean a(Player player, Player player2, Vector vector, int n2) {
        Location location = this.a(player2, vector, n2, true);
        Location location2 = this.a(player2, vector, n2, false);
        if (!this.ar(location) || !this.ar(location2)) {
            return false;
        }
        Location location3 = player.getLocation().clone().add(0.0, 0.9, 0.0);
        Location location4 = location.clone().add(0.0, 0.9, 0.0);
        Location location5 = location2.clone().add(0.0, 0.9, 0.0);
        return this.x(location3, location4) && this.x(location4, location5);
    }

    private void a(Player player, Player player2, nM nM2, Location location) {
        tM tM2 = this.b(nM2, true);
        Location location2 = player.getLocation();
        double d2 = Math.max(0.1, player.getEyeLocation().getY() - location2.getY());
        tP tP2 = tL.a(location2.toVector(), player.getVelocity(), location2.getYaw(), location2.getPitch(), location.toVector(), this.ae(player2, nM2), d2, Math.max(0.4, player2.getBoundingBox().getHeight()), tM2.Nx(), tM2.Ny());
        this.a(player, tP2, tM2);
    }

    private boolean x(Location location, Location location2) {
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 0.1) {
            return true;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), d2, FluidCollisionMode.NEVER, true);
        return rayTraceResult == null || rayTraceResult.getHitBlock() == null;
    }

    private void aj(nM nM2) {
        nM2.cgM = false;
        nM2.cgN = null;
        nM2.cgO = 0;
        nM2.cgP = 0;
        nM2.cgQ = 0L;
        nM2.cgR = 0L;
        nM2.cgS = 0L;
        nM2.cgT = null;
        nM2.cgU = false;
        nM2.cgV = false;
        if (nM2.cgJ == 3) {
            nM2.cgJ = 0;
        }
    }

    private boolean a(Player player, Player player2, nM nM2, long l2, double d2) {
        boolean bl2;
        if (!nM2.cgf) {
            return false;
        }
        if (d2 >= 8.0 && this.l(player, player2, nM2, l2)) {
            return true;
        }
        boolean bl3 = bl2 = l2 - nM2.cfK >= 1400L;
        if (bl2) {
            nM2.cfK = l2;
        }
        return bl2 && nM2.uE() && d2 >= 3.0 && d2 <= 8.0 && ThreadLocalRandom.current().nextInt(100) < 28 && this.m(player, player2, nM2, l2);
    }

    private boolean l(Player player, Player player2, nM nM2, long l2) {
        if (!nM2.uF() || l2 - nM2.cfx < this.aw(nM2) || player.getCooldown(Material.ENDER_PEARL) > 0 || !this.k(player, Material.ENDER_PEARL)) {
            return false;
        }
        Location location = this.d(player2, 0.65).add(0.0, 0.35, 0.0);
        Vector vector = location.toVector().subtract(player.getEyeLocation().toVector());
        double d2 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d2 < 0.1) {
            return false;
        }
        Vector vector2 = new Vector(vector.getX(), 0.0, vector.getZ()).normalize().multiply(Math.min(1.55, 1.0 + d2 * 0.035));
        vector2.setY(Math.max(0.18, Math.min(0.72, 0.22 + vector.getY() * 0.06 + d2 * 0.012)));
        this.j(player, vector2);
        EnderPearl enderPearl = this.h(player, vector2);
        if (enderPearl == null) {
            return false;
        }
        nM2.cfx = l2;
        nM2.cfF = 4;
        nM2.cfE = l2 + 1400L;
        long l3 = ++nM2.cgd;
        this.b(player, nM2, l3, 2L);
        return true;
    }

    private boolean m(Player player, Player player2, nM nM2, long l2) {
        if (l2 - nM2.cfw < this.av(nM2) || !this.k(player, Material.WIND_CHARGE) || !this.e(player.getLocation(), 6)) {
            return false;
        }
        player.setRotation(this.ag(player.getLocation(), player2.getLocation()), 90.0f);
        if (!this.a(player, nM2, l2, new Vector(0.0, -0.92, 0.0))) {
            return false;
        }
        nM2.cfJ = player.getLocation().getY();
        nM2.cge = false;
        nM2.cfF = 1;
        nM2.cfE = l2 + 2200L;
        this.c(nM2, l2);
        return true;
    }

    private void b(Player player, Player player2, nM nM2, long l2, int n2) {
        boolean bl2;
        if (!this.ap(player, player2) || player.isDead() || nM2.cgd != l2 || nM2.cfF != 3 || !nM2.cfH || !this.bF(player)) {
            return;
        }
        long l3 = System.currentTimeMillis();
        if (this.aj(player, nM2)) {
            if (n2 < 22 && l3 - nM2.cfC <= 1400L) {
                this.au(player, player2);
                this.dnq.BD().b((Entity)player, () -> this.b(player, player2, nM2, l2, n2 + 1), 1L);
                return;
            }
            this.am(player, nM2);
            nM2.cgh = this.bG(player);
            nM2.cfF = 4;
            nM2.cfE = l3 + 500L;
            return;
        }
        if (!player.isGliding()) {
            try {
                player.setGliding(true);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.af(player, nM2, l3);
        double d2 = Math.max(0.0, player.getLocation().getY() - nM2.cfI);
        boolean bl3 = l3 < nM2.cgA;
        boolean bl4 = d2 >= (bl3 ? 3.0 : 7.0) || d2 >= (bl3 ? 2.5 : 5.5) && player.getVelocity().getY() <= 0.08 || n2 >= (bl3 ? 10 : 18) ? true : (bl2 = false);
        if (bl2 && this.h(player, player2, nM2, l3, true)) {
            return;
        }
        if (n2 >= 40) {
            nM2.cfF = 4;
            nM2.cfE = l3 + 900L;
            return;
        }
        this.au(player, player2);
        this.dnq.BD().b((Entity)player, () -> this.b(player, player2, nM2, l2, n2 + 1), 3L);
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2, double d2) {
        if (bl2) {
            if (nM2.cfF == 3 && l2 - nM2.cfC <= 1400L) {
                try {
                    player.setGliding(false);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                this.ai(ud2);
                ud2.NX().cancelNavigation();
                return;
            }
            ItemStack itemStack = player.getInventory().getChestplate();
            nM2.cgh = nM2.uG() && itemStack != null && itemStack.getType() == Material.ELYTRA && !this.ai(itemStack);
            this.am(player, nM2);
            nM2.cfF = 4;
            nM2.cfE = l2 + 650L;
            return;
        }
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        if (!this.bF(player)) {
            try {
                player.setGliding(false);
            }
            catch (Exception exception) {
                // empty catch block
            }
            nM2.cfH = false;
            return;
        }
        if (!player.isGliding() && !bl2) {
            try {
                player.setGliding(true);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private void a(Player player, nM nM2, long l2, boolean bl2) {
        if (nM2.cfF == 5 && l2 > nM2.cfE) {
            ++nM2.cgd;
            nM2.cfF = 4;
            nM2.cfE = l2 + 500L;
            nM2.cge = false;
        }
        if (!bl2 && this.bF(player) && !this.ai(player.getInventory().getChestplate())) {
            nM2.cfH = true;
            return;
        }
        if (!this.bF(player) && nM2.cfH) {
            nM2.cfH = false;
        }
    }

    private boolean b(Player player, nM nM2, long l2, boolean bl2) {
        boolean bl3;
        boolean bl4 = bl3 = nM2.cge && l2 - nM2.cfy >= 0L && l2 - nM2.cfy <= 175L;
        if (!bl3) {
            ++nM2.cgd;
        }
        nM2.cfF = 0;
        nM2.cfE = 0L;
        nM2.cfG = 0;
        nM2.cge = false;
        nM2.cfW = false;
        nM2.cfX = 0L;
        if (!nM2.cgM && nM2.cgJ == 2) {
            nM2.cgJ = 0;
            nM2.cgK = 0;
        }
        nM2.cgH = bl2 ? l2 + 4500L : 0L;
        nM2.cgA = bl2 ? 0L : l2 + 7000L;
        nM2.cgh = !bl2 && nM2.uG() && nM2.uE() && !nM2.cgf && this.bG(player);
        this.am(player, nM2);
        this.ag(player, nM2);
        player.setFallDistance(0.0f);
        return bl3;
    }

    private boolean d(Player player, Player player2, nM nM2, long l2, double d2, double d3) {
        boolean bl2;
        boolean bl3;
        boolean bl4 = bl3 = nM2.cfF == 0 || nM2.cfF == 4 || nM2.cfF == 1 || nM2.cfF == 3 && l2 >= nM2.cfE || nM2.cfF == 6 && l2 >= nM2.cfE;
        if (!bl3) {
            return false;
        }
        nM2.cge = false;
        boolean bl5 = bl2 = l2 < nM2.cgA;
        if (this.h(player, player2, nM2, l2, true)) {
            return true;
        }
        if (d2 >= 1.0 && d3 <= 11.0) {
            nM2.cfF = 6;
            nM2.cfE = l2 + 2400L;
            this.av(player, player2);
            if (player.getVelocity().getY() < -0.08 && this.j(player, player2, nM2)) {
                if (this.w(player, player2, nM2, l2)) {
                    if (!nM2.uL()) {
                        this.s(player, player2, nM2, l2);
                    }
                } else {
                    this.i(player, player2, nM2, l2, this.g(player, player2, nM2));
                }
            }
            return true;
        }
        if (player.getVelocity().getY() < -0.12) {
            this.at(player, player2);
            return true;
        }
        if (bl2) {
            this.au(player, player2);
            return true;
        }
        return false;
    }

    private void at(Player player, Player player2) {
        Location location = this.b(player, player2, 0.45, 0.35);
        location.setY(Math.min(location.getY(), player.getEyeLocation().getY() - 0.75));
        this.p(player, location);
    }

    private void au(Player player, Player player2) {
        Location location = this.b(player, player2, 1.1, 9.0);
        this.o(player, location);
    }

    private void av(Player player, Player player2) {
        nM nM2 = this.bO(player);
        tM tM2 = this.b(nM2, true);
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d2 = Math.max(0.1, player.getEyeLocation().getY() - location.getY());
        double d3 = Math.max(0.4, player2.getBoundingBox().getHeight());
        tP tP2 = tL.a(location.toVector(), player.getVelocity(), location.getYaw(), location.getPitch(), location2.toVector(), this.ae(player2, nM2), d2, d3, tM2.Nx(), tM2.Ny());
        this.a(player, tP2, tM2);
    }

    private void aw(Player player, Player player2) {
        Location location = this.c(player, player2, 0.52);
        this.p(player, location);
    }

    private Location c(Player player, Player player2, double d2) {
        double d3 = this.h(player.getLocation(), player2.getLocation());
        double d4 = Math.max(0.08, player.getVelocity().clone().setY(0.0).length());
        double d5 = Math.min(1.35, Math.max(d2, d3 * 0.08 / d4));
        double d6 = d3 > 4.0 ? 0.22 : (d3 > 2.0 ? 0.28 : 0.35);
        double d7 = d3 > 3.0 ? 0.56 : 0.72;
        return this.a(player, player2, d5, d7, d6);
    }

    static tP a(Vector vector, Vector vector2, float f2, float f3, Vector vector3, Vector vector4, double d2, double d3, float f4, float f5) {
        Vector vector5 = vector4 == null ? new Vector() : vector4.clone();
        vector5.setY(Math.max(-0.25, Math.min(0.25, vector5.getY())));
        tL.e(vector5, 0.48);
        double d4 = Double.POSITIVE_INFINITY;
        double d5 = Double.POSITIVE_INFINITY;
        float f6 = f2;
        float f7 = f3;
        int n2 = 1;
        for (int i2 = 0; i2 < 5; ++i2) {
            int n3 = switch (i2) {
                case 1 -> 7;
                case 2 -> 13;
                case 3 -> 19;
                case 4 -> 26;
                default -> 0;
            };
            double d6 = vector3.getX() + vector5.getX() * (double)n3;
            double d7 = vector3.getZ() + vector5.getZ() * (double)n3;
            double d8 = d6 - vector.getX();
            double d9 = d7 - vector.getZ();
            float f8 = (float)Math.toDegrees(Math.atan2(-d8, d9));
            block20: for (int i3 = 0; i3 < 12; ++i3) {
                float f9 = switch (i3) {
                    case 0 -> -20.0f;
                    case 1 -> -10.0f;
                    case 2 -> 0.0f;
                    case 3 -> 10.0f;
                    case 4 -> 20.0f;
                    case 5 -> 30.0f;
                    case 6 -> 40.0f;
                    case 7 -> 50.0f;
                    case 8 -> 60.0f;
                    case 9 -> 70.0f;
                    case 10 -> 80.0f;
                    default -> 88.0f;
                };
                double d10 = vector.getX();
                double d11 = vector.getY();
                double d12 = vector.getZ();
                double d13 = vector2.getX();
                double d14 = vector2.getY();
                double d15 = vector2.getZ();
                float f10 = f2;
                float f11 = f3;
                for (int i4 = 1; i4 <= 30; ++i4) {
                    double d16;
                    f10 += tL.f(tL.s(f8 - f10), f4);
                    f11 += tL.f(f9 - f11, f5);
                    f11 = Math.max(-90.0f, Math.min(90.0f, f11));
                    double d17 = Math.toRadians(f10);
                    double d18 = Math.toRadians(f11);
                    double d19 = Math.cos(d18);
                    double d20 = -Math.sin(d17) * d19;
                    double d21 = Math.cos(d17) * d19;
                    double d22 = Math.sqrt(d20 * d20 + d21 * d21);
                    double d23 = Math.sqrt(d13 * d13 + d15 * d15);
                    double d24 = d19 * d19;
                    if ((d14 += 0.08 * (-1.0 + d24 * 0.75)) < 0.0 && d22 > 1.0E-8) {
                        d16 = d14 * -0.1 * d24;
                        d13 += d20 * d16 / d22;
                        d14 += d16;
                        d15 += d21 * d16 / d22;
                    }
                    if (f11 < 0.0f && d22 > 1.0E-8) {
                        d16 = d23 * -Math.sin(d18) * 0.04;
                        d13 += -d20 * d16 / d22;
                        d14 += d16 * 3.2;
                        d15 += -d21 * d16 / d22;
                    }
                    if (d22 > 1.0E-8) {
                        d13 += (d20 / d22 * d23 - d13) * 0.1;
                        d15 += (d21 / d22 * d23 - d15) * 0.1;
                    }
                    d11 += (d14 *= (double)0.98f);
                    d16 = vector3.getX() + vector5.getX() * (double)i4;
                    double d25 = vector3.getY() + vector5.getY() * (double)i4;
                    double d26 = vector3.getZ() + vector5.getZ() * (double)i4;
                    double d27 = (d10 += (d13 *= (double)0.99f)) - d16;
                    double d28 = (d12 += (d15 *= (double)0.99f)) - d26;
                    double d29 = Math.sqrt(d27 * d27 + d28 * d28);
                    double d30 = d11 + d2;
                    double d31 = Math.max(0.0, Math.max(d25 - d30, d30 - (d25 + d3)));
                    double d32 = Math.abs(d29 - 0.55);
                    double d33 = d32 * d32 + d31 * d31 * 1.25 + (d14 > -0.08 ? 0.2 : 0.0) + (double)i4 * 5.0E-4;
                    if (d33 < d4) {
                        d4 = d33;
                        f6 = f8;
                        f7 = f9;
                        n2 = i4;
                        d5 = Math.sqrt(d29 * d29 + d31 * d31);
                    }
                    if (d11 <= d25 + 0.02 && i4 > 2) continue block20;
                }
            }
        }
        return new tP(f6, f7, n2, d5);
    }

    private void a(Player player, tP tP2, tM tM2) {
        Location location = player.getLocation();
        float f2 = tL.s(tP2.yaw() - location.getYaw());
        float f3 = tP2.pitch() - location.getPitch();
        float f4 = location.getYaw() + tL.f(f2, tM2.Nx());
        float f5 = location.getPitch() + tL.f(f3, tM2.Ny());
        player.setRotation(f4, Math.max(-90.0f, Math.min(90.0f, f5)));
    }

    private static Vector e(Vector vector, double d2) {
        double d3 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d3 > d2 && d3 > 1.0E-4) {
            double d4 = d2 / d3;
            vector.setX(vector.getX() * d4);
            vector.setZ(vector.getZ() * d4);
        }
        return vector;
    }

    private void ad(Player player, nM nM2) {
        if (player == null || nM2 == null) {
            return;
        }
        Location location = player.getLocation();
        int n2 = this.bA(player);
        if (!player.getUniqueId().equals(nM2.cfS) || nM2.cfT == null || nM2.cfT.getWorld() != location.getWorld() || n2 <= nM2.cfV) {
            if (!player.getUniqueId().equals(nM2.cfS) || nM2.cfT == null || nM2.cfT.getWorld() != location.getWorld()) {
                nM2.cfU = new Vector();
            }
            nM2.cfS = player.getUniqueId();
            nM2.cfT = location.clone();
            nM2.cfV = n2;
            return;
        }
        int n3 = n2 - nM2.cfV;
        Vector vector = tL.a(nM2.cfT.toVector(), location.toVector(), n3, player.getVelocity());
        double d2 = 1.0 - Math.pow(0.28, Math.min(4, n3));
        Vector vector2 = nM2.cfU == null ? new Vector() : nM2.cfU;
        Vector vector3 = vector2.clone().multiply(1.0 - d2).add(vector.clone().multiply(d2));
        vector3.setY(Math.max(-0.25, Math.min(0.25, vector3.getY())));
        tL.e(vector3, 0.48);
        nM2.cfU = vector3;
        nM2.cfT = location.clone();
        nM2.cfV = n2;
    }

    private Vector ae(Player player, nM nM2) {
        this.ad(player, nM2);
        if (nM2 == null || nM2.cfU == null) {
            return player == null ? new Vector() : player.getVelocity().clone();
        }
        return nM2.cfU.clone();
    }

    static Vector a(Vector vector, Vector vector2, int n2, Vector vector3) {
        if (vector == null || vector2 == null || n2 <= 0) {
            return vector3 == null ? new Vector() : vector3.clone();
        }
        Vector vector4 = vector2.clone().subtract(vector).multiply(1.0 / (double)n2);
        Vector vector5 = vector3 == null ? new Vector() : vector3.clone();
        double d2 = vector4.clone().setY(0.0).length();
        double d3 = vector5.clone().setY(0.0).length();
        if (d2 > 0.85 || Math.abs(vector4.getY()) > 1.25) {
            vector4 = vector5;
        } else if (d2 < 0.015 && d3 > 0.03) {
            vector4.setX(vector5.getX());
            vector4.setZ(vector5.getZ());
        }
        if (Math.abs(vector5.getY()) > Math.abs(vector4.getY()) && Math.abs(vector5.getY()) <= 1.25) {
            vector4.setY(vector5.getY());
        }
        vector4.setY(Math.max(-0.25, Math.min(0.25, vector4.getY())));
        return tL.e(vector4, 0.48);
    }

    private int bA(Player player) {
        try {
            return Bukkit.getCurrentTick();
        }
        catch (Throwable throwable) {
            return player.getTicksLived();
        }
    }

    private void ak(nM nM2) {
        nM2.cfS = null;
        nM2.cfT = null;
        nM2.cfU = new Vector();
        nM2.cfV = Integer.MIN_VALUE;
    }

    private Location b(Player player, Player player2, double d2, double d3) {
        Location location = this.d(player2, 0.55);
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() < 0.04) {
            vector = player2.getLocation().getDirection();
            vector.setY(0.0);
        }
        if (vector.lengthSquared() < 0.04) {
            vector = new Vector(1.0, 0.0, 0.0);
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        if ((player.getUniqueId().getLeastSignificantBits() & 1L) == 0L) {
            vector2.multiply(-1.0);
        }
        return location.add(vector2.multiply(Math.max(d2, 0.65))).add(0.0, d3, 0.0);
    }

    private Location a(Player player, Player player2, double d2, double d3, double d4) {
        return this.d(player2, d2).add(this.ax(player, player2).multiply(d4)).add(0.0, d3, 0.0);
    }

    private Vector ax(Player player, Player player2) {
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() >= 1.0E-5) {
            return vector.normalize();
        }
        Vector vector2 = player2.getLocation().getDirection();
        vector2.setY(0.0);
        if (vector2.lengthSquared() < 0.01) {
            vector2 = new Vector(1.0, 0.0, 0.0);
        }
        vector2.normalize();
        return new Vector(-vector2.getZ(), 0.0, vector2.getX()).normalize();
    }

    private void i(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        boolean bl3;
        double d2;
        boolean bl4;
        boolean bl5;
        boolean bl6 = false;
        boolean bl7 = this.al(nM2);
        boolean bl8 = bl5 = !this.aj(player, nM2) || bl7;
        if (bl5 && !this.bC(player)) {
            return;
        }
        boolean bl9 = bl4 = bl5 && this.bC(player);
        if (!(bl4 || bl6 || bl7 || l2 - nM2.cfy >= this.as(nM2))) {
            return;
        }
        if (bl4 && nM2.cge) {
            return;
        }
        this.k(player, player2, nM2);
        if (!this.j(player, player2, nM2)) {
            return;
        }
        double d3 = this.b(player, nM2, bl7);
        double d4 = d2 = nM2.cfF == 6 || bl6 ? 1.5 : 0.75;
        if (d3 < d2) {
            return;
        }
        if (bl6) {
            bl2 = false;
        }
        if (!this.an(nM2)) {
            this.a(player, player2, nM2, l2, bl2, bl4);
            return;
        }
        this.al(player, nM2);
        if (bl4) {
            nM2.cge = true;
        }
        long l3 = ++nM2.cgd;
        nM2.cfy = l2;
        nM2.cdA = l2;
        this.k(player, player2, nM2);
        double d5 = d3;
        boolean bl10 = bl2;
        boolean bl11 = bl3 = !bl7 && !bl6;
        if (bl3) {
            this.ag(player, nM2);
        }
        if (bl3) {
            this.dnq.BD().b((Entity)player, () -> this.a(player, player2, nM2, d5, bl10, bl6, l3), 1L);
        } else {
            this.a(player, player2, nM2, d5, bl10, bl6, l3);
        }
    }

    private boolean al(nM nM2) {
        return nM2.cfH || nM2.cfF == 3 || nM2.cfF == 6;
    }

    private void a(Player player, Player player2, nM nM2, double d2, boolean bl2, boolean bl3, long l2) {
        if (nM2.cgd != l2 || !this.ap(player, player2)) {
            return;
        }
        if (!bl3 && !this.bC(player)) {
            nM2.cge = false;
            this.ag(player, nM2);
            return;
        }
        this.k(player, player2, nM2);
        if (!this.bF(player) && this.f(player, player2, this.bD(player))) {
            this.a(player, player2, nM2, System.currentTimeMillis(), bl2, l2, d2);
            return;
        }
        if (this.bF(player) || !this.j(player, player2, nM2)) {
            nM2.cge = false;
            this.ag(player, nM2);
            if (!this.bF(player)) {
                this.o(player, player2, nM2, l2);
            }
            return;
        }
        ItemStack itemStack = bl2 ? this.dnq.BE().Cn().Ci() : this.dnq.BE().Cn().Ch();
        this.a(player, itemStack, bl2);
        this.k(player, player2, nM2);
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d2));
        if (bl2 && !this.ao(nM2)) {
            this.a(player, player2, nM2, itemStack, l2);
        } else {
            this.a(player, player2, itemStack, d2, bl2, bl3);
        }
        this.c(nM2, System.currentTimeMillis());
        nM2.cgi = 0L;
        nM2.cgj = 0L;
        nM2.cgk = 0L;
        nM2.cgl = 0L;
        nM2.cfF = bl2 ? 4 : 1;
        nM2.cfE = System.currentTimeMillis() + (bl2 ? 900L : 1500L);
        this.b(player, nM2, l2, 1L);
        if (!bl2 && nM2.uN() && nM2.cfG < this.ar(nM2)) {
            ++nM2.cfG;
            nM2.cfE = System.currentTimeMillis() + 2800L;
            return;
        }
        nM2.cfG = 0;
        this.am(player, nM2);
        this.o(player, player2, nM2, l2);
    }

    private void a(Player player, ItemStack itemStack, boolean bl2) {
        nM nM2;
        ud ud2 = uk.Oa().at((Entity)player);
        nM nM3 = nM2 = ud2 == null ? null : ud2.ah(nM.class);
        if (nM2 != null && nM2.tU()) {
            int n2 = this.f(player, bl2);
            if (n2 >= 0) {
                player.getInventory().setHeldItemSlot(n2);
            }
            return;
        }
        int n3 = bl2 ? 2 : 1;
        player.getInventory().setItem(n3, itemStack);
        player.getInventory().setHeldItemSlot(n3);
        player.getInventory().setItemInMainHand(itemStack);
    }

    private void a(Player player, Player player2, ItemStack itemStack, double d2, boolean bl2, boolean bl3) {
        if (bl2) {
            this.ay(player, player2);
            return;
        }
        double d3 = this.a(player, itemStack, d2);
        if (bl3) {
            this.a(player, player2, itemStack, d2, d3);
            return;
        }
        player.swingMainHand();
        this.b(player, player2, itemStack, d2, d3);
    }

    private void a(Player player, Player player2, nM nM2, ItemStack itemStack, long l2) {
        this.a(player, player2, nM2, itemStack, l2, false);
    }

    private void a(Player player, Player player2, nM nM2, ItemStack itemStack, long l2, boolean bl2) {
        this.ag(player, nM2);
        this.a(player, player2, nM2, bl2, false);
        this.d(player, player2, bl2);
        if (nM2.cgd != l2 || !this.ap(player, player2)) {
            return;
        }
        this.a(player, itemStack, true);
        this.a(player, player2, nM2, bl2, true);
        player.swingMainHand();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(Player player, Player player2, ItemStack itemStack, double d2, double d3) {
        tO tO2 = this.bM(player2);
        try {
            player.swingMainHand();
            this.b(player, player2, itemStack, d2, d3);
        }
        finally {
            this.a(player2, tO2);
        }
    }

    private void b(Player player, Player player2, ItemStack itemStack, double d2, double d3) {
        if (!this.ap(player, player2) || player.isDead()) {
            return;
        }
        double d4 = this.bD(player);
        if (!this.e(player, player2, d4)) {
            this.g(player, player2, d4);
            return;
        }
        if (this.bc(player2, player)) {
            player2.damage(d3, (Entity)player);
            this.bK(player2);
            return;
        }
        player2.setNoDamageTicks(0);
        player2.setLastDamage(0.0);
        player2.damage(d3, (Entity)player);
        player.setFallDistance(0.0f);
        this.g(player2.getLocation(), d2);
        this.b(player, itemStack, d2);
    }

    private boolean a(Player player, Player player2, nM nM2, long l2, boolean bl2, long l3, double d2) {
        double d3;
        Entity entity = this.h(player, player2, this.bD(player));
        if (entity == null || entity.getUniqueId().equals(player2.getUniqueId())) {
            return false;
        }
        double d4 = d3 = nM2.cfF == 6 ? 1.5 : 0.75;
        if (d2 < d3 || !this.bC(player)) {
            this.g(player, player2, this.bD(player));
            return true;
        }
        long l4 = l3 > 0L ? l3 : (nM2.cgd = nM2.cgd + 1L);
        ItemStack itemStack = bl2 ? this.dnq.BE().Cn().Ci() : this.dnq.BE().Cn().Ch();
        this.al(player, nM2);
        this.a(player, itemStack, bl2);
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d2));
        player.swingMainHand();
        double d5 = this.a(player, itemStack, d2);
        this.a(player, entity, itemStack, d2, d5);
        nM2.cge = true;
        nM2.cfy = l2;
        nM2.cdA = l2;
        this.c(nM2, l2);
        nM2.cfF = bl2 ? 4 : 1;
        nM2.cfE = l2 + (bl2 ? 900L : 1500L);
        this.b(player, nM2, l4, 1L);
        if (this.ap(player, player2)) {
            this.o(player, player2, nM2, l4);
        }
        return true;
    }

    private boolean a(Player player, Entity entity, ItemStack itemStack, double d2, double d3) {
        Player player2;
        if (entity == null || !entity.isValid() || entity.getUniqueId().equals(player.getUniqueId())) {
            return false;
        }
        if (entity instanceof Player && this.bc(player2 = (Player)entity, player)) {
            player2.damage(d3, (Entity)player);
            this.bK(player2);
            return false;
        }
        if (!(entity instanceof org.bukkit.entity.Damageable)) {
            return false;
        }
        player2 = (org.bukkit.entity.Damageable)entity;
        if (entity instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity)entity;
            livingEntity.setNoDamageTicks(0);
            try {
                livingEntity.setLastDamage(0.0);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        player2.damage(d3, (Entity)player);
        player.setFallDistance(0.0f);
        this.g(entity.getLocation(), d2);
        this.b(player, itemStack, d2);
        return true;
    }

    private double a(Player player, ItemStack itemStack, double d2) {
        PotionEffect potionEffect;
        double d3 = 6.0;
        if (player.hasPotionEffect(PotionEffectType.STRENGTH) && (potionEffect = player.getPotionEffect(PotionEffectType.STRENGTH)) != null) {
            d3 += 3.0 * (double)(potionEffect.getAmplifier() + 1);
        }
        if (d2 > 1.5) {
            d3 += this.ax(d2);
            int n2 = this.e(itemStack, "density");
            if (n2 > 0) {
                d3 += (double)n2 * 0.5 * d2;
            }
        }
        return Math.max(1.0, d3);
    }

    private void b(Player player, long l2) {
        if (player == null || !nM.ak(player)) {
            return;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 == null || !ud2.o(nM.class)) {
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            return;
        }
        nM2.cdz = Math.max(nM2.cdz, l2);
        nM2.cfL = 0L;
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdK = false;
        nM2.cdJ = 0L;
        this.dnq.BF().Dc().i1(player);
    }

    private void b(Player player, ItemStack itemStack, double d2) {
        int n2 = this.e(itemStack, "wind_burst");
        if (n2 <= 0 || d2 < 1.5 || player.isGliding()) {
            return;
        }
        Vector vector = player.getVelocity().clone();
        vector.setY(1.2 * (double)n2);
        player.setVelocity(vector);
        player.setFallDistance(0.0f);
        player.getWorld().spawnParticle(Particle.GUST_EMITTER_LARGE, player.getLocation(), 1);
        this.a(player.getLocation(), Sound.ENTITY_WIND_CHARGE_WIND_BURST, 1.0f, 1.0f);
    }

    private double ax(double d2) {
        if (d2 <= 3.0) {
            return 4.0 * d2;
        }
        if (d2 <= 8.0) {
            return 12.0 + 2.0 * (d2 - 3.0);
        }
        return 22.0 + (d2 - 8.0);
    }

    private int e(ItemStack itemStack, String string) {
        if (itemStack == null || string == null) {
            return 0;
        }
        try {
            Enchantment enchantment = (Enchantment)Registry.ENCHANTMENT.get(NamespacedKey.minecraft((String)string));
            return enchantment == null ? 0 : itemStack.getEnchantmentLevel(enchantment);
        }
        catch (Exception exception) {
            return 0;
        }
    }

    private void n(Player player, Player player2, nM nM2, long l2) {
        if (l2 - nM2.cfy < this.as(nM2)) {
            return;
        }
        if (!this.ba(player, player2)) {
            return;
        }
        nM2.cfy = l2;
        nM2.cdA = l2;
        this.c(nM2, l2);
        long l3 = ++nM2.cgd;
        this.ag(player, nM2);
        this.m(player, player2, nM2, l2, false);
        this.dnq.BD().b((Entity)player, () -> {
            if (nM2.cgd != l3 || !this.ap(player, player2) || this.h(player.getLocation(), player2.getLocation()) > 2.95) {
                return;
            }
            ItemStack itemStack = this.dnq.BE().Cn().Ci();
            this.a(player, itemStack, true);
            long l3 = System.currentTimeMillis();
            this.m(player, player2, nM2, l3, true);
            if (this.ao(nM2)) {
                this.d(player, player2, true);
            } else {
                this.a(player, player2, nM2, itemStack, l3, true);
            }
            this.b(player, nM2, l3, 1L);
        }, 2L);
    }

    private boolean ay(Player player, Player player2) {
        return this.d(player, player2, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean d(Player player, Player player2, boolean bl2) {
        nM nM2 = this.bO(player);
        this.a(player, player2, nM2, bl2, true);
        double d2 = this.bD(player);
        if (!this.e(player, player2, d2)) {
            this.g(player, player2, d2);
            return false;
        }
        AttributeInstance attributeInstance = player.getAttribute(Attribute.ATTACK_SPEED);
        double d3 = attributeInstance == null ? 0.0 : attributeInstance.getBaseValue();
        try {
            if (attributeInstance != null) {
                attributeInstance.setBaseValue(Math.max(d3, 1024.0));
            }
            player.swingMainHand();
            this.dnq.BF().Db().l(player, player2);
            boolean bl3 = true;
            return bl3;
        }
        finally {
            if (attributeInstance != null) {
                attributeInstance.setBaseValue(d3);
            }
        }
    }

    private void af(Player player, nM nM2) {
        this.b(player, nM2, nM2.cgd, 2L);
    }

    private void b(Player player, nM nM2, long l2, long l3) {
        this.dnq.BD().b((Entity)player, () -> {
            if (!player.isValid() || player.isDead()) {
                return;
            }
            ItemStack itemStack = player.getInventory().getItemInMainHand();
            if (nM2.cgd != l2 && !this.aj(itemStack)) {
                return;
            }
            if (itemStack != null && itemStack.getType() == Material.SPLASH_POTION) {
                return;
            }
            this.ag(player, nM2);
        }, Math.max(1L, l3));
        this.dnq.BD().b((Entity)player, () -> {
            if (!player.isValid() || player.isDead()) {
                return;
            }
            if (this.aj(player.getInventory().getItemInMainHand())) {
                this.ag(player, nM2);
            }
        }, Math.max(2L, l3 + 2L));
    }

    private void ag(Player player, nM nM2) {
        if (nM2.tU()) {
            int n2 = this.j(player, "_SWORD");
            if (n2 >= 0) {
                player.getInventory().setHeldItemSlot(n2);
            }
            return;
        }
        player.getInventory().setItem(0, this.am(nM2));
        player.getInventory().setHeldItemSlot(0);
        player.getInventory().setItemInMainHand(this.am(nM2));
        try {
            player.updateInventory();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private ItemStack am(nM nM2) {
        return nM2.wl() != null ? nM2.wl().clone() : this.dnq.BE().Cn().Cf();
    }

    private boolean aj(ItemStack itemStack) {
        return itemStack != null && (itemStack.getType() == Material.MACE || itemStack.getType().name().endsWith("_AXE"));
    }

    private void ac(Player player, nM nM2, long l2) {
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (nM2.cdN > 0L && player.getInventory().getHeldItemSlot() == 8 && (itemStack == null || itemStack.getType() == Material.AIR)) {
            this.ag(player, nM2);
            return;
        }
        if (!this.aj(itemStack) || nM2.cfY || l2 < nM2.cgc || l2 - nM2.cfy < 250L) {
            return;
        }
        this.ag(player, nM2);
    }

    private void o(Player player, Player player2, nM nM2, long l2) {
        if (!nM2.uG() || !nM2.uF()) {
            return;
        }
        this.dnq.BD().b((Entity)player, () -> this.c(player, player2, nM2, l2, 8), 8L);
    }

    private void c(Player player, Player player2, nM nM2, long l2, int n2) {
        if (nM2.cgd != l2 || !this.ap(player, player2) || player.isDead() || nM2.cfY || System.currentTimeMillis() < nM2.cgc) {
            return;
        }
        if (this.aj(player, nM2)) {
            return;
        }
        long l3 = System.currentTimeMillis();
        if (l3 < nM2.cgG) {
            if (n2 > 0) {
                this.dnq.BD().b((Entity)player, () -> this.c(player, player2, nM2, l2, n2 - 1), 5L);
            }
            return;
        }
        if (this.h(player, player2, nM2, l3, true)) {
            return;
        }
        if (n2 <= 0) {
            return;
        }
        this.dnq.BD().b((Entity)player, () -> this.c(player, player2, nM2, l2, n2 - 1), 5L);
    }

    private void a(Player player, Player player2, nM nM2, boolean bl2) {
        Vector vector = this.e(player, player2, nM2);
        double d2 = bl2 ? 0.2 : 0.32;
        double d3 = bl2 ? 0.7 : 0.72;
        Location location = this.d(player2, d2).add(vector.clone().multiply(0.65)).add(0.0, d3, 0.0);
        Vector vector2 = location.toVector().subtract(player.getLocation().toVector());
        vector2.setY(0.0);
        Vector vector3 = player.getVelocity();
        Vector vector4 = vector3.clone().setY(0.0);
        if (vector2.lengthSquared() < 0.0064) {
            vector3.setX(vector4.getX() * 0.92);
            vector3.setZ(vector4.getZ() * 0.92);
        } else {
            double d4 = bl2 ? Math.min(0.23, Math.max(0.14, vector4.length())) : Math.min(0.2, Math.max(0.11, vector4.length()));
            Vector vector5 = vector2.normalize().multiply(d4);
            vector3.setX(vector4.getX() * 0.78 + vector5.getX() * 0.22);
            vector3.setZ(vector4.getZ() * 0.78 + vector5.getZ() * 0.22);
        }
        this.g(vector3, bl2 ? 0.23 : 0.2);
        player.setVelocity(vector3);
        this.b(player, player2);
    }

    private Vector e(Player player, Player player2, nM nM2) {
        if (nM2.cfQ != null && nM2.cfR != null && nM2.cfR.equals(player2.getUniqueId())) {
            return nM2.cfQ.clone();
        }
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            Vector vector2 = player2.getLocation().getDirection().setY(0.0);
            if (vector2.lengthSquared() < 0.01) {
                vector2 = new Vector(1.0, 0.0, 0.0);
            }
            vector2.normalize();
            vector = new Vector(-vector2.getZ(), 0.0, vector2.getX());
            if ((player.getUniqueId().getLeastSignificantBits() & 1L) == 0L) {
                vector.multiply(-1.0);
            }
        }
        vector.normalize();
        nM2.cfQ = vector.clone();
        nM2.cfR = player2.getUniqueId();
        return vector;
    }

    private boolean b(Player player, Player player2, nM nM2, long l2, double d2) {
        this.k(player, player2, nM2);
        if (d2 >= -0.08 || nM2.cge) {
            return false;
        }
        if (!this.j(player, player2, nM2)) {
            return this.a(player, player2, nM2, l2, this.g(player, player2, nM2), 0L, this.b(player, nM2, this.al(nM2)));
        }
        if (this.w(player, player2, nM2, l2)) {
            if (nM2.uL()) {
                return this.p(player, player2, nM2, l2);
            }
            this.s(player, player2, nM2, l2);
            return true;
        }
        boolean bl2 = l2 < nM2.cgl ? false : this.g(player, player2, nM2);
        this.i(player, player2, nM2, l2, bl2);
        return true;
    }

    private boolean p(Player player, Player player2, nM nM2, long l2) {
        if (!this.bC(player)) {
            return false;
        }
        this.k(player, player2, nM2);
        double d2 = this.b(player, nM2, this.al(nM2));
        if (d2 < 1.5 || !this.j(player, player2, nM2)) {
            this.b(player, player2);
            return false;
        }
        this.al(player, nM2);
        if (!this.ap(player, nM2)) {
            return false;
        }
        long l3 = ++nM2.cgd;
        nM2.cge = true;
        nM2.cfz = l2;
        nM2.cfy = l2;
        nM2.cdA = l2;
        this.k(player, player2, nM2);
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d2));
        if (!this.ap(nM2)) {
            this.a(player, player2, nM2, l2, d2, l3);
            return true;
        }
        if (!this.ay(player, player2)) {
            this.b(player, nM2, l3, 1L);
            return true;
        }
        this.c(player2, l2);
        ItemStack itemStack = this.dnq.BE().Cn().Ch();
        this.a(player, itemStack, false);
        this.k(player, player2, nM2);
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d2));
        this.a(player, player2, itemStack, d2, this.a(player, itemStack, d2));
        this.c(nM2, l2);
        nM2.cgJ = 0;
        nM2.cgK = 0;
        nM2.cgi = 0L;
        nM2.cgj = 0L;
        nM2.cgk = 0L;
        nM2.cgl = 0L;
        nM2.cfF = 1;
        nM2.cfE = l2 + 1500L;
        this.b(player, nM2, l3, 1L);
        if (nM2.uN() && nM2.cfG < this.ar(nM2)) {
            ++nM2.cfG;
            nM2.cfE = l2 + 2800L;
            return true;
        }
        nM2.cfG = 0;
        this.o(player, player2, nM2, l3);
        return true;
    }

    private void a(Player player, Player player2, nM nM2, long l2, double d2, long l3) {
        int n2 = ThreadLocalRandom.current().nextInt(4);
        switch (n2) {
            case 0: {
                this.a(player, player2, nM2, d2);
                this.a(player, player2, nM2, l3, 2L, () -> {
                    if (this.bc(player2, player)) {
                        this.q(player, player2, nM2, System.currentTimeMillis());
                    }
                });
                break;
            }
            case 1: {
                this.f(player, player2, nM2);
                this.a(player, player2, nM2, l3, 1L, () -> this.a(player, player2, nM2, d2));
                this.a(player, player2, nM2, l3, 3L, () -> this.a(player, player2, nM2, d2));
                break;
            }
            case 2: {
                if (this.bc(player2, player)) {
                    this.q(player, player2, nM2, l2);
                    break;
                }
                this.f(player, player2, nM2);
                break;
            }
            default: {
                this.a(player, player2, nM2, d2);
                this.a(player, player2, nM2, l3, 2L, () -> this.f(player, player2, nM2));
            }
        }
        nM2.cgJ = 0;
        nM2.cgK = 0;
        nM2.cgi = 0L;
        nM2.cgj = 0L;
        nM2.cgk = 0L;
        nM2.cgl = 0L;
        nM2.cfF = 4;
        nM2.cfE = l2 + 900L;
        this.c(nM2, l2);
        this.b(player, nM2, l3, 5L);
    }

    private void a(Player player, Player player2, nM nM2, long l2, long l3, Runnable runnable) {
        this.dnq.BD().b((Entity)player, () -> {
            if (nM2.cgd != l2 || !this.ap(player, player2) || player.isDead()) {
                return;
            }
            runnable.run();
        }, l3);
    }

    private void a(Player player, Player player2, nM nM2, double d2) {
        ItemStack itemStack = this.dnq.BE().Cn().Ch();
        this.a(player, itemStack, false);
        this.b(player, player2);
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d2));
        if (this.bc(player2, player)) {
            this.ay(player, player2);
        } else {
            player.swingMainHand();
        }
    }

    private void q(Player player, Player player2, nM nM2, long l2) {
        if (!this.ap(player, nM2)) {
            return;
        }
        this.b(player, player2);
        if (this.ay(player, player2)) {
            this.c(player2, l2);
        }
        nM2.cfz = l2;
    }

    private void f(Player player, Player player2, nM nM2) {
        if (!this.ap(player, nM2)) {
            return;
        }
        this.b(player, player2);
        float f2 = ThreadLocalRandom.current().nextBoolean() ? 11.0f : -11.0f;
        player.setRotation(player.getYaw() + f2, player.getPitch());
        player.swingMainHand();
    }

    private void c(Player player, long l2) {
        try {
            player.setCooldown(Material.SHIELD, 100);
            player.clearActiveItem();
            player.setNoDamageTicks(0);
            player.setLastDamage(0.0);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.a(player.getLocation(), Sound.ITEM_SHIELD_BREAK, 1.0f, 1.0f);
        this.b(player, l2 + 5000L);
    }

    private void c(Player player, Player player2, nM nM2, long l2, double d2) {
        if (d2 >= -0.02 || this.aj(player, nM2) || l2 >= nM2.cgl || l2 < nM2.cgk) {
            return;
        }
        this.al(player, nM2);
        this.a(player, this.dnq.BE().Cn().Ch(), false);
        this.b(player, player2);
        player.swingMainHand();
        nM2.cgk = l2 + 50L;
    }

    private void r(Player player, Player player2, nM nM2, long l2) {
        this.j(player, player2, nM2, l2, false);
    }

    private void j(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (l2 - nM2.cfy < this.at(nM2)) {
            return;
        }
        if (this.bc(player2, player) && nM2.uL()) {
            this.k(player, player2, nM2, l2, bl2);
            return;
        }
        this.ag(player, nM2);
        this.a(player, player2, nM2, bl2, true);
        double d2 = this.bD(player);
        if (!this.e(player, player2, d2)) {
            this.g(player, player2, d2);
            nM2.cfy = l2;
            nM2.cdA = l2;
            this.c(nM2, l2);
            return;
        }
        this.dnq.BF().Db().l(player, player2);
        player.swingMainHand();
        nM2.cfy = l2;
        nM2.cdA = l2;
        this.c(nM2, l2);
        this.a(player2.getLocation(), Sound.ENTITY_PLAYER_ATTACK_STRONG, 0.9f, 1.1f);
    }

    private void s(Player player, Player player2, nM nM2, long l2) {
        if (l2 < nM2.cgL) {
            this.b(player, player2);
            return;
        }
        if (nM2.cgK <= 0) {
            nM2.cgK = ThreadLocalRandom.current().nextInt(3, 5);
        }
        double d2 = this.b(player, nM2, this.al(nM2));
        this.al(player, nM2);
        ItemStack itemStack = this.dnq.BE().Cn().Ch();
        this.a(player, itemStack, false);
        this.b(player, player2);
        double d3 = this.bD(player);
        if (!this.e(player, player2, d3)) {
            this.g(player, player2, d3);
            nM2.cdA = l2;
            --nM2.cgK;
            nM2.cgL = l2 + 50L;
            return;
        }
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d2));
        player2.setNoDamageTicks(0);
        player2.setLastDamage(0.0);
        player.swingMainHand();
        player2.damage(3.0, (Entity)player);
        if (this.bc(player2, player)) {
            this.bK(player2);
        }
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d2));
        nM2.cdA = l2;
        --nM2.cgK;
        if (nM2.cgK > 0) {
            nM2.cgL = l2 + 50L;
        } else {
            nM2.cgJ = 0;
            nM2.cgL = l2 + this.ag(300L, 500L);
        }
    }

    private boolean t(Player player, Player player2, nM nM2, long l2) {
        return this.k(player, player2, nM2, l2, false);
    }

    private boolean k(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (l2 - nM2.cfz < this.au(nM2) || !this.bc(player2, player)) {
            return false;
        }
        long l3 = ++nM2.cgd;
        if (!this.ap(player, nM2)) {
            return false;
        }
        this.a(player, player2, nM2, bl2, true);
        boolean bl3 = this.ap(nM2);
        if (bl3) {
            if (this.d(player, player2, bl2)) {
                this.c(player2, l2);
            }
        } else {
            player.swingMainHand();
        }
        nM2.cgJ = 0;
        nM2.cgK = 0;
        nM2.cfz = l2;
        nM2.cfy = l2;
        nM2.cdA = l2;
        this.c(nM2, l2);
        this.b(player, nM2, l3, 2L);
        return true;
    }

    private boolean b(Player player, Player player2, nM nM2, long l2, double d2, double d3, double d4) {
        if (nM.ak(player2) || nM2.cfF == 5 || nM2.cfF == 6 || this.h(player, player2, nM2) || l2 < nM2.cgl || d2 >= 12.0 || d3 > 18.0) {
            nM2.cgB = 0L;
            return false;
        }
        if (l2 < nM2.cgB) {
            this.ah(player, nM2);
            return true;
        }
        if (nM2.cgC == 0L) {
            nM2.cgC = l2 + this.ag(2800L, 6200L);
            return false;
        }
        if (l2 < nM2.cgC) {
            return false;
        }
        nM2.cgC = l2 + this.ag(2800L, 6200L);
        int n2 = Math.max(32, 52 - nM2.uy() * 5);
        if (d2 < 2.5 || d4 < -0.9 || ThreadLocalRandom.current().nextInt(100) >= n2) {
            return false;
        }
        nM2.cgD = ThreadLocalRandom.current().nextBoolean() ? 1 : -1;
        float f2 = this.ag(player.getLocation(), player2.getLocation());
        float f3 = (float)ThreadLocalRandom.current().nextDouble(75.0, 145.0) * (float)nM2.cgD;
        nM2.cgE = f2 + f3;
        nM2.cgF = (float)(-ThreadLocalRandom.current().nextDouble(14.0, 27.0));
        nM2.cgB = l2 + this.ag(1400L, 2600L);
        this.ah(player, nM2);
        return true;
    }

    private void ah(Player player, nM nM2) {
        player.setRotation(nM2.cgE, nM2.cgF);
    }

    private boolean c(Player player, Player player2, nM nM2, long l2, double d2, double d3, double d4) {
        nM nM3 = this.bB(player2);
        if (nM3 == null || this.bH(player) || this.bH(player2) || !nM3.cfH) {
            return false;
        }
        boolean bl2 = this.h(player, player2, nM2);
        if (bl2 && d3 <= 9.0) {
            this.av(player, player2);
            this.b(player, player2, nM2, true);
            if (d4 < -0.08 && !nM2.cge && this.j(player, player2, nM2) && !this.w(player, player2, nM2, l2)) {
                this.i(player, player2, nM2, l2, this.g(player, player2, nM2));
            }
            return true;
        }
        double d5 = this.a(player, player2, nM2, nM3);
        double d6 = Math.min((double)player.getWorld().getMaxHeight() - 8.0, d5 + 20.0);
        boolean bl3 = this.d(player, player2, l2);
        if (d2 >= 1.35 && d3 <= 11.0) {
            this.av(player, player2);
            if (d4 < -0.08 && !nM2.cge && this.j(player, player2, nM2)) {
                if (this.w(player, player2, nM2, l2)) {
                    if (!nM2.uL()) {
                        this.s(player, player2, nM2, l2);
                    }
                } else {
                    this.i(player, player2, nM2, l2, this.g(player, player2, nM2));
                }
            }
            return true;
        }
        if (!bl3 || player.getLocation().getY() >= d6) {
            this.az(player, player2);
            return true;
        }
        if (player2.getLocation().getY() > d6 || player.getLocation().getY() >= d6 - 1.0) {
            this.az(player, player2);
            return true;
        }
        this.au(player, player2);
        return true;
    }

    private nM bB(Player player) {
        if (player == null || !nM.ak(player)) {
            return null;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 == null || !ud2.o(nM.class)) {
            return null;
        }
        nM nM2 = ud2.ah(nM.class);
        return nM2 != null && nM2.us() && nM2.uv() ? nM2 : null;
    }

    private double a(Player player, Player player2, nM nM2, nM nM3) {
        double d2 = nM2.cfI > 0.0 ? nM2.cfI : player.getLocation().getY();
        double d3 = nM3.cfI > 0.0 ? nM3.cfI : player2.getLocation().getY();
        return Math.min(d2, d3);
    }

    private boolean d(Player player, Player player2, long l2) {
        boolean bl2;
        int n2 = player.getUniqueId().compareTo(player2.getUniqueId());
        long l3 = player.getUniqueId().getMostSignificantBits() ^ player2.getUniqueId().getMostSignificantBits() ^ player.getUniqueId().getLeastSignificantBits() ^ player2.getUniqueId().getLeastSignificantBits();
        boolean bl3 = bl2 = (l2 / 5500L + (l3 & 1L) & 1L) == 0L;
        return bl2 ? n2 < 0 : n2 > 0;
    }

    private void az(Player player, Player player2) {
        double d2;
        Vector vector = this.af(player.getLocation(), player2.getLocation());
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        if (player.getUniqueId().compareTo(player2.getUniqueId()) < 0) {
            vector2.multiply(-1.0);
        }
        double d3 = (d2 = this.h(player.getLocation(), player2.getLocation())) > 6.0 ? 0.65 : 2.25;
        Location location = player2.getLocation().clone().add(vector2.multiply(d3)).add(0.0, -1.75, 0.0);
        this.p(player, location);
    }

    private long ag(long l2, long l3) {
        return ThreadLocalRandom.current().nextLong(l2, l3 + 1L);
    }

    private void u(Player player, Player player2, nM nM2, long l2) {
        if (l2 - nM2.cfK < 800L) {
            return;
        }
        nM2.cfK = l2;
        if (nM2.uF() && this.h(player, player2, nM2, l2, true)) {
            return;
        }
        if (nM2.cfH) {
            this.at(player, player2);
        }
    }

    private boolean g(Player player, Player player2, nM nM2) {
        if (!nM2.uM()) {
            return false;
        }
        if (System.currentTimeMillis() < nM2.cgl) {
            return false;
        }
        if (nM2.cfG > 0) {
            return false;
        }
        if (this.i(player, player2, nM2)) {
            return ThreadLocalRandom.current().nextBoolean();
        }
        int n2 = 0;
        for (ItemStack itemStack : player2.getInventory().getArmorContents()) {
            if (itemStack == null) continue;
            if (itemStack.getType().name().startsWith("NETHERITE_")) {
                n2 += 2;
                continue;
            }
            if (!itemStack.getType().name().startsWith("DIAMOND_")) continue;
            ++n2;
        }
        double d2 = this.b(player, nM2, this.al(nM2));
        if (!this.bH(player2) && d2 >= 4.0 && d2 < 5.5 && ThreadLocalRandom.current().nextInt(100) < 55) {
            return true;
        }
        return d2 < 4.0 || n2 >= 6 && d2 < 5.5;
    }

    private double b(Player player, nM nM2, boolean bl2) {
        double d2 = Math.max(0.0, nM2.cfJ - player.getLocation().getY());
        if (bl2) {
            double d3 = Math.min(player.getVelocity().getY(), nM2.cgp);
            if (d3 > -0.08) {
                return 0.0;
            }
            return Math.max((double)player.getFallDistance(), d2);
        }
        return Math.max((double)player.getFallDistance(), d2);
    }

    private boolean b(Player player, Player player2, nM nM2, boolean bl2) {
        double d2;
        double d3;
        double d4;
        double d5;
        if (!bl2 || !this.bF(player) || player.getVelocity().getY() >= -0.08) {
            return false;
        }
        double d6 = this.bD(player);
        double d7 = this.h(player.getLocation(), player2.getLocation());
        if (!tL.k(d7, d5 = Math.abs((d4 = player.getEyeLocation().getY()) - Math.max(d3 = player2.getBoundingBox().getMinY(), Math.min(d2 = player2.getBoundingBox().getMaxY(), d4))), d6)) {
            return false;
        }
        double d8 = this.b(player, nM2, true);
        this.al(player, nM2);
        player.setFallDistance((float)Math.max((double)player.getFallDistance(), d8));
        nM2.cfF = 6;
        nM2.cfE = Math.max(nM2.cfE, System.currentTimeMillis() + 900L);
        this.aw(player, player2);
        return true;
    }

    static boolean k(double d2, double d3, double d4) {
        return d2 >= 0.3 && d2 <= d4 + 0.05 && d3 <= d4 + 0.15;
    }

    private boolean h(Player player, Player player2, nM nM2) {
        if (!this.bC(player)) {
            return false;
        }
        double d2 = this.b(player, nM2, this.al(nM2));
        double d3 = -player.getVelocity().getY();
        if (!(!(d2 < 1.5) || d2 >= 1.1 && d3 >= 0.42)) {
            return false;
        }
        return this.h(player.getLocation(), player2.getLocation()) <= this.bD(player) + 0.8;
    }

    private boolean i(Player player, Player player2, nM nM2) {
        return this.h(player, player2, nM2) && !this.bH(player2) && player2.getVelocity().getY() < -0.08;
    }

    private boolean bC(Player player) {
        return player.getVelocity().getY() < -0.08;
    }

    private boolean j(Player player, Player player2, nM nM2) {
        double d2;
        double d3;
        double d4;
        double d5;
        double d6 = this.h(player.getLocation(), player2.getLocation());
        double d7 = d5 = this.al(nM2) ? 0.3 : 0.5;
        if (d6 < d5) {
            return false;
        }
        double d8 = this.bD(player);
        if (d6 > d8 + 0.05) {
            return false;
        }
        double d9 = player.getEyeLocation().getY();
        double d10 = Math.abs(d9 - (d4 = Math.max(d3 = player2.getLocation().getY(), Math.min(d2 = d3 + 1.8, d9))));
        double d11 = Math.sqrt(d6 * d6 + d10 * d10);
        return d11 <= d8 + 0.15 && this.i(player, player2) && this.d(player, player2, d8);
    }

    private double bD(Player player) {
        try {
            Attribute attribute = (Attribute)Registry.ATTRIBUTE.get(NamespacedKey.minecraft((String)"entity_interaction_range"));
            AttributeInstance attributeInstance = player.getAttribute(attribute);
            if (attributeInstance != null) {
                return Math.max(1.0, Math.min(6.0, attributeInstance.getValue()));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return Math.min(3.05, 3.0);
    }

    private boolean d(Player player, Player player2, double d2) {
        return this.e(player, player2, d2);
    }

    private boolean e(Player player, Player player2, double d2) {
        Entity entity = this.h(player, player2, d2);
        return entity != null && entity.getUniqueId().equals(player2.getUniqueId());
    }

    private boolean f(Player player, Player player2, double d2) {
        Entity entity = this.h(player, player2, d2);
        return entity != null && !entity.getUniqueId().equals(player2.getUniqueId());
    }

    private void g(Player player, Player player2, double d2) {
        Entity entity = this.h(player, player2, d2);
        player.swingMainHand();
        if (entity == null || entity.getUniqueId().equals(player2.getUniqueId())) {
            return;
        }
        try {
            if (entity instanceof Player) {
                Player player3 = (Player)entity;
                this.dnq.BF().Db().l(player, player3);
            } else {
                player.attack(entity);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private Entity h(Player player, Player player2, double d2) {
        try {
            Location location = player.getEyeLocation();
            Vector vector = location.getDirection();
            if (vector.lengthSquared() < 0.001) {
                return null;
            }
            Vector vector2 = location.toVector();
            Vector vector3 = vector.normalize();
            double d3 = d2 + 0.12;
            Player player3 = null;
            double d4 = Double.MAX_VALUE;
            double d5 = this.a((Entity)player2, vector2, vector3, d3);
            if (d5 >= 0.0) {
                player3 = player2;
                d4 = d5;
            }
            double d6 = Math.max(2.0, d3 + 0.75);
            if (!Bukkit.isOwnedByCurrentRegion((Location)player.getLocation(), (int)1)) {
                return player3;
            }
            for (Entity entity : player.getNearbyEntities(d6, d6, d6)) {
                double d7;
                if (entity == null || !Bukkit.isOwnedByCurrentRegion((Entity)entity) || entity.getUniqueId().equals(player.getUniqueId()) || entity.getUniqueId().equals(player2.getUniqueId()) || !this.as(entity) || !((d7 = this.a(entity, vector2, vector3, d3)) >= 0.0) || !(d7 < d4)) continue;
                player3 = entity;
                d4 = d7;
            }
            return player3;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private double a(Entity entity, Vector vector, Vector vector2, double d2) {
        try {
            RayTraceResult rayTraceResult = entity.getBoundingBox().clone().expand(0.06).rayTrace(vector, vector2, d2);
            return rayTraceResult == null ? -1.0 : rayTraceResult.getHitPosition().distanceSquared(vector);
        }
        catch (Throwable throwable) {
            return -1.0;
        }
    }

    private boolean as(Entity entity) {
        Object object;
        if (entity == null || !entity.isValid()) {
            return false;
        }
        if (entity instanceof Player && (object = (Player)entity).getGameMode() == GameMode.SPECTATOR) {
            return false;
        }
        object = entity.getType().name();
        return !((String)object).equals("ITEM") && !((String)object).equals("EXPERIENCE_ORB") && !((String)object).equals("AREA_EFFECT_CLOUD") && !((String)object).equals("WIND_CHARGE") && !((String)object).equals("ENDER_PEARL") && !((String)object).equals("ARROW") && !((String)object).equals("SPECTRAL_ARROW") && !((String)object).equals("SNOWBALL") && !((String)object).equals("EGG") && !((String)object).equals("POTION") && !((String)object).equals("FIREWORK_ROCKET");
    }

    private boolean ba(Player player, Player player2) {
        return this.i(player, player2) || this.h(player.getLocation(), player2.getLocation()) <= 1.35 && Math.abs(player.getLocation().getY() - player2.getLocation().getY()) <= 2.0;
    }

    private boolean d(Player player, Player player2, nM nM2, long l2, double d2) {
        if (!nM2.uF() || !nM2.uG()) {
            return false;
        }
        if (d2 >= 12.0) {
            return false;
        }
        if (nM2.cfF == 6 && d2 > 1.0 && this.h(player.getLocation(), player2.getLocation()) <= 5.0) {
            return false;
        }
        if (l2 > nM2.cfX) {
            nM2.cfW = this.bH(player2) && ThreadLocalRandom.current().nextInt(100) < nM2.uO();
            nM2.cfX = l2 + 3500L;
        }
        return !nM2.cfW;
    }

    private boolean v(Player player, Player player2, nM nM2, long l2) {
        if (l2 - nM2.cfK < 900L || !this.ap(player, player2)) {
            return false;
        }
        double d2 = this.h(player.getLocation(), player2.getLocation());
        return d2 <= 4.75 && player2.getLocation().getY() > player.getLocation().getY() + 1.4 && player2.getVelocity().getY() < -0.18;
    }

    private boolean l(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (l2 < nM2.cgI) {
            return false;
        }
        if (!bl2 && player.getVelocity().getY() < -0.08 && !nM2.cge && this.b(player, nM2, this.al(nM2)) >= 0.75 && this.j(player, player2, nM2) && !this.w(player, player2, nM2, l2)) {
            this.i(player, player2, nM2, l2, false);
            nM2.cgI = l2 + 1200L;
            return true;
        }
        if (bl2 && nM2.uE() && this.m(player, player2, nM2, l2)) {
            nM2.cgI = l2 + 1200L;
            nM2.cgl = l2 + 2600L;
            return true;
        }
        if (!bl2 && nM2.uF() && nM2.uG() && this.h(player, player2, nM2, l2, true)) {
            nM2.cgI = l2 + 1500L;
            return true;
        }
        return false;
    }

    private void a(Player player, Player player2, nM nM2, long l2, long l3) {
        if (nM2 == null || nM2.cdN > 0L) {
            return;
        }
        if (nM2.am(l2) || player.getCooldown(Material.SHIELD) > 0) {
            return;
        }
        if (player2 != null && this.ap(player, player2)) {
            this.b(player, player2);
        }
        int n2 = 8;
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (nM2.tU()) {
            n2 = this.c(player, Material.SHIELD);
            if (n2 < 0) {
                return;
            }
            itemStack = player.getInventory().getItem(n2);
        } else if (itemStack == null || itemStack.getType() != Material.SHIELD) {
            itemStack = this.dnq.BE().Cn().e(nM2);
            player.getInventory().setItem(n2, itemStack);
        }
        player.getInventory().setHeldItemSlot(n2);
        player.getInventory().setItemInMainHand(itemStack);
        player.setSprinting(false);
        this.bE(player);
        nM2.bg(true);
        nM2.cfL = l2 + l3;
        nM2.cdG = true;
        nM2.cdH = true;
        nM2.cdI = l2;
        nM2.cau = Math.max(nM2.cau, l2 + l3);
        this.dnq.BF().Dc().q(player, nM2);
    }

    private boolean m(ud ud2, Player player, Player player2, nM nM2, long l2) {
        if (nM2 == null || !nM2.cdG || l2 >= nM2.cfL) {
            return false;
        }
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack == null || itemStack.getType() != Material.SHIELD) {
            return false;
        }
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        ud2.NX().getDefaultParameters().speedModifier(0.4f);
        try {
            ud2.NX().getLocalParameters().speedModifier(0.4f);
        }
        catch (Exception exception) {
            // empty catch block
        }
        player.setSprinting(false);
        this.bE(player);
        if (player2 != null && this.ap(player, player2)) {
            this.b(player, player2);
        }
        this.dnq.BF().Dc().q(player, nM2);
        return true;
    }

    private void bE(Player player) {
        Vector vector = player.getVelocity();
        Vector vector2 = vector.clone();
        vector2.setY(0.0);
        double d2 = 0.09;
        if (vector2.lengthSquared() > d2 * d2) {
            vector2.normalize().multiply(d2);
            player.setVelocity(new Vector(vector2.getX(), vector.getY(), vector2.getZ()));
        }
    }

    private void ai(Player player, nM nM2) {
        if (nM2 == null) {
            try {
                player.clearActiveItem();
            }
            catch (Exception exception) {
                // empty catch block
            }
            return;
        }
        if (nM2.cdG || nM2.cdH) {
            this.dnq.BF().Dc().i1(player);
        }
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.bg(false);
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack != null && itemStack.getType() == Material.SHIELD) {
            this.ao(player, nM2);
        }
    }

    private void c(Player player, nM nM2, boolean bl2) {
        if (this.bF(player)) {
            return;
        }
        try {
            if (player.isGliding()) {
                player.setGliding(false);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (nM2.cfH) {
            nM2.cfH = false;
        }
    }

    private void ad(Player player, nM nM2, long l2) {
        boolean bl2;
        boolean bl3 = bl2 = nM2.cfH || player.isGliding() || this.bF(player);
        if (!bl2 || !this.bH(player)) {
            return;
        }
        try {
            player.setGliding(false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.an(player, nM2);
        ItemStack itemStack = player.getInventory().getChestplate();
        if (!(nM2.tU() || nM2.un() || itemStack != null && itemStack.getType() != Material.ELYTRA)) {
            player.getInventory().setChestplate(this.dnq.BE().Cn().f(nM2));
        }
        nM2.cfH = false;
        player.setFallDistance(0.0f);
        if (nM2.cfF == 3 || nM2.cfF == 5 || nM2.cfF == 6) {
            nM2.cfF = nM2.cgW == 0 ? 0 : 4;
            nM2.cfE = nM2.cgW == 0 ? 0L : l2 + 650L;
        }
    }

    private void ae(Player player, nM nM2, long l2) {
        boolean bl2;
        boolean bl3 = nM2.cfF == 1 && l2 - nM2.cfw <= 650L;
        boolean bl4 = bl2 = (nM2.cfF == 2 || nM2.cfF == 5) && l2 < nM2.cfE;
        if (nM2.cfH || player.isGliding() || this.bF(player) || bl3 || bl2 || nM2.cfF == 6 || this.bH(player)) {
            return;
        }
        Vector vector = player.getVelocity();
        if (vector.getY() < -0.04 || vector.getY() > 0.12) {
            return;
        }
        vector.setY(-0.08);
        player.setVelocity(vector);
    }

    private boolean bF(Player player) {
        ItemStack itemStack = player.getInventory().getChestplate();
        return itemStack != null && itemStack.getType() == Material.ELYTRA;
    }

    private boolean bG(Player player) {
        ItemStack itemStack = player.getInventory().getChestplate();
        if (itemStack != null && itemStack.getType() == Material.ELYTRA && !this.ai(itemStack)) {
            return true;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        nM nM2 = ud2 == null ? null : ud2.ah(nM.class);
        ItemStack itemStack2 = nM2 != null && nM2.tU() ? this.u(player, Material.ELYTRA) : player.getInventory().getItem(7);
        return itemStack2 != null && itemStack2.getType() == Material.ELYTRA && !this.ai(itemStack2);
    }

    private boolean aj(Player player, nM nM2) {
        return this.bH(player);
    }

    private boolean bH(Player player) {
        double[][] dArrayArray;
        if (player.getVelocity().getY() > 0.08) {
            return false;
        }
        Location location = player.getLocation();
        for (double[] dArray : dArrayArray = new double[][]{{0.0, 0.0}, {0.24, 0.24}, {0.24, -0.24}, {-0.24, 0.24}, {-0.24, -0.24}}) {
            for (double d2 : new double[]{-0.06, -0.16}) {
                Block block = location.clone().add(dArray[0], d2, dArray[1]).getBlock();
                if (!block.getType().isSolid()) continue;
                return true;
            }
        }
        return false;
    }

    private void af(Player player, nM nM2, long l2) {
        Vector vector = player.getVelocity();
        nM2.cgn = l2;
        nM2.cgo = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        nM2.cgp = vector.getY();
    }

    private boolean ak(Player player, nM nM2) {
        return this.aj(player, nM2) && !player.isGliding() && !nM2.cfH && !nM2.cgh && !this.bF(player);
    }

    private void al(Player player, nM nM2) {
        boolean bl2 = this.bF(player);
        Vector vector = player.getVelocity().clone();
        float f2 = player.getFallDistance();
        if (bl2) {
            this.an(player, nM2);
        }
        ItemStack itemStack = player.getInventory().getChestplate();
        if (!(nM2.tU() || nM2.un() || itemStack != null && itemStack.getType() != Material.ELYTRA)) {
            player.getInventory().setChestplate(this.dnq.BE().Cn().f(nM2));
        }
        try {
            player.setGliding(false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        nM2.cgh = nM2.uG() && !nM2.cgf && this.bG(player);
        nM2.cfH = false;
        if (bl2) {
            player.setVelocity(vector);
            player.setFallDistance(f2);
            this.a(player.getLocation(), Sound.ITEM_ARMOR_EQUIP_NETHERITE, 0.8f, 1.0f);
        }
    }

    private void am(Player player, nM nM2) {
        this.an(player, nM2);
        if (nM2.tU()) {
            nM2.cfH = false;
            try {
                player.setGliding(false);
            }
            catch (Exception exception) {
                // empty catch block
            }
            return;
        }
        if (!nM2.cfH) {
            ItemStack itemStack = player.getInventory().getChestplate();
            if (!(nM2.un() || itemStack != null && itemStack.getType() != Material.ELYTRA)) {
                try {
                    player.setGliding(false);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                player.getInventory().setChestplate(this.dnq.BE().Cn().f(nM2));
            }
            return;
        }
        nM2.cfH = false;
        try {
            player.setGliding(false);
        }
        catch (Exception exception) {
            // empty catch block
        }
        ItemStack itemStack = player.getInventory().getChestplate();
        if (!(nM2.un() || itemStack != null && itemStack.getType() != Material.ELYTRA)) {
            player.getInventory().setChestplate(this.dnq.BE().Cn().f(nM2));
        }
    }

    private void an(Player player, nM nM2) {
        ItemStack itemStack = player.getInventory().getChestplate();
        if (itemStack == null || itemStack.getType() != Material.ELYTRA) {
            return;
        }
        if (nM2.tU()) {
            int n2 = nM2.cgg;
            if (n2 >= 0 && n2 < player.getInventory().getStorageContents().length) {
                ItemStack itemStack2 = player.getInventory().getItem(n2);
                player.getInventory().setItem(n2, itemStack);
                player.getInventory().setChestplate(itemStack2);
            }
            nM2.cgg = -1;
        } else {
            ItemStack itemStack3 = player.getInventory().getItem(7);
            player.getInventory().setItem(7, itemStack);
            player.getInventory().setChestplate(itemStack3);
        }
        nM2.cgf = this.ai(itemStack);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(ud ud2, Player player, Player player2, nM nM2, double d2, long l2) {
        this.ai(player, ud2.ah(nM.class));
        player.setGravity(true);
        if (player.isGliding()) {
            try {
                player.setGliding(false);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        nM2.cfH = false;
        player.setSprinting(true);
        this.bI(player);
        uf uf2 = ud2.NX();
        this.ai(ud2);
        float f2 = this.b(nM2, d2);
        uf2.getDefaultParameters().pathfinderType(um.MINECRAFT);
        uf2.getDefaultParameters().straightLineTargetingDistance(0.0f);
        uf2.getDefaultParameters().baseSpeed(1.0f);
        uf2.getDefaultParameters().distanceMargin(0.5);
        uf2.getDefaultParameters().pathDistanceMargin(0.5);
        uf2.getDefaultParameters().fallDistance(3);
        uf2.getDefaultParameters().updatePathRate(10);
        uf2.getDefaultParameters().speedModifier(f2);
        try {
            uf2.getLocalParameters().distanceMargin(0.5);
            uf2.getLocalParameters().pathDistanceMargin(0.5);
            uf2.getLocalParameters().fallDistance(3);
            uf2.getLocalParameters().straightLineTargetingDistance(0.0f);
            uf2.getLocalParameters().updatePathRate(10);
            uf2.getLocalParameters().speedModifier(f2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (!uf2.isMaceGroundTarget(player2)) {
            Supplier<Location> supplier = () -> {
                if (!this.ap(player, player2)) {
                    return player.getEyeLocation().add(player.getLocation().getDirection());
                }
                Location location = nM2.wI().b(player, player2, System.currentTimeMillis());
                return location != null ? location : qd.f0(player2);
            };
            uf2.getDefaultParameters().lookAt(supplier);
            try {
                uf2.setMaceGroundTarget(player2);
            }
            finally {
                uf2.getDefaultParameters().clearLookAt();
            }
            nM2.cfr = l2;
        }
    }

    private void i(ud ud2, Player player, Player player2, nM nM2, long l2, boolean bl2) {
        this.bb(ud2);
        this.m(player, player2, nM2, l2, bl2);
    }

    private void bb(ud ud2) {
        uf uf2 = ud2.NX();
        boolean bl2 = uf2.isNavigating();
        if (bl2) {
            uf2.cancelNavigation();
            ud2.NZ();
        }
    }

    private void m(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (nM2 == null) {
            this.b(player, player2);
            return;
        }
        nM2.wI().a(player, player2, l2, bl2);
    }

    private void a(Player player, Player player2, nM nM2, boolean bl2, boolean bl3) {
        if (bl2) {
            this.m(player, player2, nM2, System.currentTimeMillis(), bl3);
        } else if (bl3) {
            this.k(player, player2, nM2);
        } else {
            this.b(player, player2);
        }
    }

    private boolean c(ud ud2, Player player, Player player2, nM nM2) {
        return ud2.NX().isNavigating() && ud2.NX().isMaceGroundTarget(player2) && !nM2.cfH && !player.isGliding() && !this.bF(player);
    }

    private boolean bb(Player player, Player player2) {
        if (!this.bH(player) || !this.bH(player2)) {
            return false;
        }
        return Math.abs(player2.getLocation().getY() - player.getLocation().getY()) > 0.55;
    }

    private void bI(Player player) {
        this.a(player, Attribute.MOVEMENT_SPEED, 0.23);
        this.a(player, Attribute.STEP_HEIGHT, 0.6);
        this.a(player, Attribute.JUMP_STRENGTH, 0.42);
    }

    private void bJ(Player player) {
        this.a(player, Attribute.MOVEMENT_SPEED, 0.1);
        this.a(player, Attribute.STEP_HEIGHT, 0.6);
        this.a(player, Attribute.JUMP_STRENGTH, 0.42);
    }

    private void a(Player player, Attribute attribute, double d2) {
        try {
            AttributeInstance attributeInstance = player.getAttribute(attribute);
            if (attributeInstance != null && Math.abs(attributeInstance.getBaseValue() - d2) > 1.0E-4) {
                attributeInstance.setBaseValue(d2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void ai(ud ud2) {
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
    }

    private void ag(Player player, nM nM2, long l2) {
        if (nM2.tU()) {
            return;
        }
        ItemStack itemStack = player.getInventory().getItemInOffHand();
        if (itemStack != null && itemStack.getType() == Material.SHIELD) {
            if (nM2.cdN <= 0L) {
                player.getInventory().setItem(8, itemStack);
            }
            player.getInventory().setItemInOffHand(null);
            itemStack = null;
        }
        if (nM2.wj() <= 0 || "none".equalsIgnoreCase(nM2.wi())) {
            if (itemStack != null && itemStack.getType() == Material.TOTEM_OF_UNDYING) {
                player.getInventory().setItemInOffHand(null);
            }
            return;
        }
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            player.getInventory().setItemInOffHand(new ItemStack(Material.TOTEM_OF_UNDYING));
        }
    }

    private void ao(Player player, nM nM2) {
        nM2.cfL = 0L;
        this.ag(player, nM2);
    }

    private boolean b(nM nM2, long l2) {
        return l2 >= nM2.cgG;
    }

    private void c(nM nM2, long l2) {
        long l3;
        nM2.cgG = l2 + this.ag(l3, switch (nM2.uy()) {
            case 0 -> {
                l3 = 1200L;
                yield 1850L;
            }
            case 1 -> {
                l3 = 750L;
                yield 1150L;
            }
            case 2 -> {
                l3 = 380L;
                yield 700L;
            }
            default -> {
                l3 = 100L;
                yield 260L;
            }
        });
    }

    private void b(ud ud2, Player player, Player player2, nM nM2, double d2, long l2) {
        double d3 = Math.abs(player2.getLocation().getY() - player.getLocation().getY());
        if (d2 > 4.25 || d3 > 0.55 || !this.ba(player, player2)) {
            this.a(ud2, player, player2, nM2, d2, l2);
            return;
        }
        this.ai(ud2);
        this.bb(ud2);
        player.setSprinting(false);
        this.m(player, player2, nM2, l2, false);
        this.ag(player, nM2);
    }

    private boolean an(nM nM2) {
        return this.dj(nM2.uz());
    }

    private boolean ao(nM nM2) {
        return this.dj(nM2.uB());
    }

    private boolean ap(nM nM2) {
        return this.dj(nM2.uA());
    }

    private boolean aq(nM nM2) {
        return this.dj(nM2.uC());
    }

    private boolean dj(int n2) {
        return ThreadLocalRandom.current().nextInt(100) < Math.max(0, Math.min(100, n2));
    }

    private void a(Player player, Player player2, nM nM2, long l2, boolean bl2, boolean bl3) {
        this.al(player, nM2);
        if (bl3) {
            nM2.cge = true;
        }
        nM2.cfG = 0;
        nM2.cfy = l2;
        nM2.cdA = l2;
        this.c(nM2, l2);
        long l3 = ++nM2.cgd;
        ItemStack itemStack = bl2 ? this.dnq.BE().Cn().Ci() : this.dnq.BE().Cn().Ch();
        this.a(player, itemStack, bl2);
        this.b(player, player2);
        float f2 = ThreadLocalRandom.current().nextBoolean() ? 7.5f : -7.5f;
        player.setRotation(player.getYaw() + f2, Math.max(-90.0f, Math.min(90.0f, player.getPitch() + 3.0f)));
        player.swingMainHand();
        nM2.cfF = 4;
        nM2.cfE = l2 + 750L;
        this.b(player, nM2, l3, 1L);
        this.o(player, player2, nM2, l3);
    }

    private int ar(nM nM2) {
        return switch (nM2.ux()) {
            case 0 -> 0;
            case 1 -> 1;
            case 2 -> 2;
            default -> 3;
        };
    }

    private long as(nM nM2) {
        return 780L;
    }

    private long at(nM nM2) {
        return Math.max(410L, 520L - (long)nM2.uy() * 25L);
    }

    private long au(nM nM2) {
        return Math.max(680L, 900L - (long)nM2.ux() * 35L);
    }

    private long av(nM nM2) {
        return Math.max(950L, 1450L - (long)nM2.uy() * 90L - (long)nM2.ux() * 35L);
    }

    private long aw(nM nM2) {
        return Math.max(2500L, 4200L - (long)nM2.uy() * 260L - (long)nM2.ux() * 120L);
    }

    private float b(nM nM2, double d2) {
        return 1.4f;
    }

    private void a(Location location, Sound sound, float f2, float f3) {
        if (location == null || location.getWorld() == null || sound == null) {
            return;
        }
        location.getWorld().playSound(location, sound, SoundCategory.PLAYERS, f2, f3);
    }

    private void g(Location location, double d2) {
        Sound sound = d2 >= 5.0 ? Sound.ITEM_MACE_SMASH_GROUND_HEAVY : (d2 > 1.5 ? Sound.ITEM_MACE_SMASH_GROUND : Sound.ITEM_MACE_SMASH_AIR);
        this.a(location, sound, 1.0f, 1.0f);
    }

    private void bK(Player player) {
        float f2 = 0.8f + ThreadLocalRandom.current().nextFloat() * 0.4f;
        this.a(player.getLocation(), Sound.ITEM_SHIELD_BLOCK, 1.0f, f2);
    }

    private boolean ah(Player player, nM nM2, long l2) {
        if (!this.ak(player, nM2)) {
            return false;
        }
        if (!this.e(player, PotionEffectType.STRENGTH) || !this.e(player, PotionEffectType.SPEED)) {
            return false;
        }
        ItemStack itemStack = this.g(player, PotionEffectType.STRENGTH);
        ItemStack itemStack2 = this.g(player, PotionEffectType.SPEED);
        if (itemStack == null || itemStack2 == null) {
            return false;
        }
        this.ai(player, nM2);
        this.bL(player);
        int n2 = player.getInventory().getHeldItemSlot();
        ItemStack itemStack3 = player.getInventory().getItemInMainHand();
        if (itemStack3 != null && (itemStack3.getType() == Material.MACE || itemStack3.getType().name().endsWith("_AXE"))) {
            itemStack3 = this.am(nM2);
        }
        ItemStack itemStack4 = itemStack3 == null ? null : itemStack3.clone();
        long l3 = ++nM2.cgd;
        player.getInventory().setItemInMainHand(itemStack.clone());
        nM2.cgc = l2 + 550L;
        player.setRotation(player.getLocation().getYaw(), 90.0f);
        this.a(player, itemStack, new Vector(0.0, -0.55, 0.0));
        this.b(player.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW);
        this.dnq.BD().b((Entity)player, () -> {
            if (!player.isValid() || player.isDead() || nM2.cgd != l3) {
                return;
            }
            player.getInventory().setItemInMainHand(itemStack2.clone());
            player.setRotation(player.getLocation().getYaw(), 90.0f);
            this.a(player, itemStack2, new Vector(0.0, -0.55, 0.0));
            this.b(player.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW);
        }, 2L);
        this.dnq.BD().b((Entity)player, () -> {
            if (player.isValid() && !player.isDead() && nM2.cgd == l3) {
                this.f(player, PotionEffectType.STRENGTH);
                this.f(player, PotionEffectType.SPEED);
                ItemStack itemStack2 = player.getInventory().getItem(n2);
                if (itemStack2 != null && itemStack2.getType() == Material.SPLASH_POTION) {
                    player.getInventory().setItem(n2, itemStack4 == null ? null : itemStack4.clone());
                    player.getInventory().setHeldItemSlot(n2);
                }
            }
        }, 8L);
        return true;
    }

    private void f(Player player, PotionEffectType potionEffectType) {
        player.addPotionEffect(new PotionEffect(potionEffectType, 3600, 1, false, true), true);
    }

    private boolean r(Player player, Material material) {
        for (int i2 = 0; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            if (itemStack.getAmount() <= 1) {
                player.getInventory().setItem(i2, null);
            } else {
                itemStack.setAmount(itemStack.getAmount() - 1);
                player.getInventory().setItem(i2, itemStack);
            }
            return true;
        }
        return false;
    }

    private ItemStack g(Player player, PotionEffectType potionEffectType) {
        for (int i2 = 0; i2 < player.getInventory().getStorageContents().length; ++i2) {
            PotionMeta potionMeta;
            boolean bl2;
            ItemMeta itemMeta;
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != Material.SPLASH_POTION || itemStack.getAmount() <= 0 || !((itemMeta = itemStack.getItemMeta()) instanceof PotionMeta) || !(bl2 = (potionMeta = (PotionMeta)itemMeta).getCustomEffects().stream().anyMatch(potionEffect -> potionEffect.getType().equals(potionEffectType)))) continue;
            ItemStack itemStack2 = itemStack.clone();
            itemStack2.setAmount(1);
            if (itemStack.getAmount() <= 1) {
                player.getInventory().setItem(i2, null);
            } else {
                itemStack.setAmount(itemStack.getAmount() - 1);
                player.getInventory().setItem(i2, itemStack);
            }
            return itemStack2;
        }
        return null;
    }

    private void a(Player player, ItemStack itemStack, Vector vector) {
        try {
            ThrownPotion thrownPotion = (ThrownPotion)player.launchProjectile(ThrownPotion.class, vector);
            thrownPotion.setItem(itemStack.clone());
            thrownPotion.setSilent(true);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private EnderPearl h(Player player, Vector vector) {
        if (!this.s(player, Material.ENDER_PEARL)) {
            return null;
        }
        try {
            EnderPearl enderPearl = (EnderPearl)player.launchProjectile(EnderPearl.class, vector);
            this.r(player, Material.ENDER_PEARL);
            player.setCooldown(Material.ENDER_PEARL, 20);
            this.a(player.getLocation(), Sound.ENTITY_ENDER_PEARL_THROW);
            return enderPearl;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private boolean a(Location location, Vector vector, int n2) {
        if (location == null || location.getWorld() == null || vector == null || vector.lengthSquared() < 1.0E-6 || n2 <= 0) {
            return false;
        }
        Vector vector2 = location.toVector();
        Vector vector3 = vector.clone();
        for (int i2 = 0; i2 < n2; ++i2) {
            RayTraceResult rayTraceResult;
            Vector vector4 = vector2.clone().add(vector3);
            Vector vector5 = vector4.clone().subtract(vector2);
            double d2 = vector5.length();
            if (d2 > 1.0E-6 && (rayTraceResult = location.getWorld().rayTraceBlocks(vector2.toLocation(location.getWorld()), vector5.clone().normalize(), d2, FluidCollisionMode.NEVER, true)) != null && rayTraceResult.getHitBlock() != null) {
                return false;
            }
            if (!this.a(location.getWorld(), vector4, 0.16)) {
                return false;
            }
            vector2 = vector4;
            vector3.multiply(0.99);
            vector3.setY(vector3.getY() - 0.03);
        }
        return true;
    }

    private boolean a(World world, Vector vector, double d2) {
        if (world == null || vector == null || vector.getY() - d2 < (double)world.getMinHeight() || vector.getY() + d2 >= (double)world.getMaxHeight()) {
            return false;
        }
        BoundingBox boundingBox = new BoundingBox(vector.getX() - d2, vector.getY() - d2, vector.getZ() - d2, vector.getX() + d2, vector.getY() + d2, vector.getZ() + d2);
        int n2 = (int)Math.floor(boundingBox.getMinX());
        int n3 = (int)Math.floor(boundingBox.getMaxX());
        int n4 = (int)Math.floor(boundingBox.getMinY());
        int n5 = (int)Math.floor(boundingBox.getMaxY());
        int n6 = (int)Math.floor(boundingBox.getMinZ());
        int n7 = (int)Math.floor(boundingBox.getMaxZ());
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    BoundingBox boundingBox2 = this.am(world.getBlockAt(i2, i3, i4));
                    if (boundingBox2 == null || !boundingBox2.overlaps(boundingBox)) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private long ax(nM nM2) {
        return Math.max(500L, this.av(nM2));
    }

    private boolean d(nM nM2, long l2) {
        return nM2 != null && l2 - nM2.cfw >= this.ax(nM2);
    }

    private boolean ai(Player player, nM nM2, long l2) {
        return this.d(nM2, l2) && player.getCooldown(Material.WIND_CHARGE) <= 0 && this.k(player, Material.WIND_CHARGE);
    }

    private boolean a(Player player, nM nM2, long l2, Vector vector) {
        if (nM2 == null || !this.d(nM2, l2) || player.getCooldown(Material.WIND_CHARGE) > 0 || !this.s(player, Material.WIND_CHARGE)) {
            return false;
        }
        boolean bl2 = this.i(player, vector);
        if (bl2) {
            this.r(player, Material.WIND_CHARGE);
            nM2.cfw = l2;
            player.setCooldown(Material.WIND_CHARGE, 10);
            this.a(player.getLocation(), Sound.ENTITY_WIND_CHARGE_THROW);
        }
        return bl2;
    }

    private void a(Location location, Sound sound) {
        if (location == null || location.getWorld() == null || sound == null) {
            return;
        }
        float f2 = 0.4f / (ThreadLocalRandom.current().nextFloat() * 0.4f + 0.8f);
        location.getWorld().playSound(location, sound, SoundCategory.NEUTRAL, 0.5f, f2);
    }

    private void b(Location location, Sound sound) {
        if (location == null || location.getWorld() == null || sound == null) {
            return;
        }
        float f2 = 0.4f / (ThreadLocalRandom.current().nextFloat() * 0.4f + 0.8f);
        location.getWorld().playSound(location, sound, SoundCategory.PLAYERS, 0.5f, f2);
    }

    private void bL(Player player) {
        try {
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private boolean s(Player player, Material material) {
        for (int i2 = 0; i2 <= 8; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            player.getInventory().setHeldItemSlot(i2);
            return true;
        }
        return false;
    }

    private int c(Player player, Material material) {
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            return i2;
        }
        return -1;
    }

    private int t(Player player, Material material) {
        int n2 = player.getInventory().getStorageContents().length;
        for (int i2 = 0; i2 < n2; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            return i2;
        }
        return -1;
    }

    private ItemStack u(Player player, Material material) {
        int n2 = this.t(player, material);
        return n2 < 0 ? null : player.getInventory().getItem(n2);
    }

    private int j(Player player, String string) {
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getAmount() <= 0 || !itemStack.getType().name().endsWith(string)) continue;
            return i2;
        }
        return -1;
    }

    private int f(Player player, boolean bl2) {
        int n2 = -1;
        for (int i2 = 0; i2 < 9; ++i2) {
            boolean bl3;
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != Material.MACE || itemStack.getAmount() <= 0) continue;
            if (n2 < 0) {
                n2 = i2;
            }
            boolean bl4 = bl3 = this.e(itemStack, "breach") > 0;
            if (bl2 != bl3) continue;
            return i2;
        }
        return n2;
    }

    private boolean ap(Player player, nM nM2) {
        if (nM2.tU()) {
            int n2 = this.j(player, "_AXE");
            if (n2 < 0) {
                return false;
            }
            player.getInventory().setHeldItemSlot(n2);
            return true;
        }
        player.getInventory().setItem(3, this.dnq.BE().Cn().Cg());
        player.getInventory().setHeldItemSlot(3);
        return true;
    }

    private boolean k(Player player, Material material) {
        return this.l(player, material) > 0;
    }

    private int l(Player player, Material material) {
        int n2 = 0;
        ItemStack itemStack = player.getInventory().getChestplate();
        if (itemStack != null && itemStack.getType() == material) {
            n2 += Math.max(1, itemStack.getAmount());
        }
        for (ItemStack itemStack2 : player.getInventory().getStorageContents()) {
            if (itemStack2 == null || itemStack2.getType() != material) continue;
            n2 += Math.max(1, itemStack2.getAmount());
        }
        return n2;
    }

    private boolean i(Player player, Vector vector) {
        try {
            WindCharge windCharge = (WindCharge)player.launchProjectile(WindCharge.class, vector);
            this.dnq.BD().b((Entity)windCharge, () -> {
                if (windCharge.isValid()) {
                    windCharge.remove();
                }
            }, 60L);
            return true;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private tQ a(Player player, Player player2, double d2, boolean bl2) {
        float f2 = this.ag(player.getLocation(), player2.getLocation());
        if (bl2) {
            float f3 = d2 > 3.5 ? f2 : player.getLocation().getYaw();
            return new tQ(f3, -82.0f);
        }
        if (d2 > 10.0) {
            f2 += ThreadLocalRandom.current().nextBoolean() ? 3.0f : -3.0f;
        }
        float f4 = d2 <= 8.0 ? -78.0f : (d2 <= 13.0 ? -68.0f : -62.0f);
        return new tQ(f2, f4 += (float)ThreadLocalRandom.current().nextDouble(-1.4, 1.4));
    }

    private Location a(Player player, Player player2, Vector vector, boolean bl2) {
        Location[] locationArray;
        Location location = player.getLocation();
        if (location.getWorld() == null || !location.getWorld().equals((Object)player2.getWorld())) {
            return null;
        }
        Vector vector2 = vector.clone();
        if (vector2.lengthSquared() < 0.01) {
            vector2 = new Vector(0.0, 1.0, 0.0);
        }
        vector2.normalize();
        double d2 = this.h(location, player2.getLocation());
        double d3 = bl2 ? Math.max(3.0, Math.min(7.0, d2 * 0.35)) : Math.max(6.5, Math.min(11.0, d2 * 0.62));
        Location location2 = location.clone().add(vector2.clone().multiply(d3));
        double d4 = player2.getLocation().getY();
        double d5 = bl2 ? Math.max(location.getY() + 13.5, d4 + 14.0) : Math.max(location.getY() + 10.0, d4 + 11.0);
        double d6 = bl2 ? 20.0 : 16.0;
        location2.setY(Math.max(location2.getY(), Math.min(location.getY() + d6, d5)));
        Location location3 = location.clone().add(vector2.clone().multiply(d3 * 0.72));
        location3.setY(location2.getY());
        Location location4 = location.clone().add(vector2.clone().multiply(d3 * 0.48));
        location4.setY(Math.max(location.getY() + (bl2 ? 13.5 : 9.5), location2.getY() - 1.0));
        for (Location location5 : locationArray = new Location[]{location2, location2.clone().add(0.0, 2.0, 0.0), location3, location4}) {
            Location location6 = this.y(location, location5);
            if (location6 == null || !this.ar(location6) || !this.ae(location, location6) || this.g(location6, player2)) continue;
            return location6;
        }
        return null;
    }

    private Location y(Location location, Location location2) {
        if (location == null || location2 == null || location.getWorld() == null || location2.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return null;
        }
        tN tN2 = this.z(location, location2);
        if (tN2 == null) {
            return location2;
        }
        return this.a(location, location2, tN2);
    }

    private tN z(Location location, Location location2) {
        tN tN2 = this.aa(location, location2);
        if (tN2 != null) {
            return tN2;
        }
        tN tN3 = this.ab(location, location2);
        if (tN3 != null) {
            return tN3;
        }
        return null;
    }

    private tN aa(Location location, Location location2) {
        double d2 = location.getY() + 1.8;
        double d3 = d2 - 0.25;
        double d4 = location2.getY() + 0.45;
        if (d4 <= d3) {
            return null;
        }
        int n2 = (int)Math.floor(location2.getX() - 0.980000011920929);
        int n3 = (int)Math.floor(location2.getX() + 0.980000011920929);
        int n4 = Math.max(location2.getWorld().getMinHeight(), (int)Math.floor(d3) - 1);
        int n5 = Math.min(location2.getWorld().getMaxHeight() - 1, (int)Math.floor(d4) + 1);
        int n6 = (int)Math.floor(location2.getZ() - 0.980000011920929);
        int n7 = (int)Math.floor(location2.getZ() + 0.980000011920929);
        tN tN2 = null;
        double d5 = Double.MAX_VALUE;
        for (int i2 = n4; i2 <= n5; ++i2) {
            for (int i3 = n2; i3 <= n3; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    Block block = location2.getWorld().getBlockAt(i3, i2, i4);
                    BoundingBox boundingBox = this.am(block);
                    if (boundingBox == null || !this.a(boundingBox, location2) || !this.a(location, location2, boundingBox) || !(boundingBox.getMaxY() < d5)) continue;
                    d5 = boundingBox.getMaxY();
                    Location location3 = new Location(location2.getWorld(), location2.getX(), Math.min(boundingBox.getMaxY(), Math.max(boundingBox.getMinY(), location2.getY())), location2.getZ(), location2.getYaw(), location2.getPitch());
                    tN2 = new tN(block, boundingBox, location3);
                }
            }
        }
        return tN2;
    }

    private tN ab(Location location, Location location2) {
        BoundingBox boundingBox;
        Vector vector = location.toVector().add(new Vector(0.0, 0.9, 0.0));
        Vector vector2 = location2.toVector().add(new Vector(0.0, 0.9, 0.0));
        Vector vector3 = vector2.clone().subtract(vector);
        double d2 = vector3.length();
        if (d2 <= 1.0E-6) {
            return null;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(vector.toLocation(location.getWorld()), vector3.clone().normalize(), d2, FluidCollisionMode.NEVER, true);
        if (rayTraceResult != null && rayTraceResult.getHitBlock() != null && (boundingBox = this.am(rayTraceResult.getHitBlock())) != null && this.a(location, location2, boundingBox)) {
            return new tN(rayTraceResult.getHitBlock(), boundingBox, rayTraceResult.getHitPosition().toLocation(location.getWorld()));
        }
        int n2 = Math.max(4, Math.min(32, (int)Math.ceil(d2 * 2.0)));
        tN tN2 = null;
        double d3 = Double.MAX_VALUE;
        for (int i2 = 1; i2 <= n2; ++i2) {
            double d4 = (double)i2 / (double)n2;
            Vector vector4 = vector.clone().add(vector3.clone().multiply(d4));
            Location location3 = vector4.toLocation(location.getWorld());
            tN tN3 = this.a(location, location2, location3);
            if (tN3 == null || !(tN3.dny.getMaxY() < d3)) continue;
            d3 = tN3.dny.getMaxY();
            tN2 = tN3;
        }
        return tN2;
    }

    private tN a(Location location, Location location2, Location location3) {
        int n2 = (int)Math.floor(location3.getX() - 0.980000011920929);
        int n3 = (int)Math.floor(location3.getX() + 0.980000011920929);
        int n4 = Math.max(location3.getWorld().getMinHeight(), (int)Math.floor(location3.getY() - 1.25));
        int n5 = Math.min(location3.getWorld().getMaxHeight() - 1, (int)Math.floor(location3.getY() + 1.25));
        int n6 = (int)Math.floor(location3.getZ() - 0.980000011920929);
        int n7 = (int)Math.floor(location3.getZ() + 0.980000011920929);
        tN tN2 = null;
        double d2 = Double.MAX_VALUE;
        for (int i2 = n4; i2 <= n5; ++i2) {
            for (int i3 = n2; i3 <= n3; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    Block block = location3.getWorld().getBlockAt(i3, i2, i4);
                    BoundingBox boundingBox = this.am(block);
                    if (boundingBox == null || !this.a(boundingBox, location3) || !this.a(location, location2, boundingBox) || !(boundingBox.getMaxY() < d2)) continue;
                    d2 = boundingBox.getMaxY();
                    tN2 = new tN(block, boundingBox, location3.clone());
                }
            }
        }
        return tN2;
    }

    private boolean a(Location location, Location location2, BoundingBox boundingBox) {
        double d2 = location.getY() + 1.8;
        double d3 = location2.getY();
        double d4 = location2.getY() + 1.8;
        return boundingBox.getMaxY() >= d2 - 0.25 && boundingBox.getMinY() <= d4 + 0.15 && d3 >= boundingBox.getMaxY() - 0.25 && location.getY() < boundingBox.getMaxY() - 0.05;
    }

    private Location a(Location location, Location location2, tN tN2) {
        BoundingBox boundingBox = tN2.dny;
        double d2 = boundingBox.getMinY() - 1.8 - 0.06;
        Vector vector = location.toVector().subtract(location2.toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() > 1.0E-6) {
            vector.normalize();
        }
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        double[] dArray = new double[]{0.0, 0.35, 0.7, 1.05};
        double[] dArray2 = new double[]{0.0, 0.35, -0.35};
        double[] dArray3 = new double[]{0.0, -0.25, -0.5, -0.85, -1.2};
        for (double d3 : dArray) {
            for (double d4 : dArray2) {
                double d5 = location2.getX() + vector.getX() * d3 + vector2.getX() * d4;
                double d6 = location2.getZ() + vector.getZ() * d3 + vector2.getZ() * d4;
                for (double d7 : dArray3) {
                    Location location3 = new Location(location2.getWorld(), d5, d2 + d7, d6, location2.getYaw(), location2.getPitch());
                    if (!this.ar(location3)) continue;
                    return location3;
                }
            }
        }
        return null;
    }

    private boolean a(BoundingBox boundingBox, Location location) {
        return boundingBox.getMaxX() > location.getX() - 0.980000011920929 && boundingBox.getMinX() < location.getX() + 0.980000011920929 && boundingBox.getMaxZ() > location.getZ() - 0.980000011920929 && boundingBox.getMinZ() < location.getZ() + 0.980000011920929;
    }

    private boolean g(Location location, Player player) {
        if (location.getY() <= player.getLocation().getY() + 2.0) {
            return false;
        }
        return this.u(player, 3) && this.h(location, player.getLocation()) < 3.0;
    }

    private tR h(Location location, double d2) {
        if (location == null || location.getWorld() == null || d2 <= 1.8) {
            return null;
        }
        double d3 = location.getY() + 1.8;
        double d4 = Math.min((double)location.getWorld().getMaxHeight(), location.getY() + d2);
        int n2 = (int)Math.floor(location.getX() - (double)0.3f);
        int n3 = (int)Math.floor(location.getX() + (double)0.3f);
        int n4 = Math.max(location.getWorld().getMinHeight(), (int)Math.floor(d3));
        int n5 = Math.min(location.getWorld().getMaxHeight() - 1, (int)Math.ceil(d4));
        int n6 = (int)Math.floor(location.getZ() - (double)0.3f);
        int n7 = (int)Math.floor(location.getZ() + (double)0.3f);
        BoundingBox boundingBox = new BoundingBox(location.getX() - (double)0.3f, d3, location.getZ() - (double)0.3f, location.getX() + (double)0.3f, d4, location.getZ() + (double)0.3f);
        tR tR2 = null;
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    double d5;
                    Block block = location.getWorld().getBlockAt(i2, i3, i4);
                    BoundingBox boundingBox2 = this.am(block);
                    if (boundingBox2 == null || boundingBox2.getMaxX() <= boundingBox.getMinX() || boundingBox2.getMinX() >= boundingBox.getMaxX() || boundingBox2.getMaxZ() <= boundingBox.getMinZ() || boundingBox2.getMinZ() >= boundingBox.getMaxZ() || boundingBox2.getMaxY() <= d3 + 1.0E-4 || boundingBox2.getMinY() >= d4 || (d5 = boundingBox2.getMinY() - location.getY()) < 1.7990000000000002 || tR2 != null && !(d5 < tR2.NG())) continue;
                    tR2 = new tR(block, d5);
                }
            }
        }
        return tR2;
    }

    private Location e(Location location, Location location2, double d2) {
        return this.a(location, d2, this.ac(location, location2));
    }

    private Location f(Location location, Location location2, double d2) {
        Vector vector = location.toVector().subtract(location2.toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            vector = this.ac(location, location2).multiply(-1.0);
        }
        return this.a(location, d2, vector.normalize());
    }

    private Location a(Location location, double d2, Vector vector) {
        Location location2 = null;
        double d3 = -1.7976931348623157E308;
        for (double d4 = 3.0; d4 <= 24.0; d4 += 2.0) {
            Location location3 = null;
            double d5 = -1.7976931348623157E308;
            for (int i2 = 0; i2 < 16; ++i2) {
                double d6;
                Vector vector2 = this.f(vector, (double)i2 * 0.39269908169872414);
                Location location4 = location.clone().add(vector2.clone().multiply(d4));
                Location location5 = this.c(location4, location.getY(), 3.0, 4.0);
                if (location5 == null || !this.ad(location, location5)) continue;
                tR tR2 = this.h(location5, 24.0);
                double d7 = vector.dot(vector2);
                if (tR2 == null) {
                    d6 = d7 * 2.0 - Math.abs(location5.getY() - location.getY()) * 0.6;
                    if (!(d6 > d5)) continue;
                    d5 = d6;
                    location3 = location5;
                    continue;
                }
                d6 = tR2.NG() - d2;
                double d8 = d6 * 8.0 + d4 * 0.35 + d7;
                if (!(d8 > d3)) continue;
                d3 = d8;
                location2 = location5;
            }
            if (location3 == null) continue;
            return location3;
        }
        return location2;
    }

    private Location g(Location location, Location location2, double d2) {
        if (d2 < 9.0) {
            return null;
        }
        double d3 = Math.min(5.0, d2 - 1.8 - 0.55);
        if (d3 < 3.5) {
            return null;
        }
        Location location3 = location.clone().add(0.0, d3, 0.0);
        if (!this.ae(location, location3)) {
            return null;
        }
        Vector vector = this.ac(location, location2);
        Location location4 = null;
        double d4 = -1.7976931348623157E308;
        for (double d5 = 8.0; d5 <= 24.0; d5 += 4.0) {
            Location location5 = null;
            double d6 = -1.7976931348623157E308;
            for (int i2 = 0; i2 < 16; ++i2) {
                double d7;
                double d8;
                Vector vector2 = this.f(vector, (double)i2 * 0.39269908169872414);
                Location location6 = location.clone().add(vector2.clone().multiply(d5));
                Location location7 = this.c(location6, location.getY(), 5.0, 8.0);
                if (location7 == null) continue;
                Location location8 = location7.clone();
                location8.setY(Math.max(location7.getY() + 3.2, location3.getY()));
                if (!this.ae(location3, location8)) continue;
                tR tR2 = this.h(location7, 24.0);
                double d9 = vector.dot(vector2);
                if (tR2 == null) {
                    d8 = d9 * 2.0 - Math.abs(location7.getY() - location.getY()) * 0.3;
                    if (!(d8 > d6)) continue;
                    d6 = d8;
                    location5 = location7;
                    continue;
                }
                d8 = tR2.NG() - d2;
                if (d8 <= 0.25 || !((d7 = d8 * 8.0 + d5 * 0.25 + d9) > d4)) continue;
                d4 = d7;
                location4 = location7;
            }
            if (location5 == null) continue;
            return location5;
        }
        return location4;
    }

    private Vector ac(Location location, Location location2) {
        Vector vector;
        if (location != null && location2 != null && location.getWorld() == location2.getWorld() && (vector = location2.toVector().subtract(location.toVector()).setY(0.0)).lengthSquared() > 0.01) {
            return vector.normalize();
        }
        vector = location == null ? new Vector(1.0, 0.0, 0.0) : location.getDirection().setY(0.0);
        return vector.lengthSquared() > 0.01 ? vector.normalize() : new Vector(1.0, 0.0, 0.0);
    }

    private Vector f(Vector vector, double d2) {
        double d3 = Math.cos(d2);
        double d4 = Math.sin(d2);
        return new Vector(vector.getX() * d3 - vector.getZ() * d4, 0.0, vector.getX() * d4 + vector.getZ() * d3).normalize();
    }

    private Location c(Location location, double d2, double d3, double d4) {
        if (location == null || location.getWorld() == null) {
            return null;
        }
        int n2 = Math.min(location.getWorld().getMaxHeight() - 1, (int)Math.floor(d2 + d3));
        int n3 = Math.max(location.getWorld().getMinHeight(), (int)Math.floor(d2 - d4 - 1.0));
        for (int i2 = n2; i2 >= n3; --i2) {
            Location location2;
            double d5;
            Block block = location.getWorld().getBlockAt(location.getBlockX(), i2, location.getBlockZ());
            BoundingBox boundingBox = this.am(block);
            if (boundingBox == null || location.getX() <= boundingBox.getMinX() + 0.001 || location.getX() >= boundingBox.getMaxX() - 0.001 || location.getZ() <= boundingBox.getMinZ() + 0.001 || location.getZ() >= boundingBox.getMaxZ() - 0.001 || (d5 = (location2 = new Location(location.getWorld(), location.getX(), boundingBox.getMaxY(), location.getZ(), location.getYaw(), location.getPitch())).getY() - d2) > d3 + 0.001 || d5 < -d4 - 0.001 || !this.ar(location2)) continue;
            return location2;
        }
        return null;
    }

    private boolean ad(Location location, Location location2) {
        Vector vector = location2.toVector().subtract(location.toVector()).setY(0.0);
        double d2 = vector.length();
        if (d2 < 0.1) {
            return true;
        }
        Vector vector2 = vector.normalize();
        double d3 = location.getY();
        int n2 = Math.max(1, (int)Math.ceil(d2 / 0.55));
        for (int i2 = 1; i2 <= n2; ++i2) {
            double d4 = Math.min(d2, (double)i2 * d2 / (double)n2);
            Location location3 = location.clone().add(vector2.clone().multiply(d4));
            Location location4 = this.c(location3, d3, 1.05, 1.55);
            if (location4 == null) {
                return false;
            }
            d3 = location4.getY();
        }
        return true;
    }

    private boolean e(Location location, int n2) {
        if (location == null || location.getWorld() == null) {
            return false;
        }
        for (int i2 = 1; i2 <= n2; ++i2) {
            if (this.an(location.clone().add(0.0, (double)i2, 0.0).getBlock())) continue;
            return false;
        }
        return this.ae(location, location.clone().add(0.0, (double)n2, 0.0));
    }

    private boolean u(Player player, int n2) {
        if (player == null || player.getWorld() == null) {
            return true;
        }
        Location location = player.getLocation();
        for (int i2 = 2; i2 <= n2 + 1; ++i2) {
            if (this.an(location.clone().add(0.0, (double)i2, 0.0).getBlock())) continue;
            return true;
        }
        return false;
    }

    private boolean ar(Location location) {
        if (location == null || location.getWorld() == null || !location.getWorld().getWorldBorder().isInside(location) || location.getY() < (double)location.getWorld().getMinHeight() || location.getY() + 1.8 >= (double)location.getWorld().getMaxHeight()) {
            return false;
        }
        BoundingBox boundingBox = new BoundingBox(location.getX() - (double)0.3f, location.getY(), location.getZ() - (double)0.3f, location.getX() + (double)0.3f, location.getY() + 1.8, location.getZ() + (double)0.3f);
        int n2 = (int)Math.floor(boundingBox.getMinX());
        int n3 = (int)Math.floor(boundingBox.getMaxX());
        int n4 = (int)Math.floor(boundingBox.getMinY());
        int n5 = (int)Math.floor(boundingBox.getMaxY());
        int n6 = (int)Math.floor(boundingBox.getMinZ());
        int n7 = (int)Math.floor(boundingBox.getMaxZ());
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    BoundingBox boundingBox2 = this.am(location.getWorld().getBlockAt(i2, i3, i4));
                    if (boundingBox2 == null || !boundingBox2.overlaps(boundingBox)) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private boolean ae(Location location, Location location2) {
        if (location == null || location2 == null || location.getWorld() == null || location2.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return false;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 1.0E-6) {
            return this.ar(location2);
        }
        int n2 = Math.max(2, Math.min(160, (int)Math.ceil(d2 / 0.22)));
        for (int i2 = 0; i2 <= n2; ++i2) {
            double d3 = (double)i2 / (double)n2;
            Location location3 = location.clone().add(vector.clone().multiply(d3));
            if (this.ar(location3)) continue;
            return false;
        }
        return true;
    }

    private boolean an(Block block) {
        return block == null || block.isPassable() || block.getType().isAir();
    }

    private BoundingBox am(Block block) {
        if (block == null || this.an(block)) {
            return null;
        }
        try {
            BoundingBox boundingBox = block.getBoundingBox();
            if (boundingBox != null && boundingBox.getVolume() > 0.0) {
                return boundingBox;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!block.getType().isSolid()) {
            return null;
        }
        return new BoundingBox((double)block.getX(), (double)block.getY(), (double)block.getZ(), (double)block.getX() + 1.0, (double)block.getY() + 1.0, (double)block.getZ() + 1.0);
    }

    private boolean aj(Player player, nM nM2, long l2) {
        ItemStack itemStack = player.getInventory().getChestplate();
        int n2 = -1;
        if (itemStack == null || itemStack.getType() != Material.ELYTRA) {
            if (nM2.tU()) {
                n2 = this.t(player, Material.ELYTRA);
                itemStack = n2 < 0 ? null : player.getInventory().getItem(n2);
            } else {
                n2 = 7;
                itemStack = player.getInventory().getItem(7);
            }
        }
        if (itemStack == null || itemStack.getType() != Material.ELYTRA || this.ai(itemStack)) {
            nM2.cgf = true;
            nM2.cfH = false;
            return false;
        }
        if (nM2.tU()) {
            if (n2 >= 0) {
                ItemStack itemStack2 = player.getInventory().getChestplate();
                player.getInventory().setItem(n2, itemStack2);
                nM2.cgg = n2;
            }
        } else {
            ItemStack itemStack3 = player.getInventory().getChestplate();
            player.getInventory().setItem(7, itemStack3);
        }
        player.getInventory().setChestplate(itemStack);
        nM2.cfH = true;
        nM2.cgf = false;
        nM2.cgh = false;
        nM2.cge = false;
        nM2.cfC = l2;
        this.a(player, nM2, 0);
        this.a(player.getLocation(), Sound.ITEM_ARMOR_EQUIP_ELYTRA, 0.8f, 1.0f);
        return true;
    }

    private void a(Player player, nM nM2, int n2) {
        this.dnq.BD().b((Entity)player, () -> {
            if (!player.isValid() || player.isDead() || !nM2.cfH || !this.bF(player) || this.ai(player.getInventory().getChestplate())) {
                return;
            }
            if (!this.bH(player)) {
                try {
                    player.setGliding(true);
                }
                catch (Exception exception) {
                    // empty catch block
                }
                return;
            }
            if (n2 < 14) {
                this.a(player, nM2, n2 + 1);
            }
        }, 1L);
    }

    private Location d(Player player, double d2) {
        Vector vector = player.getVelocity().clone();
        vector.setY(Math.max(-0.25, Math.min(0.25, vector.getY())));
        return player.getLocation().clone().add(vector.multiply(d2));
    }

    private Vector g(Vector vector, double d2) {
        double d3 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d3 > d2 && d3 > 1.0E-4) {
            double d4 = d2 / d3;
            vector.setX(vector.getX() * d4);
            vector.setZ(vector.getZ() * d4);
        }
        return vector;
    }

    private boolean bc(Player player, Player player2) {
        if (!this.bN(player)) {
            return false;
        }
        return this.dnq.BF().Dc().a(player, (LivingEntity)player2);
    }

    private boolean w(Player player, Player player2, nM nM2, long l2) {
        return this.bc(player2, player);
    }

    private tO bM(Player player) {
        ItemStack itemStack;
        ItemStack itemStack2 = player.getInventory().getItemInMainHand();
        ItemStack itemStack3 = player.getInventory().getItemInOffHand();
        ItemStack itemStack4 = itemStack2 != null && itemStack2.getType() == Material.SHIELD ? itemStack2.clone() : null;
        ItemStack itemStack5 = itemStack = itemStack3 != null && itemStack3.getType() == Material.SHIELD ? itemStack3.clone() : null;
        if (itemStack4 != null) {
            player.getInventory().setItemInMainHand(null);
        }
        if (itemStack != null) {
            player.getInventory().setItemInOffHand(null);
        }
        try {
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
        return new tO(itemStack4, itemStack);
    }

    private void a(Player player, tO tO2) {
        if (tO2 == null || player == null) {
            return;
        }
        if (tO2.ND() != null) {
            player.getInventory().setItemInMainHand(tO2.ND());
        }
        if (tO2.offHand() != null) {
            player.getInventory().setItemInOffHand(tO2.offHand());
        }
    }

    private boolean bN(Player player) {
        try {
            if (player.getCooldown(Material.SHIELD) > 0) {
                return false;
            }
            if (!player.isHandRaised()) {
                return false;
            }
            ItemStack itemStack = player.getActiveItem();
            return itemStack != null && itemStack.getType() == Material.SHIELD;
        }
        catch (Exception exception) {
            return false;
        }
    }

    private boolean i(Player player, Player player2) {
        try {
            return player.hasLineOfSight((Entity)player2);
        }
        catch (Exception exception) {
            return true;
        }
    }

    private Vector af(Location location, Location location2) {
        Vector vector = location2.toVector().subtract(location.toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return new Vector(1.0, 0.0, 0.0);
        }
        return vector.normalize();
    }

    private double h(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.sqrt(d2 * d2 + d3 * d3);
    }

    private double e(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return d2 * d2 + d3 * d3;
    }

    private void b(Player player, Player player2) {
        this.e(player, player2, false);
    }

    private void k(Player player, Player player2, nM nM2) {
        this.e(player, player2, true);
    }

    private void e(Player player, Player player2, boolean bl2) {
        nM nM2 = this.bO(player);
        Location location = this.c(player, player2, nM2, bl2);
        this.a(player, location, nM2, bl2);
    }

    private Location c(Player player, Player player2, nM nM2, boolean bl2) {
        double d2;
        tM tM2 = this.b(nM2, bl2);
        Location location = this.d(player2, tM2.NB());
        double d3 = player2.getLocation().getY() + (bl2 ? 0.95 : 1.05);
        if (qd.f1(player2)) {
            Location location2 = qd.f0(player2);
            double d4 = location.getY() - player2.getLocation().getY();
            d3 = location2.getY() + d4;
        }
        double d5 = d2 = bl2 ? tM2.NA() : tM2.Nz();
        if (nM2 != null) {
            this.a(nM2, tM2, d2);
            location.add((double)nM2.cfO * 0.018, (double)nM2.cfP * 0.012, 0.0);
        } else {
            location.add(this.f(-d2, d2) * 0.018, this.f(-d2, d2) * 0.012, 0.0);
        }
        location.setY(d3);
        return location;
    }

    private void a(nM nM2, tM tM2, double d2) {
        long l2 = System.currentTimeMillis();
        if (l2 - nM2.cfN < tM2.Nw()) {
            return;
        }
        nM2.cfN = l2;
        nM2.cfO = (float)this.f(-d2, d2);
        nM2.cfP = (float)this.f(-d2 * 0.65, d2 * 0.65);
    }

    private tM b(nM nM2, boolean bl2) {
        int n2 = nM2 == null ? 2 : nM2.ux();
        return switch (n2) {
            case 0 -> {
                if (bl2) {
                    yield new tM(190L, 16.0f, 12.0f, 3.4, 1.2, 0.08);
                }
                yield new tM(240L, 7.5f, 5.0f, 4.8, 1.8, 0.03);
            }
            case 1 -> {
                if (bl2) {
                    yield new tM(135L, 24.0f, 17.0f, 2.1, 0.65, 0.14);
                }
                yield new tM(175L, 11.5f, 8.0f, 3.0, 1.1, 0.08);
            }
            case 3 -> {
                if (bl2) {
                    yield new tM(50L, 48.0f, 34.0f, 0.5, 0.16, 0.3);
                }
                yield new tM(70L, 25.0f, 17.0f, 0.9, 0.28, 0.18);
            }
            default -> bl2 ? new tM(85L, 34.0f, 24.0f, 1.1, 0.35, 0.22) : new tM(115L, 17.0f, 12.0f, 1.7, 0.55, 0.12);
        };
    }

    private nM bO(Player player) {
        if (player == null || !nM.ak(player)) {
            return null;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 == null || !ud2.o(nM.class)) {
            return null;
        }
        return ud2.ah(nM.class);
    }

    private double f(double d2, double d3) {
        return ThreadLocalRandom.current().nextDouble(d2, d3);
    }

    private float ag(Location location, Location location2) {
        Vector vector = this.af(location, location2);
        return (float)Math.toDegrees(Math.atan2(-vector.getX(), vector.getZ()));
    }

    private void j(Player player, Vector vector) {
        if (vector == null || vector.lengthSquared() < 0.001) {
            return;
        }
        Vector vector2 = vector.clone().normalize();
        float f2 = (float)Math.toDegrees(Math.atan2(-vector2.getX(), vector2.getZ()));
        float f3 = (float)Math.toDegrees(-Math.asin(vector2.getY()));
        f3 = Math.max(-90.0f, Math.min(90.0f, f3));
        player.setRotation(f2, f3);
    }

    private void o(Player player, Location location) {
        this.a(player, location, this.bO(player), false);
    }

    private void a(Player player, Location location, nM nM2, boolean bl2) {
        Location location2 = player.getEyeLocation();
        Vector vector = location.toVector().subtract(location2.toVector());
        if (vector.lengthSquared() < 0.001) {
            return;
        }
        vector.normalize();
        tM tM2 = this.b(nM2, bl2);
        float f2 = (float)Math.toDegrees(Math.atan2(-vector.getX(), vector.getZ()));
        float f3 = (float)Math.toDegrees(-Math.asin(vector.getY()));
        double d2 = (double)System.currentTimeMillis() * 0.004 + (double)(player.getUniqueId().getLeastSignificantBits() & 0x1FL);
        double d3 = bl2 ? tM2.NA() : tM2.Nz();
        float f4 = tL.s((f2 += (float)(Math.sin(d2) * d3 * 0.09)) - player.getLocation().getYaw());
        float f5 = (f3 += (float)(Math.cos(d2 * 0.7) * d3 * 0.06)) - player.getLocation().getPitch();
        float f6 = tL.f(f4, tM2.Nx());
        float f7 = tL.f(f5, tM2.Ny());
        float f8 = Math.max(-90.0f, Math.min(90.0f, player.getLocation().getPitch() + f7));
        player.setRotation(player.getLocation().getYaw() + f6, f8);
    }

    private static float f(float f2, float f3) {
        float f4 = Math.abs(f2);
        if (f4 <= 0.001f) {
            return 0.0f;
        }
        float f5 = 0.35f + Math.min(0.85f, f4 / 80.0f);
        float f6 = Math.max(0.4f, f3 * f5);
        return Math.signum(f2) * Math.min(f4, f6);
    }

    private static float s(float f2) {
        if ((f2 %= 360.0f) >= 180.0f) {
            f2 -= 360.0f;
        }
        if (f2 < -180.0f) {
            f2 += 360.0f;
        }
        return f2;
    }

    private void p(Player player, Location location) {
        Location location2 = player.getEyeLocation();
        Vector vector = location.toVector().subtract(location2.toVector());
        if (vector.lengthSquared() < 0.001) {
            return;
        }
        double d2 = vector.getX() * vector.getX() + vector.getZ() * vector.getZ();
        if (d2 < 0.04) {
            Vector vector2 = player.getLocation().getDirection().setY(0.0);
            if (vector2.lengthSquared() < 0.001) {
                vector2 = new Vector(1.0, 0.0, 0.0);
            }
            location = location.clone().add(vector2.normalize().multiply(0.2));
        }
        this.a(player, location, this.bO(player), true);
    }
}

