/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.qh;
import com.sheldera.practicebot.x.qp;
import com.sheldera.practicebot.x.ud;
import java.lang.reflect.Method;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class qq {
    private static final double cIt = 16.0;
    private static final double cIu = 18.0625;
    private static final long cIv = 300L;
    private static final long cIw = 220L;
    private static final long cIx = 700L;
    private static final long cIy = 900L;
    private static final long cIz = 1100L;
    private static final double cIA = 0.04317;
    private final PracticeBotPlugin cIB;
    private final nO cIC;

    public qq(PracticeBotPlugin practiceBotPlugin) {
        this.cIB = practiceBotPlugin;
        this.cIC = practiceBotPlugin.Bs();
    }

    public void a(ud ud2, Player player, nM nM2, Player player2, long l2) {
        boolean bl2;
        this.l(player, nM2, l2);
        if (nM2.wH()) {
            this.p(player, nM2);
            return;
        }
        ItemStack itemStack = player.getInventory().getItemInOffHand();
        ItemStack itemStack2 = player.getInventory().getItemInMainHand();
        boolean bl3 = itemStack != null && itemStack.getType() == Material.SHIELD;
        boolean bl4 = itemStack2 != null && itemStack2.getType() == Material.SHIELD;
        boolean bl5 = bl2 = bl3 || bl4;
        if (!bl2 || !nM2.ua() || this.k(player, nM2, l2)) {
            this.p(player, nM2);
            return;
        }
        if (nM2.at(l2)) {
            this.j(player, nM2, l2);
            return;
        }
        if (this.o(player, nM2)) {
            this.p(player, nM2);
            return;
        }
        if (l2 < nM2.cau || l2 < nM2.cdL) {
            this.p(player, nM2);
            return;
        }
        if (nM2.tO() && player2 != null && player.getWorld().equals((Object)player2.getWorld())) {
            this.f(player, player2, nM2, l2);
        } else {
            this.j(player, nM2, l2);
        }
    }

    private void f(Player player, Player player2, nM nM2, long l2) {
        double d2;
        boolean bl2;
        boolean bl3;
        double d3 = player.getLocation().distanceSquared(player2.getLocation());
        boolean bl4 = d3 <= 16.0;
        boolean bl5 = bl3 = d3 <= 18.0625;
        if (!bl3 || !bl4 && !nM2.cdG) {
            nM2.cdK = false;
            if (nM2.cdG || nM2.cdH) {
                this.p(player, nM2);
                nM2.cdF = l2;
            }
            return;
        }
        boolean bl6 = this.q(player, player2);
        boolean bl7 = player2.isSprinting();
        boolean bl8 = bl2 = l2 - nM2.cdE < 800L;
        if (nM2.cdG && l2 - nM2.cdI >= this.o(nM2)) {
            this.i(player, nM2, l2);
            return;
        }
        if (nM2.cdK && l2 < nM2.cdJ) {
            this.j(player, nM2, l2);
            return;
        }
        nM2.cdK = false;
        switch (nM2.wM()) {
            case 0: {
                double d4 = 0.55;
                break;
            }
            case 2: {
                double d4 = 0.2;
                break;
            }
            default: {
                double d4 = d2 = 0.35;
            }
        }
        if (bl6 && bl4 && bl7) {
            d2 += 0.25;
        }
        if (bl2) {
            d2 += 0.15;
        }
        if (nM2.cdG && l2 - nM2.cdI < 300L) {
            if (!nM2.cdH) {
                this.q(player, nM2);
                nM2.cdH = true;
            }
            return;
        }
        if (nM2.cdG && !bl6) {
            this.p(player, nM2);
            nM2.cdF = l2;
            return;
        }
        if (nM2.cdG && !nM2.cdH) {
            this.q(player, nM2);
            nM2.cdH = true;
            return;
        }
        if (!bl4 || !bl6 || l2 - nM2.cdF < 220L) {
            return;
        }
        nM2.cdF = l2;
        if (Math.random() < d2) {
            this.j(player, nM2, l2);
        }
    }

    private void i(Player player, nM nM2, long l2) {
        this.p(player, nM2);
        nM2.cdK = false;
        nM2.cdJ = 0L;
        nM2.cdF = l2;
        nM2.cdL = l2 + this.p(nM2);
    }

    private long o(nM nM2) {
        return switch (nM2.wM()) {
            case 0 -> 3500L;
            case 2 -> 2200L;
            default -> 2800L;
        };
    }

    private long p(nM nM2) {
        return switch (nM2.wM()) {
            case 0 -> 700L;
            case 2 -> 1100L;
            default -> 900L;
        };
    }

    private boolean o(Player player, nM nM2) {
        if (!nM2.tO() || !nM2.wx() || nM2.cdB) {
            return false;
        }
        if (nM2.ceu || nM2.ceg) {
            return true;
        }
        return !nM2.wv() && !nM2.ceY && !player.isOnGround() && player.getVelocity().getY() < -0.08;
    }

    private void j(Player player, nM nM2, long l2) {
        boolean bl2 = this.j1(player);
        if (!nM2.cdG || !bl2) {
            nM2.cdG = true;
            nM2.cdI = l2;
        }
        if (!nM2.cdH || !bl2) {
            this.q(player, nM2);
            nM2.cdH = true;
        }
    }

    private void p(Player player, nM nM2) {
        if (nM2.cdG || nM2.cdH) {
            this.i1(player);
        }
        nM2.cdG = false;
        nM2.cdH = false;
    }

    public void i1(Player player) {
        try {
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void q(Player player, nM nM2) {
        ItemStack itemStack;
        long l2 = System.currentTimeMillis();
        if (player == null || nM2 == null || this.k(player, nM2, l2)) {
            if (player != null) {
                this.i1(player);
            }
            if (nM2 != null) {
                nM2.cdG = false;
                nM2.cdH = false;
            }
            return;
        }
        if (!this.cIB.BU()) {
            return;
        }
        Method method = this.cIB.BT();
        if (method == null) {
            return;
        }
        try {
            if (player.isHandRaised() && (itemStack = player.getActiveItem()) != null && itemStack.getType() == Material.SHIELD) {
                return;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        itemStack = player.getInventory().getItemInOffHand();
        ItemStack itemStack2 = player.getInventory().getItemInMainHand();
        EquipmentSlot equipmentSlot = null;
        if (itemStack != null && itemStack.getType() == Material.SHIELD) {
            equipmentSlot = EquipmentSlot.OFF_HAND;
        } else if (itemStack2 != null && itemStack2.getType() == Material.SHIELD) {
            equipmentSlot = EquipmentSlot.HAND;
        }
        if (equipmentSlot == null) {
            return;
        }
        try {
            method.invoke((Object)player, equipmentSlot);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public boolean j0(Player player) {
        if (player == null) {
            return false;
        }
        try {
            if (player.getCooldown(Material.SHIELD) > 0 || !player.isBlocking()) {
                return false;
            }
            ItemStack itemStack = player.getActiveItem();
            return itemStack != null && itemStack.getType() == Material.SHIELD;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    public void a(Player player, nM nM2, Location location, long l2) {
        boolean bl2;
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return;
        }
        Vector vector = player.getVelocity();
        Vector vector2 = vector.clone().setY(0.0);
        Vector vector3 = location.toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector3.lengthSquared() > 1.0E-6) {
            vector3.normalize();
            double d2 = vector2.dot(vector3);
            if (d2 > 0.0) {
                vector2.subtract(vector3.multiply(d2));
            }
        }
        boolean bl3 = bl2 = nM2 != null && nM2.cee && l2 - nM2.cef >= 0L && l2 - nM2.cef < 75L;
        if (!bl2 && qh.am((Entity)player)) {
            double d3 = 0.04317 * (player.isSneaking() ? 0.3 : 1.0);
            if (vector2.lengthSquared() > d3 * d3) {
                vector2.normalize().multiply(d3);
            }
        }
        vector.setX(vector2.getX());
        vector.setZ(vector2.getZ());
        player.setVelocity(vector);
    }

    private boolean j1(Player player) {
        if (player == null) {
            return false;
        }
        try {
            if (!player.isHandRaised()) {
                return false;
            }
            ItemStack itemStack = player.getActiveItem();
            return itemStack != null && itemStack.getType() == Material.SHIELD;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    public void a(Player player, nM nM2, long l2, long l3) {
        if (player == null || nM2 == null) {
            return;
        }
        int n2 = qp.bl(l3);
        int n3 = this.k0(player);
        nM2.cdz = qp.c(nM2.cdz, l2, l3);
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdK = false;
        nM2.cdJ = 0L;
        this.i1(player);
        try {
            if (n2 > n3) {
                player.setCooldown(Material.SHIELD, n2);
            }
            player.clearActiveItem();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    public boolean k(Player player, nM nM2, long l2) {
        return nM2 == null || qp.e(l2, nM2.cdz, this.k0(player));
    }

    private int k0(Player player) {
        if (player == null) {
            return 0;
        }
        try {
            return Math.max(0, player.getCooldown(Material.SHIELD));
        }
        catch (RuntimeException runtimeException) {
            return 0;
        }
    }

    private void l(Player player, nM nM2, long l2) {
        if (!nM2.al(l2)) {
            return;
        }
        if (nM2.tU()) {
            nM2.vW();
            return;
        }
        ItemStack itemStack = this.cIB.BE().Cn().g(nM2);
        if (nM2.cdO) {
            player.getInventory().setItemInMainHand(itemStack);
            nM2.bk(true);
        } else {
            player.getInventory().setItemInOffHand(itemStack);
        }
        nM2.bf(true);
        nM2.bg(true);
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdK = false;
        nM2.cdJ = 0L;
        nM2.cdz = 0L;
        nM2.vW();
    }

    public boolean q(Player player, Player player2) {
        Vector vector = player2.getLocation().getDirection();
        Vector vector2 = player.getLocation().toVector().subtract(player2.getLocation().toVector());
        vector.setY(0).normalize();
        vector2.setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return true;
        }
        vector2.normalize();
        return vector.dot(vector2) > 0.6;
    }

    public boolean a(Player player, LivingEntity livingEntity) {
        return livingEntity != null && this.b(player, livingEntity.getEyeLocation());
    }

    public boolean b(Player player, Location location) {
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return false;
        }
        Vector vector = player.getEyeLocation().getDirection().setY(0.0);
        Vector vector2 = location.toVector().subtract(player.getEyeLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-6 || vector2.lengthSquared() < 1.0E-6) {
            return false;
        }
        double d2 = Math.max(0.0, Math.min(180.0, this.cIC.yF()));
        double d3 = Math.cos(Math.toRadians(d2 * 0.5));
        return vector.normalize().dot(vector2.normalize()) + 1.0E-9 >= d3;
    }
}

