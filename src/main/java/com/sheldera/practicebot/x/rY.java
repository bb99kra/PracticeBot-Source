/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rZ;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sa;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public final class rY {
    private static final double cUa = 3.0;
    private static final double cUb = 4.0;
    private static final long cUc = 600L;
    private static final long cUd = 400L;
    private static final long cUe = 260L;
    private static final double cUf = -0.15;
    private static final long cUg = 1200L;
    private static final long cUh = 420L;
    private static final double cUi = 4.55;
    private static final double cUj = 3.05;
    private static final long cUk = 650L;
    private static final long cUl = 500L;
    private static final long cUm = 1000L;
    private static final long cUn = 3000L;
    private static final int cUo = 100;
    private final rl cUp;
    private final ThreadLocal<sa> cUq = ThreadLocal.withInitial(sa::new);

    public rY(rl rl2) {
        this.cUp = rl2;
    }

    public void p(sR sR2) {
        if (sR2 == null) {
            return;
        }
        this.q(sR2);
        sR2.dbs = false;
        sR2.dbu = 0;
        sR2.dbt = 0L;
        sR2.daC = false;
        sR2.daE = null;
        sR2.daF = 0;
        sR2.daG = false;
    }

    public boolean r(sR sR2, long l2) {
        if (sR2 == null || sR2.cZK == 0L) {
            return false;
        }
        if (l2 >= sR2.cZI) {
            this.q(sR2);
            return false;
        }
        return true;
    }

    public long a(Player player, sR sR2, qQ qQ2, long l2) {
        long l3;
        if (sR2 == null) {
            return 0L;
        }
        sR2.cZK = l3 = ++sR2.cZJ;
        long l4 = Math.max(260L, this.c(player, sR2, qQ2, l2) + 180L);
        sR2.cZI = l2 + l4;
        return l3;
    }

    public boolean b(sR sR2, long l2, long l3) {
        return l2 != 0L && this.r(sR2, l3) && sR2.cZK == l2;
    }

    public boolean b(Player player, sR sR2, qQ qQ2, long l2) {
        return this.c(player, sR2, qQ2, l2) <= 0L;
    }

    public long c(Player player, sR sR2, qQ qQ2, long l2) {
        if (player == null || sR2 == null) {
            return Long.MAX_VALUE;
        }
        if (this.e(sR2, qQ2, l2)) {
            return 0L;
        }
        if (sR2.cZL > 0L && l2 - sR2.cZL <= 900L && sR2.cZB < sR2.cZL) {
            return 0L;
        }
        long l3 = Math.max(0L, l2 - sR2.cZB);
        return Math.max(0L, this.c(player, qQ2) - l3);
    }

    private boolean e(sR sR2, qQ qQ2, long l2) {
        if (sR2 == null || sR2.cZy <= 0L) {
            return false;
        }
        if (sR2.cZH >= sR2.cZy) {
            return false;
        }
        long l3 = l2 - sR2.cZy;
        return l3 >= 0L && l3 <= this.q(qQ2);
    }

    private long q(qQ qQ2) {
        long l2 = qQ2 == null ? 500L : Math.max(100L, qQ2.HW());
        long l3 = qQ2 == null ? 0L : Math.max(0L, qQ2.HQ());
        long l4 = Math.max(220L, Math.min(520L, Math.round((double)l2 * 0.6)));
        return Math.max(l4, Math.min(520L, l3 + 120L));
    }

    private void v(sR sR2, long l2) {
        if (sR2 == null || sR2.cZy <= 0L) {
            return;
        }
        if (l2 - sR2.cZy >= 0L && l2 - sR2.cZy <= 650L) {
            sR2.cZH = sR2.cZy;
        }
    }

    private long c(Player player, qQ qQ2) {
        long l2 = qQ2 == null ? 0L : Math.max(0L, qQ2.HW());
        return Math.max(l2, this.d1(player));
    }

    private long d1(Player player) {
        return Math.max(50L, Math.round(1000.0 / this.e0(player)));
    }

    private double e0(Player player) {
        AttributeInstance attributeInstance = player.getAttribute(Attribute.ATTACK_SPEED);
        double d2 = attributeInstance != null ? attributeInstance.getValue() : 4.0;
        return d2 > 0.01 ? d2 : 4.0;
    }

    public void q(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.cZK = 0L;
        sR2.cZI = 0L;
    }

    private void a(ud ud2, Player player, Player player2, sR sR2, long l2, String string, boolean bl2, String string2) {
    }

    private void b(ud ud2, Player player, Player player2, sR sR2) {
        Location location;
        if (sR2 != null) {
            long l2 = System.currentTimeMillis();
            if (this.w(sR2, l2)) {
                return;
            }
            sR2.dbf = null;
            sR2.dbg = 0L;
            sR2.daB = false;
            sR2.daJ = false;
            sR2.dbC = false;
            this.cUp.o(sR2);
            this.cUp.n(sR2);
            this.cUp.r(sR2);
        }
        if ((location = this.cUp.p1(player2)) != null) {
            this.cUp.a(ud2, player, player2, sR2, 4.55);
        }
    }

    private boolean ak(Player player, Player player2) {
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        if (location.getBlockX() != location2.getBlockX() || location.getBlockY() != location2.getBlockY() || location.getBlockZ() != location2.getBlockZ()) {
            return false;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        vector.setY(0.0);
        return vector.lengthSquared() <= 0.17639999999999997;
    }

    private boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, String string) {
        boolean bl2;
        if (!this.cUp.k(qQ2)) {
            return false;
        }
        if (this.ak(player, player2)) {
            return false;
        }
        boolean bl3 = sR2 != null && (sR2.dbS || sR2.dbT || sR2.dci > l2 || sR2.dbK > 0L && l2 - sR2.dbK <= 900L);
        boolean bl4 = bl2 = sR2 != null && this.cUp.p(player, player2, qQ2, sR2, l2);
        if (bl3 || bl2) {
            this.a(ud2, player, player2, sR2, l2, string, false, "ANCHORING_SUPPRESSED_MELEE");
            this.p(sR2);
            return true;
        }
        return false;
    }

    private boolean b(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, String string) {
        sc sc2 = this.cUp.k(player, player2, qQ2, sR2, l2);
        if (!sc2.Kw()) {
            return false;
        }
        this.a(ud2, player, player2, sR2, l2, string, false, "SELF_DAMAGE_UNSAFE_RECOVERY");
        this.p(sR2);
        return true;
    }

    private boolean ar(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (this.w(sR2, l2)) {
            return false;
        }
        if (!this.cUp.Ip().F(player2)) {
            return false;
        }
        if (this.cUp.l(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (this.cUp.k(qQ2) && !this.ak(player, player2)) {
            boolean bl2 = sR2.dbS || sR2.dbT || sR2.dci > l2 || sR2.dbK > 0L && l2 - sR2.dbK <= 900L;
            boolean bl3 = this.cUp.p(player, player2, qQ2, sR2, l2);
            if (bl2 || bl3) {
                return false;
            }
        }
        return !this.cUp.q(player, player2, qQ2, sR2, l2) || this.g(player, player2, sR2);
    }

    private boolean g(Player player, Player player2, sR sR2) {
        if (player == null || player2 == null || sR2 == null) {
            return false;
        }
        if (sR2.daJ || sR2.dbC || sR2.dbT || sR2.dbS) {
            return false;
        }
        return player.getLocation().distance(player2.getLocation()) <= 3.35;
    }

    private boolean w(sR sR2, long l2) {
        return sR2 != null && (sR2.daB || sR2.daJ || sR2.dbC || l2 <= sR2.deh);
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, nM nM2, long l2) {
        if (player == null || player2 == null || sR2 == null || nM2 == null || !nM2.wy()) {
            return false;
        }
        if (!this.cUp.Ip().F(player2)) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        if (!this.al(player2, player)) {
            this.ab(sR2);
            return false;
        }
        if (!this.d(sR2, player2, l2)) {
            return false;
        }
        this.x(sR2, l2);
        this.cUp.a(ud2, player, player2, sR2, 3.8);
        double d2 = player.getLocation().distance(player2.getLocation());
        boolean bl2 = this.cUp.Im().o(player.getEyeLocation(), player2.getEyeLocation());
        if (d2 > 3.4 || !bl2) {
            player.setSprinting(true);
            this.cUp.s(ud2, player, player2, qQ2, sR2, l2);
            return true;
        }
        if (l2 - sR2.cZC < 650L) {
            return true;
        }
        if (!this.cUp.Ip().N(player)) {
            return false;
        }
        this.cUp.b(ud2, player, player2, sR2, 3.8);
        player.setSprinting(true);
        player.swingMainHand();
        this.a(player2, l2);
        sR2.cZC = l2;
        sR2.cZB = l2;
        sR2.cZD = l2 + 500L;
        this.ab(sR2);
        this.cUp.x1(player);
        return true;
    }

    private boolean d(sR sR2, Player player, long l2) {
        if (sR2.cZE == null || !player.getUniqueId().equals(sR2.cZE) || sR2.cZG <= 0L) {
            sR2.cZE = player.getUniqueId();
            sR2.cZF = l2;
            long l3 = Math.max(0L, 2000L);
            long l4 = 1000L + (l3 == 0L ? 0L : (long)this.cUp.Ib().nextInt((int)l3 + 1));
            sR2.cZG = l2 + l4;
            return false;
        }
        return l2 >= sR2.cZG;
    }

    private void ab(sR sR2) {
        sR2.cZE = null;
        sR2.cZF = 0L;
        sR2.cZG = 0L;
    }

    private void x(sR sR2, long l2) {
        this.p(sR2);
        sR2.daB = false;
        sR2.daJ = false;
        sR2.dbC = false;
        sR2.dbS = false;
        sR2.dbT = false;
        sR2.dbf = null;
        sR2.dbg = 0L;
        sR2.deh = 0L;
        sR2.cZD = l2 + 500L;
        this.cUp.o(sR2);
        this.cUp.n(sR2);
        this.cUp.r(sR2);
    }

    private boolean al(Player player, Player player2) {
        if (!this.R(player)) {
            return false;
        }
        return this.cUp.Ia().BF().Dc().a(player, (LivingEntity)player2);
    }

    private boolean R(Player player) {
        try {
            if (player.getCooldown(Material.SHIELD) > 0) {
                return false;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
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

    private void a(Player player, long l2) {
        nM nM2;
        try {
            player.setCooldown(Material.SHIELD, 100);
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 != null && ud2.o(nM.class) && (nM2 = ud2.ah(nM.class)) != null) {
            nM2.cdz = l2 + 5000L;
            nM2.cdG = false;
            nM2.cdH = false;
            this.cUp.Ia().BF().Dc().i1(player);
        }
        player.getWorld().playSound(player.getLocation(), Sound.ITEM_SHIELD_BREAK, SoundCategory.PLAYERS, 1.0f, 1.0f);
    }

    private boolean as(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (!this.ar(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (!this.cUp.Ip().M(player)) {
            return false;
        }
        if (!this.b(player, sR2, qQ2, l2)) {
            return false;
        }
        this.cUp.b(null, player, player2, sR2, 3.35);
        this.cUp.Ia().BF().Db().l(player, player2);
        player.swingMainHand();
        this.v(sR2, l2);
        return true;
    }

    private boolean at(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (!this.ar(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (!this.cUp.Ip().b(player, Material.MACE)) {
            return false;
        }
        this.cUp.b(null, player, player2, sR2, 4.35);
        this.cUp.Ia().BF().Db().l(player, player2);
        player.swingMainHand();
        return true;
    }

    private void t(Player player, sR sR2) {
        this.q(sR2);
        if (player == null || !player.isValid() || player.isDead()) {
            return;
        }
        player.setSprinting(true);
        this.cUp.v0(player);
    }

    private void u(Player player, sR sR2) {
        this.cUp.Ia().BD().b((Entity)player, () -> {
            if (player == null || !player.isValid() || player.isDead()) {
                return;
            }
            if (this.r(sR2, System.currentTimeMillis())) {
                return;
            }
            player.setSprinting(true);
            this.cUp.v0(player);
        }, 2L);
    }

    private void a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, boolean bl2, int n2) {
        this.cUp.Ia().BD().b((Entity)player, () -> this.b(ud2, player, player2, qQ2, sR2, l2, bl2), (long)n2);
    }

    private void b(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, boolean bl2) {
        long l3 = System.currentTimeMillis();
        if (!this.cUp.F(player2)) {
            this.t(player, sR2);
            return;
        }
        if (!this.b(sR2, l2, l3)) {
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "PENDING_SWORD_EXPIRED");
            return;
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "INVALID_ENTITY");
            this.t(player, sR2);
            return;
        }
        if (this.b(ud2, player, player2, qQ2, sR2, l3, "pendingSwordExecution")) {
            this.t(player, sR2);
            return;
        }
        this.b(ud2, player, player2, sR2);
        if (this.cUp.q(player, player2, qQ2, sR2, l3) && !this.g(player, player2, sR2)) {
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "MELEE_SUPPRESSED");
            this.t(player, sR2);
            return;
        }
        if (!this.cUp.Im().o(player.getEyeLocation(), player2.getEyeLocation())) {
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "NO_LOS");
            this.t(player, sR2);
            return;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        if (d2 > 3.3) {
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "OUT_OF_RANGE");
            this.t(player, sR2);
            return;
        }
        if (!this.cUp.Ip().M(player)) {
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "NO_SWORD");
            this.t(player, sR2);
            return;
        }
        long l4 = this.c(player, sR2, qQ2, l3);
        if (l4 > 0L) {
            long l5 = l3 + l4;
            if (l5 >= sR2.cZI) {
                this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "ATTACK_DELAY_EXPIRED_PENDING_WINDOW");
                this.t(player, sR2);
                return;
            }
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "WAITING_ATTACK_DELAY=" + l4 + "ms");
            int n2 = Math.max(1, (int)Math.ceil((double)l4 / 50.0));
            this.a(ud2, player, player2, qQ2, sR2, l2, bl2, n2);
            return;
        }
        this.b(ud2, player, player2, sR2);
        player.setSprinting(bl2);
        this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", true, "EXECUTE_SWORD_ATTACK");
        if (!this.as(player, player2, qQ2, sR2, l3)) {
            this.a(ud2, player, player2, sR2, l3, "pendingSwordExecution", false, "DIRECT_ATTACK_FAILED");
            this.t(player, sR2);
            return;
        }
        sR2.cZB = l3;
        this.a(sR2, player, player2, l3);
        this.q(sR2);
        this.u(player, sR2);
    }

    public boolean d(Player player, sR sR2, qQ qQ2, long l2) {
        if (!this.cUp.Ik().g(qQ2)) {
            return false;
        }
        if (this.cUp.C(player)) {
            return false;
        }
        if (player.getVelocity().getY() >= -0.15) {
            return false;
        }
        double d2 = this.v1(player);
        double d3 = 0.0;
        if (sR2.cZY > 0.0) {
            d3 = sR2.cZY - player.getLocation().getY();
        }
        if (d2 < 2.0 && d3 < 2.0) {
            return false;
        }
        return l2 - sR2.cZL < 1200L || sR2.daG || sR2.daC || sR2.ceb > 1;
    }

    public boolean f(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (this.b(ud2, player, player2, qQ2, sR2, l2, "handleManualMaceSwap") || this.a(ud2, player, player2, qQ2, sR2, l2, "handleManualMaceSwap")) {
            sR2.dbs = false;
            this.cUp.Ip().a(player, Material.END_CRYSTAL);
            return false;
        }
        if (!this.cUp.Ik().g(qQ2)) {
            this.a(ud2, player, player2, sR2, l2, "handleManualMaceSwap", false, "MACE_DISABLED");
            sR2.dbs = false;
            this.cUp.Ip().a(player, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
            return false;
        }
        this.b(ud2, player, player2, sR2);
        if (this.cUp.q(player, player2, qQ2, sR2, l2) && !this.g(player, player2, sR2)) {
            this.a(ud2, player, player2, sR2, l2, "handleManualMaceSwap", false, "MELEE_SUPPRESSED");
            sR2.dbs = false;
            this.cUp.Ip().a(player, Material.END_CRYSTAL);
            return false;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        boolean bl2 = false;
        if (l2 > sR2.dbt) {
            bl2 = true;
        }
        if (sR2.dbu >= 2) {
            bl2 = true;
        }
        if (d2 > 5.5) {
            bl2 = true;
        }
        if (this.cUp.C(player) && sR2.dbu > 0) {
            bl2 = true;
        }
        if (bl2) {
            this.a(ud2, player, player2, sR2, l2, "handleManualMaceSwap", false, "MANUAL_MACE_END");
            sR2.dbs = false;
            sR2.dbv = l2;
            this.cUp.Ip().a(player, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
            return false;
        }
        this.cUp.Ip().a(player, Material.MACE);
        this.cUp.a(ud2, player, player2, sR2, 5.5);
        if (d2 <= 4.0 && l2 - sR2.cZN >= 600L) {
            if (this.cUp.Im().o(player.getEyeLocation(), player2.getEyeLocation())) {
                long l3 = System.currentTimeMillis();
                this.a(ud2, player, player2, sR2, l3, "handleManualMaceSwap.attack", true, "EXECUTE_MANUAL_MACE");
                if (this.at(player, player2, qQ2, sR2, l3)) {
                    sR2.cZN = l3;
                    ++sR2.dbu;
                } else {
                    this.a(ud2, player, player2, sR2, l3, "handleManualMaceSwap.attack", false, "DIRECT_ATTACK_FAILED");
                }
            } else {
                this.a(ud2, player, player2, sR2, l2, "handleManualMaceSwap.attack", false, "NO_LOS");
            }
        }
        return true;
    }

    public boolean b(ud ud2, Player player, Player player2, sR sR2, long l2, qQ qQ2) {
        if (!this.cUp.Ip().F(player2)) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "INVALID_TARGET");
            return false;
        }
        if (this.b(ud2, player, player2, qQ2, sR2, l2, "tryDtapAttack") || this.a(ud2, player, player2, qQ2, sR2, l2, "tryDtapAttack")) {
            return false;
        }
        this.b(ud2, player, player2, sR2);
        if (this.cUp.q(player, player2, qQ2, sR2, l2) && !this.g(player, player2, sR2)) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "MELEE_SUPPRESSED");
            return false;
        }
        if (this.r(sR2, l2)) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "PENDING_SWORD_ACTIVE");
            return false;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        if (d2 > 3.3) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "OUT_OF_RANGE");
            return false;
        }
        if (l2 - sR2.dei < 400L) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "DTAP_COOLDOWN=" + (400L - (l2 - sR2.dei)) + "ms");
            return false;
        }
        if (!this.cUp.Im().o(player.getEyeLocation(), player2.getEyeLocation())) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "NO_LOS");
            return false;
        }
        if (!this.cUp.Ip().M(player)) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "NO_SWORD");
            return false;
        }
        if (!this.b(player, sR2, qQ2, l2)) {
            this.a(ud2, player, player2, sR2, l2, "tryDtapAttack", false, "ATTACK_DELAY=" + this.c(player, sR2, qQ2, l2) + "ms");
            return false;
        }
        player.setSprinting(false);
        sR2.dej = false;
        sR2.dek = l2;
        sR2.dei = l2;
        this.b(ud2, player, player2, sR2);
        long l3 = this.a(player, sR2, qQ2, l2);
        this.a(ud2, player, player2, sR2, l2, "pendingSwordStart.dtap", true, "DTAP_PENDING_SWORD_STARTED");
        this.cUp.Ia().BD().b((Entity)player, () -> {
            long l3 = System.currentTimeMillis();
            if (!this.cUp.F(player2)) {
                this.t(player, sR2);
                return;
            }
            if (!this.b(sR2, l3, l3)) {
                this.a(ud2, player, player2, sR2, l3, "tryDtapAttack.phase", false, "PENDING_SWORD_EXPIRED");
                return;
            }
            if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
                this.a(ud2, player, player2, sR2, l3, "tryDtapAttack.phase", false, "INVALID_ENTITY");
                this.t(player, sR2);
                return;
            }
            if (this.b(ud2, player, player2, qQ2, sR2, l3, "tryDtapAttack.phase") || this.a(ud2, player, player2, qQ2, sR2, l3, "tryDtapAttack.phase")) {
                this.t(player, sR2);
                return;
            }
            double d2 = player.getLocation().distance(player2.getLocation());
            if (d2 > 3.5) {
                this.a(ud2, player, player2, sR2, l3, "tryDtapAttack.phase", false, "OUT_OF_RANGE");
                this.t(player, sR2);
                return;
            }
            this.b(ud2, player, player2, sR2);
            if (this.cUp.q(player, player2, qQ2, sR2, l3) && !this.g(player, player2, sR2)) {
                this.a(ud2, player, player2, sR2, l3, "tryDtapAttack.phase", false, "MELEE_SUPPRESSED");
                this.t(player, sR2);
                return;
            }
            player.setSprinting(true);
            Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0);
            if (vector.lengthSquared() > 0.01) {
                vector.normalize().multiply(0.15);
                Vector vector2 = player.getVelocity();
                vector2.setX(vector2.getX() + vector.getX());
                vector2.setZ(vector2.getZ() + vector.getZ());
                player.setVelocity(vector2);
            }
            this.a(ud2, player, player2, qQ2, sR2, l3, true, 1);
        }, 1L);
        return true;
    }

    public boolean g(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        long l3;
        if (this.b(ud2, player, player2, qQ2, sR2, l2, "tryFallingMaceAttack") || this.a(ud2, player, player2, qQ2, sR2, l2, "tryFallingMaceAttack")) {
            return false;
        }
        if (!this.cUp.Ik().g(qQ2)) {
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "MACE_DISABLED");
            return false;
        }
        if (!this.cUp.Ip().k(player, Material.MACE)) {
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "NO_MACE");
            return false;
        }
        if (!this.cUp.Ip().F(player2)) {
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "INVALID_TARGET");
            return false;
        }
        this.b(ud2, player, player2, sR2);
        if (this.cUp.q(player, player2, qQ2, sR2, l2) && !this.g(player, player2, sR2)) {
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "MELEE_SUPPRESSED");
            return false;
        }
        if (this.cUp.C(player)) {
            sR2.dal = 0;
            sR2.ddS = 0L;
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "BOT_ON_GROUND");
            return false;
        }
        double d2 = player.getVelocity().getY();
        if (d2 > -0.08) {
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "NOT_FALLING");
            return false;
        }
        double d3 = 0.0;
        if (sR2.cZY > 0.0) {
            d3 = sR2.cZY - player.getLocation().getY();
        }
        double d4 = this.v1(player);
        if (d3 < 2.0 && d4 < 2.0) {
            if (player.getInventory().getItemInMainHand().getType() == Material.MACE) {
                this.cUp.Ip().a(player, Material.END_CRYSTAL);
            }
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "FALL_HEIGHT_TOO_LOW");
            return false;
        }
        double d5 = player.getLocation().distance(player2.getLocation());
        double d6 = this.cUp.h(player.getLocation(), player2.getLocation());
        if (d6 > 4.5) {
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "HORIZONTAL_RANGE_FAIL");
            return false;
        }
        if (d5 > 5.5) {
            this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "RANGE_FAIL");
            return false;
        }
        this.b(ud2, player, player2, sR2);
        boolean bl2 = true;
        if (d3 >= 2.0) {
            l3 = l2 - sR2.ddS;
            if (l3 > 150L) {
                sR2.ddT = !sR2.ddT;
                sR2.ddS = l2;
            }
            bl2 = d2 < -0.5 || d3 > 4.0 ? true : sR2.ddT;
        }
        if (bl2) {
            this.cUp.Ip().a(player, Material.MACE);
        } else {
            this.cUp.Ip().a(player, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
        }
        if (d5 <= 4.0 && l2 - sR2.cZN >= 350L) {
            if (this.cUp.Im().o(player.getEyeLocation(), player2.getEyeLocation())) {
                boolean bl3;
                l3 = System.currentTimeMillis();
                this.a(ud2, player, player2, sR2, l3, bl2 ? "tryFallingMaceAttack.mace" : "tryFallingMaceAttack.sword", true, bl2 ? "EXECUTE_FALLING_MACE" : "EXECUTE_FALLING_SWORD");
                boolean bl4 = bl3 = bl2 ? this.at(player, player2, qQ2, sR2, l3) : this.as(player, player2, qQ2, sR2, l3);
                if (bl3) {
                    sR2.cZN = l3;
                    ++sR2.dal;
                } else {
                    this.a(ud2, player, player2, sR2, l3, bl2 ? "tryFallingMaceAttack.mace" : "tryFallingMaceAttack.sword", false, "DIRECT_ATTACK_FAILED");
                }
            } else {
                this.a(ud2, player, player2, sR2, l2, "tryFallingMaceAttack", false, "NO_LOS");
            }
        }
        return true;
    }

    public void h(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        if (this.b(ud2, player, player2, qQ2, sR2, l2, "handleMaceAttack") || this.a(ud2, player, player2, qQ2, sR2, l2, "handleMaceAttack")) {
            this.i(player, sR2);
            return;
        }
        if (!this.cUp.Ip().F(player2)) {
            this.a(ud2, player, player2, sR2, l2, "handleMaceAttack", false, "INVALID_TARGET");
            this.i(player, sR2);
            return;
        }
        if (player2 == null || player2.isDead()) {
            this.a(ud2, player, player2, sR2, l2, "handleMaceAttack", false, "INVALID_ENTITY");
            this.i(player, sR2);
            return;
        }
        if (!player2.getUniqueId().equals(sR2.daE)) {
            this.a(ud2, player, player2, sR2, l2, "handleMaceAttack", false, "TARGET_MISMATCH");
            this.i(player, sR2);
            return;
        }
        this.b(ud2, player, player2, sR2);
        if (this.cUp.q(player, player2, qQ2, sR2, l2) && !this.g(player, player2, sR2)) {
            this.a(ud2, player, player2, sR2, l2, "handleMaceAttack", false, "MELEE_SUPPRESSED");
            this.i(player, sR2);
            return;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        double d3 = this.cUp.h(player.getLocation(), player2.getLocation());
        boolean bl3 = !this.cUp.C(player);
        double d4 = player.getVelocity().getY();
        boolean bl4 = bl3 && d4 < -0.1;
        boolean bl5 = bl2 = d2 <= 4.55 || bl4 && d3 <= 4.5;
        if (!bl2) {
            this.cUp.b(ud2, player, player2, sR2, l2);
        }
        if (!bl3 && this.cUp.C(player) && sR2.daF <= 0) {
            this.a(ud2, player, player2, sR2, l2, "handleMaceAttack", false, "NO_MACE_SWINGS_REMAINING");
            this.i(player, sR2);
            return;
        }
        if (l2 - sR2.daD > 5000L) {
            this.a(ud2, player, player2, sR2, l2, "handleMaceAttack", false, "MACE_SWAP_TIMEOUT");
            this.i(player, sR2);
            return;
        }
        this.b(ud2, player, player2, sR2);
        if (bl4 && d3 <= 4.5) {
            double d5 = 0.0;
            if (sR2.cZY > 0.0) {
                d5 = sR2.cZY - player.getLocation().getY();
            }
            boolean bl6 = true;
            long l3 = l2 - sR2.ddS;
            if (l3 > 120L) {
                bl6 = d4 < -0.6 || d5 > 5.0 ? true : (sR2.ddT = !sR2.ddT);
                sR2.ddS = l2;
            }
            if (bl6) {
                this.cUp.Ip().a(player, Material.MACE);
            } else {
                this.cUp.Ip().a(player, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD);
            }
            if (d2 <= 4.0 && l2 - sR2.cZN >= 300L && player2.isValid() && !player2.isDead()) {
                boolean bl7;
                long l4 = System.currentTimeMillis();
                this.a(ud2, player, player2, sR2, l4, bl6 ? "handleMaceAttack.airMace" : "handleMaceAttack.airSword", true, bl6 ? "EXECUTE_AIR_MACE" : "EXECUTE_AIR_SWORD");
                boolean bl8 = bl7 = bl6 ? this.at(player, player2, qQ2, sR2, l4) : this.as(player, player2, qQ2, sR2, l4);
                if (bl7) {
                    sR2.cZN = l4;
                    --sR2.daF;
                } else {
                    this.a(ud2, player, player2, sR2, l4, bl6 ? "handleMaceAttack.airMace" : "handleMaceAttack.airSword", false, "DIRECT_ATTACK_FAILED");
                }
            }
            return;
        }
        if (bl3 && !bl4 && l2 < sR2.daD + 500L) {
            this.cUp.Ip().a(player, Material.MACE);
            if (!bl2) {
                this.cUp.b(ud2, player, player2, sR2, l2);
            }
            return;
        }
        if (!bl3 && sR2.daF > 0 && d2 <= 4.0) {
            this.cUp.Ip().a(player, Material.MACE);
            if (l2 - sR2.cZN >= 600L && player2.isValid() && !player2.isDead()) {
                long l5 = System.currentTimeMillis();
                this.a(ud2, player, player2, sR2, l5, "handleMaceAttack.groundMace", true, "EXECUTE_GROUND_MACE");
                if (this.at(player, player2, qQ2, sR2, l5)) {
                    sR2.cZN = l5;
                    --sR2.daF;
                    if (sR2.daF <= 0) {
                        this.cUp.Ia().BD().b((Entity)player, () -> this.i(player, sR2), 3L);
                    }
                } else {
                    this.a(ud2, player, player2, sR2, l5, "handleMaceAttack.groundMace", false, "DIRECT_ATTACK_FAILED");
                }
            }
            return;
        }
        if (d2 > 7.0 || l2 - sR2.daD > 4000L) {
            this.a(ud2, player, player2, sR2, l2, "handleMaceAttack", false, "RESET_MACE_STATE");
            this.i(player, sR2);
        }
    }

    public void i(Player player, sR sR2) {
        sR2.daC = false;
        sR2.daE = null;
        sR2.daF = 0;
        sR2.daG = false;
        sR2.ddS = 0L;
        sR2.ddT = true;
        this.cUp.Ip().a(player, Material.END_CRYSTAL);
    }

    public double v1(Player player) {
        Location location = player.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return 50.0;
        }
        int n2 = Bukkit.getCurrentTick();
        sa sa2 = this.cUq.get();
        if (sa2.tick != n2) {
            sa2.tick = n2;
            sa2.cUw.clear();
        }
        UUID uUID = player.getUniqueId();
        UUID uUID2 = world.getUID();
        long l2 = Double.doubleToLongBits(location.getX());
        long l3 = Double.doubleToLongBits(location.getY());
        long l4 = Double.doubleToLongBits(location.getZ());
        rZ rZ2 = sa2.cUw.get(uUID);
        if (rZ2 != null && rZ2.cUr.equals(uUID2) && rZ2.cUs == l2 && rZ2.cUt == l3 && rZ2.cUu == l4) {
            return rZ2.cUv;
        }
        int n3 = location.getBlockX();
        int n4 = location.getBlockZ();
        int n5 = (int)Math.floor(location.getY() - 0.1);
        int n6 = world.getMinHeight();
        double d2 = location.getY() - Math.floor(location.getY());
        for (int i2 = 0; i2 <= 50 && n5 - i2 >= n6; ++i2) {
            Block block = this.cUp.c(world, n3, n5 - i2, n4);
            if (!block.getType().isSolid()) continue;
            double d3 = (double)i2 + d2;
            sa2.cUw.put(uUID, new rZ(uUID2, l2, l3, l4, d3));
            return d3;
        }
        sa2.cUw.put(uUID, new rZ(uUID2, l2, l3, l4, 50.0));
        return 50.0;
    }

    public boolean c(ud ud2, Player player, Player player2, sR sR2, long l2, qQ qQ2) {
        if (!this.cUp.Ip().F(player2)) {
            this.a(ud2, player, player2, sR2, l2, "hitWithKBSword", false, "INVALID_TARGET");
            return false;
        }
        if (this.w(sR2, l2)) {
            this.a(ud2, player, player2, sR2, l2, "hitWithKBSword", false, "CRYSTAL_ACTION_PRIORITY");
            return false;
        }
        if (this.b(ud2, player, player2, qQ2, sR2, l2, "hitWithKBSword") || this.a(ud2, player, player2, qQ2, sR2, l2, "hitWithKBSword")) {
            return false;
        }
        this.b(ud2, player, player2, sR2);
        if (this.cUp.q(player, player2, qQ2, sR2, l2) && !this.g(player, player2, sR2)) {
            this.a(ud2, player, player2, sR2, l2, "hitWithKBSword", false, "MELEE_SUPPRESSED");
            return false;
        }
        if (this.r(sR2, l2)) {
            this.a(ud2, player, player2, sR2, l2, "hitWithKBSword", false, "PENDING_SWORD_ACTIVE");
            return false;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        if (d2 > 3.0) {
            this.a(ud2, player, player2, sR2, l2, "hitWithKBSword", false, "OUT_OF_RANGE");
            return false;
        }
        player.setSprinting(false);
        this.b(ud2, player, player2, sR2);
        if (!this.cUp.Ip().M(player)) {
            this.a(ud2, player, player2, sR2, l2, "hitWithKBSword", false, "NO_SWORD");
            return false;
        }
        if (!this.b(player, sR2, qQ2, l2)) {
            this.a(ud2, player, player2, sR2, l2, "hitWithKBSword", false, "ATTACK_DELAY=" + this.c(player, sR2, qQ2, l2) + "ms");
            return false;
        }
        long l3 = this.a(player, sR2, qQ2, l2);
        this.a(ud2, player, player2, sR2, l2, "pendingSwordStart.kbSword", true, "KB_PENDING_SWORD_STARTED");
        this.a(ud2, player, player2, qQ2, sR2, l3, false, 1);
        return true;
    }

    public boolean i(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (!this.cUp.Ip().F(player2)) {
            this.a(ud2, player, player2, sR2, l2, "forceIdleSwordHit", false, "INVALID_TARGET");
            return false;
        }
        if (this.a(ud2, player, player2, qQ2, sR2, l2, "forceIdleSwordHit")) {
            return false;
        }
        if (sR2 == null || sR2.daB || sR2.daJ || sR2.dbC || this.w(sR2, l2) || sR2.dbS || sR2.dbT || sR2.dbs || sR2.daC || sR2.daG || sR2.dao || sR2.ddJ || this.cUp.r(sR2, l2)) {
            this.a(ud2, player, player2, sR2, l2, "forceIdleSwordHit", false, "NON_IDLE_COMBAT_ACTION");
            return false;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        if (d2 > 3.35) {
            this.a(ud2, player, player2, sR2, l2, "forceIdleSwordHit", false, "OUT_OF_RANGE");
            return false;
        }
        if (!this.cUp.Im().o(player.getEyeLocation(), player2.getEyeLocation())) {
            this.a(ud2, player, player2, sR2, l2, "forceIdleSwordHit", false, "NO_LOS");
            return false;
        }
        if (!this.cUp.Ip().M(player)) {
            this.a(ud2, player, player2, sR2, l2, "forceIdleSwordHit", false, "NO_SWORD");
            return false;
        }
        if (!this.b(player, sR2, qQ2, l2)) {
            this.b(ud2, player, player2, sR2);
            this.a(ud2, player, player2, sR2, l2, "forceIdleSwordHit", false, "ATTACK_DELAY=" + this.c(player, sR2, qQ2, l2) + "ms");
            return false;
        }
        this.b(ud2, player, player2, sR2);
        player.setSprinting(true);
        this.cUp.Ia().BF().Db().l(player, player2);
        player.swingMainHand();
        this.v(sR2, l2);
        sR2.cZB = l2;
        this.a(sR2, player, player2, l2);
        this.cUp.x1(player);
        this.a(ud2, player, player2, sR2, l2, "forceIdleSwordHit", true, "IDLE_DIRECT_SWORD_HIT");
        return true;
    }

    public void a(sR sR2, Player player, Player player2, long l2) {
        if (sR2 == null || player == null || player2 == null) {
            return;
        }
        sR2.dbU = player2.getUniqueId();
        sR2.dbW = l2;
        sR2.dbX = player2.getLocation().getY();
        sR2.dbV = l2 + 420L;
        sR2.dbY = player2.getLocation().clone();
        sR2.dbZ = player.getLocation().clone();
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.001) {
            vector = player.getEyeLocation().getDirection().setY(0.0);
        }
        Vector vector2 = sR2.dca = vector.lengthSquared() > 0.001 ? vector.normalize() : null;
        if (l2 - sR2.dcg > 2200L) {
            sR2.dcf = 0;
        }
        ++sR2.dcf;
        sR2.dcg = l2;
    }
}

