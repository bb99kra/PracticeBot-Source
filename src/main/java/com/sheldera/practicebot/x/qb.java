/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Particle
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.Statistic
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.ThrownPotion
 *  org.bukkit.event.Event
 *  org.bukkit.event.player.PlayerItemConsumeEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.InventoryView
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.PotionMeta
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.pZ;
import com.sheldera.practicebot.x.pq;
import com.sheldera.practicebot.x.qd;
import com.sheldera.practicebot.x.qh;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.qm;
import com.sheldera.practicebot.x.qn;
import com.sheldera.practicebot.x.qq;
import com.sheldera.practicebot.x.tl;
import com.sheldera.practicebot.x.tm;
import com.sheldera.practicebot.x.tn;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uk;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.Statistic;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class qb {
    private static final double cGv = 3.0;
    private static final double cGw = 0.65;
    private static final long cGx = 250L;
    private static final double cGy = 1.9;
    private static final double cGz = 2.25;
    private static final double cGA = 1.25;
    private static final double cGB = 0.9;
    private static final long cGC = 650L;
    private static final long cGD = 2500L;
    private static final float cGE = 0.4f;
    private static final int cGF = 0;
    private static final int cGG = 1;
    private static final int cGH = 2;
    private static final int cGI = 3;
    private static final long cGJ = 1600L;
    private static final long cGK = 400L;
    private static final long cGL = 200L;
    private static final long cGM = 2500L;
    private static final long cGN = 4000L;
    private static final long cGO = 650L;
    private static final long cGP = 120L;
    private static final long cGQ = 350L;
    private static final int cGR = 5;
    private static final float cGS = 34.0f;
    private static final float cGT = 32.0f;
    private final PracticeBotPlugin cGU;
    private final nO cGV;
    private final qq cGW;
    private final qh cGX;

    public qb(PracticeBotPlugin practiceBotPlugin, qq qq2) {
        this.cGU = practiceBotPlugin;
        this.cGV = practiceBotPlugin.Bs();
        this.cGW = qq2;
        this.cGX = new qh(practiceBotPlugin);
    }

    public void d(ud ud2, Player player, Player player2, nM nM2, long l2) {
        boolean bl2;
        float f2;
        boolean bl3;
        InventoryHolder inventoryHolder;
        if (!nM.am(player2)) {
            this.j(player, nM2);
            ud2.NX().cancelNavigation();
            this.aj(ud2);
            return;
        }
        InventoryView inventoryView = player2.getOpenInventory();
        if (inventoryView != null && inventoryView.getTopInventory() != null) {
            inventoryHolder = inventoryView.getTopInventory().getHolder();
            int n2 = -1;
            if (inventoryHolder instanceof tm) {
                n2 = ((tm)inventoryHolder).Fq();
            } else if (inventoryHolder instanceof tl) {
                n2 = ((tl)inventoryHolder).Fq();
            } else if (inventoryHolder instanceof tn) {
                n2 = ((tn)inventoryHolder).Fq();
            }
            if (n2 == ud2.mY()) {
                this.j(player, nM2);
                ud2.NX().cancelNavigation();
                this.aj(ud2);
                return;
            }
        }
        if (!nM.al(player2)) {
            this.j(player, nM2);
            ud2.NX().cancelNavigation();
            this.aj(ud2);
            return;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            this.j(player, nM2);
            ud2.NX().cancelNavigation();
            this.aj(ud2);
            return;
        }
        inventoryHolder = player.getLocation();
        Location location = player2.getLocation();
        double d2 = inventoryHolder.distance(location);
        double d3 = this.m(nM2);
        uf uf2 = ud2.NX();
        boolean bl4 = qh.am((Entity)player);
        boolean bl5 = bl3 = !nM2.cee && this.cGX.b(ud2, player, nM2, l2);
        if (this.a(ud2, player, player2, nM2, l2, d2, bl4)) {
            return;
        }
        if (nM2.at(l2)) {
            this.h(ud2, player, player2, nM2, l2);
            return;
        }
        if (qi.g1(player)) {
            if (!nM2.cfc) {
                nM2.wT();
            }
            nM2.cfc = true;
            nM2.wU();
            if (nM2.ceg) {
                nM2.z0(false);
            }
            nM2.cdV = false;
            uf2.cancelNavigation();
            this.aj(ud2);
            this.d(player, player2, nM2, l2, false);
            this.a(player, player2, nM2, l2, d2, d3);
            return;
        }
        nM2.cfc = false;
        boolean bl6 = nM2.cee;
        double d4 = d3 - 0.3;
        double d5 = d3 - 0.8;
        double d6 = Math.max(d4, 3.0);
        double d7 = nM2.wz() ? this.b(player, player2, nM2, l2, d2, d4) : 0.0;
        switch (nM2.wM()) {
            case 0: {
                float f3 = this.cGV.yi();
                break;
            }
            case 2: {
                float f3 = this.cGV.yk();
                break;
            }
            default: {
                float f3 = f2 = this.cGV.yj();
            }
        }
        if (nM2.cdG) {
            f2 *= 0.4f;
        }
        player.setSprinting(false);
        boolean bl7 = bl2 = nM2.wz() && nM2.au(l2);
        if (nM2.cdV && l2 < nM2.cdW) {
            uf2.cancelNavigation();
            this.aj(ud2);
            this.d(player, player2, nM2, l2, false);
            this.b(player, player2, nM2, l2, d2, d3, bl4);
            return;
        }
        if (bl6) {
            uf2.cancelNavigation();
            this.aj(ud2);
            player.setGravity(true);
            this.a(ud2, player, player2);
            boolean bl8 = qh.am((Entity)player);
            if (!bl2 && nM2.wz() && bl8 && this.a(nM2, l2, d7)) {
                nM2.av(this.a(nM2, d7));
                bl2 = nM2.au(l2);
            }
            if (bl2) {
                this.cGX.a(player, player2, nM2, uf2, l2, d2, this.ac(d4));
            } else {
                this.cGX.a(player, player2, (double)f2, l2 - nM2.cef);
            }
            this.b(player, player2, nM2, l2, d2, d3, false);
            return;
        }
        if (bl2) {
            if (this.a(player, player2, nM2, l2, d2, d4, d7)) {
                nM2.wY();
            } else {
                this.a(ud2, player, player2);
                this.cGX.a(player, player2, nM2, uf2, l2, d2, this.ac(d4));
                this.b(player, player2, nM2, l2, d2, d3, bl4);
                return;
            }
        }
        if (nM2.wz() && bl4 && this.a(nM2, l2, d7)) {
            nM2.av(this.a(nM2, d7));
            if (nM2.au(l2)) {
                this.a(ud2, player, player2);
                this.cGX.a(player, player2, nM2, uf2, l2, d2, this.ac(d4));
                this.b(player, player2, nM2, l2, d2, d3, bl4);
                return;
            }
        }
        if (this.b(player, player2, nM2, l2)) {
            this.a(ud2, player, player2);
            this.cGX.a(player, player2, nM2, 1.25, d2 > d4 ? 0.19 : 0.15);
            this.b(player, player2, nM2, l2, d2, d3, bl4);
            return;
        }
        if (qb.a(nM2.wJ(), d2, d6)) {
            if (!bl3) {
                this.a(ud2, player, player2, nM2, f2);
            } else {
                this.aj(ud2);
                this.d(player, player2, nM2, l2, false);
            }
        } else {
            this.a(ud2, player, player2);
            uf2.cancelNavigation();
            this.aj(ud2);
            if (bl4 && !nM2.cdG && !nM2.an(l2)) {
                if (d2 > d4) {
                    if (nM2.wu()) {
                        this.cGX.e(player, player2, nM2, l2);
                    } else {
                        this.cGX.a(player, player2, d2, d5);
                    }
                } else if (nM2.wu()) {
                    this.cGX.c(player, player2, nM2, l2, d2, d5);
                } else {
                    this.cGX.a(player, player2, d2, d5);
                }
            }
        }
        if (this.a(player, player2, nM2, l2, d2, d3, bl4)) {
            if (nM2.wx() && bl4 && d2 <= d3 && !nM2.ceg) {
                uf2.cancelNavigation();
                this.aj(ud2);
            }
            this.b(player, player2, nM2, l2, d2, d3, bl4);
        }
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, long l2, double d2, boolean bl2) {
        if (nM2.wH()) {
            return this.a(ud2, player, player2, nM2, l2, d2);
        }
        if (!bl2 || nM2.cee || qi.g1(player)) {
            return false;
        }
        if (qm.a(nM2.wA(), player.getHealth(), player.getAbsorptionAmount(), nM2.wC(), l2, nM2.ceL) && (!nM2.tU() || this.c(player, Material.GOLDEN_APPLE) >= 0)) {
            this.a(ud2, player, nM2, l2);
            this.e(ud2, player, player2, nM2, l2);
            return true;
        }
        if (l2 < nM2.ceM) {
            return false;
        }
        int n2 = qm.a(player, nM2.wE(), nM2.wF(), nM2.wG());
        if (nM2.tU()) {
            n2 &= this.c1(player);
        }
        if (n2 == 0) {
            return false;
        }
        this.a(ud2, player, nM2, n2, l2);
        this.b(ud2, player, player2, nM2, l2, d2);
        return true;
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, long l2, double d2) {
        return switch (nM2.ceH) {
            case 1 -> {
                this.e(ud2, player, player2, nM2, l2);
                yield true;
            }
            case 2 -> {
                this.b(ud2, player, player2, nM2, l2, d2);
                yield true;
            }
            case 3 -> {
                this.f(ud2, player, player2, nM2, l2);
                yield true;
            }
            default -> {
                this.j(player, nM2);
                yield false;
            }
        };
    }

    private void a(ud ud2, Player player, nM nM2, long l2) {
        this.j(ud2, player, nM2);
        nM2.ceT = qm.b(player.getFoodLevel(), player.getSaturation());
        this.b(player, nM2, l2);
    }

    private boolean b(Player player, nM nM2, long l2) {
        try {
            player.clearActiveItem();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        if (nM2.tU()) {
            int n2 = this.c(player, Material.GOLDEN_APPLE);
            if (n2 < 0) {
                return false;
            }
            player.getInventory().setHeldItemSlot(n2);
        } else {
            player.getInventory().setItemInMainHand(new ItemStack(Material.GOLDEN_APPLE));
        }
        nM2.ceH = 1;
        nM2.ceJ = l2;
        nM2.ceI = l2 + 1600L;
        nM2.ceK = l2;
        nM2.ceR = this.j(player, Material.GOLDEN_APPLE);
        nM2.ceS = player.getAbsorptionAmount();
        nM2.ceN = this.bl(player);
        nM2.ceO = this.bm(player);
        nM2.ceP = l2;
        try {
            player.updateInventory();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        return true;
    }

    private void e(ud ud2, Player player, Player player2, nM nM2, long l2) {
        this.k(ud2, player, nM2);
        this.m(player, player2);
        player.setSprinting(false);
        if (!this.c(player, nM2, l2)) {
            this.cGX.o(player, player2);
        }
        if (l2 < nM2.ceI) {
            int n2;
            if (!this.f(player, Material.GOLDEN_APPLE) && l2 - nM2.ceJ >= 120L && l2 - nM2.ceK >= 160L) {
                nM2.ceK = l2;
                nM2.ceN |= this.bl(player);
            }
            if ((n2 = this.bm(player)) > nM2.ceO) {
                nM2.ceP = l2;
            }
            nM2.ceO = Math.max(nM2.ceO, n2);
            if (l2 - nM2.ceJ >= 400L && l2 - nM2.ceP >= 250L && l2 - nM2.ceQ >= 200L) {
                nM2.ceQ = l2;
                this.bz(player);
            }
            return;
        }
        boolean bl2 = this.j(player, Material.GOLDEN_APPLE) < nM2.ceR || player.getAbsorptionAmount() > nM2.ceS + 0.25;
        boolean bl3 = false;
        if (!bl2 && nM2.ceN && this.f(player, Material.GOLDEN_APPLE)) {
            bl3 = true;
            try {
                player.completeUsingActiveItem();
                bl2 = this.j(player, Material.GOLDEN_APPLE) < nM2.ceR || player.getAbsorptionAmount() > nM2.ceS + 0.25;
            }
            catch (RuntimeException runtimeException) {
                nM2.ceN = false;
                bl3 = false;
            }
        } else if (nM2.ceN) {
            nM2.ceN = false;
        }
        if (!(bl2 || nM2.ceN || bl3)) {
            bl2 = this.c0(player);
        }
        if (bl2 && nM2.ceT > 0) {
            --nM2.ceT;
        }
        if (bl2 && nM2.ceT > 0 && this.b(player, nM2, l2)) {
            return;
        }
        long l3 = nM2.ceM;
        this.k(player, nM2);
        nM2.wK();
        nM2.wI().reset();
        this.m(player, player2);
        nM2.ceM = l3;
        nM2.ceL = l2 + (bl2 ? 4000L : 2500L);
    }

    private void a(ud ud2, Player player, nM nM2, int n2, long l2) {
        this.j(ud2, player, nM2);
        nM2.ceH = 2;
        nM2.ceJ = l2;
        nM2.ceI = l2 + 650L;
        nM2.ceU = n2;
        nM2.ceV = 0;
    }

    private void b(ud ud2, Player player, Player player2, nM nM2, long l2, double d2) {
        this.k(ud2, player, nM2);
        if (!this.c(player, nM2, l2)) {
            this.cGX.a(player, player2, nM2, ud2.NX(), l2, d2, Math.max(5.5, d2 + 1.4));
        }
        this.j(player, player2);
        player.setSprinting(true);
        if (l2 < nM2.ceI) {
            return;
        }
        this.d(player, nM2, l2);
        player.setSprinting(false);
        nM2.ceH = 3;
        nM2.ceI = l2 + 80L;
        this.a(player, player.getLocation().getYaw(), 88.0f, 34.0f, 32.0f);
    }

    private void f(ud ud2, Player player, Player player2, nM nM2, long l2) {
        this.k(ud2, player, nM2);
        this.d(player, nM2, l2);
        player.setSprinting(false);
        this.a(player, player.getLocation().getYaw(), 88.0f, 34.0f, 32.0f);
        if (l2 < nM2.ceI) {
            return;
        }
        if (nM2.ceU != 0) {
            ItemStack itemStack;
            int n2 = Integer.lowestOneBit(nM2.ceU);
            PotionEffectType potionEffectType = this.cE(n2);
            ItemStack itemStack2 = itemStack = nM2.tU() ? this.b(player, potionEffectType) : this.c(potionEffectType);
            if (potionEffectType == null || itemStack == null || !this.a(player, itemStack)) {
                this.a(player, player2, nM2, l2, false);
                return;
            }
            if (nM2.tU()) {
                this.b(player, Material.SPLASH_POTION);
            }
            nM2.ceU &= ~n2;
            nM2.ceV |= n2;
            nM2.ceI = l2 + (nM2.ceU == 0 ? 350L : 120L);
            return;
        }
        this.m(player, nM2.ceV);
        this.a(player, player2, nM2, l2, true);
    }

    private void a(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        long l3 = nM2.ceL;
        this.k(player, nM2);
        nM2.wK();
        nM2.wI().reset();
        this.d(player, player2, nM2, l2, false);
        nM2.ceL = l3;
        nM2.ceM = l2 + (bl2 ? 1000L : 2500L);
    }

    private void j(ud ud2, Player player, nM nM2) {
        nM2.wT();
        nM2.z0(false);
        nM2.wU();
        nM2.cdV = false;
        nM2.cdY = null;
        nM2.cdG = false;
        nM2.cdH = false;
        this.cGW.i1(player);
        this.aj(ud2);
        ud2.NX().cancelNavigation();
        nM2.ceW = player.getInventory().getHeldItemSlot();
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        nM2.ceX = itemStack == null ? null : itemStack.clone();
    }

    private void k(ud ud2, Player player, nM nM2) {
        this.aj(ud2);
        ud2.NX().cancelNavigation();
        nM2.cdG = false;
        nM2.cdH = false;
    }

    public void j(Player player, nM nM2) {
        if (nM2 == null || !nM2.wH()) {
            return;
        }
        if (player != null && player.isValid()) {
            this.k(player, nM2);
        }
        nM2.wK();
    }

    private void k(Player player, nM nM2) {
        try {
            player.clearActiveItem();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        int n2 = nM2.ceW;
        if (n2 >= 0 && n2 < 9) {
            player.getInventory().setHeldItemSlot(n2);
            if (!nM2.tU()) {
                ItemStack itemStack = nM2.ceX;
                player.getInventory().setItem(n2, itemStack == null ? null : itemStack.clone());
            }
        }
    }

    private boolean bl(Player player) {
        try {
            player.startUsingItem(EquipmentSlot.HAND);
            if (this.f(player, Material.GOLDEN_APPLE)) {
                return true;
            }
        }
        catch (LinkageError | RuntimeException throwable) {
            // empty catch block
        }
        Method method = this.cGU.BT();
        if (method == null) {
            return false;
        }
        try {
            method.invoke((Object)player, EquipmentSlot.HAND);
            return this.f(player, Material.GOLDEN_APPLE);
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            return false;
        }
    }

    private int bm(Player player) {
        try {
            return Math.max(0, player.getActiveItemUsedTime());
        }
        catch (LinkageError | RuntimeException throwable) {
            try {
                return Math.max(0, player.getHandRaisedTime());
            }
            catch (LinkageError | RuntimeException throwable2) {
                return 0;
            }
        }
    }

    private void bz(Player player) {
        float f2 = 0.94f + ThreadLocalRandom.current().nextFloat() * 0.12f;
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_GENERIC_EAT, SoundCategory.PLAYERS, 0.48f, f2);
        Location location = player.getEyeLocation().add(player.getEyeLocation().getDirection().multiply(0.28));
        player.getWorld().spawnParticle(Particle.ITEM, location, 4, 0.1, 0.08, 0.1, 0.02, (Object)new ItemStack(Material.GOLDEN_APPLE));
    }

    private boolean f(Player player, Material material) {
        try {
            ItemStack itemStack = player.getActiveItem();
            return player.isHandRaised() && itemStack != null && itemStack.getType() == material;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private boolean c0(Player player) {
        nM nM2;
        PlayerItemConsumeEvent playerItemConsumeEvent = new PlayerItemConsumeEvent(player, new ItemStack(Material.GOLDEN_APPLE), EquipmentSlot.HAND);
        Bukkit.getPluginManager().callEvent((Event)playerItemConsumeEvent);
        if (playerItemConsumeEvent.isCancelled()) {
            return false;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        nM nM3 = nM2 = ud2 == null ? null : ud2.ah(nM.class);
        if (nM2 != null && nM2.tU() && !this.b(player, Material.GOLDEN_APPLE)) {
            return false;
        }
        player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true), true);
        player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true), true);
        pZ.bv(player);
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_PLAYER_BURP, SoundCategory.PLAYERS, 0.55f, 1.0f);
        return true;
    }

    private int j(Player player, Material material) {
        int n2 = 0;
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack == null || itemStack.getType() != material) continue;
            n2 += itemStack.getAmount();
        }
        return n2;
    }

    private ItemStack c(PotionEffectType potionEffectType) {
        if (potionEffectType == null) {
            return null;
        }
        ItemStack itemStack = new ItemStack(Material.SPLASH_POTION);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (!(itemMeta instanceof PotionMeta)) {
            return null;
        }
        PotionMeta potionMeta = (PotionMeta)itemMeta;
        itemMeta = this.d(potionEffectType);
        potionMeta.addCustomEffect((PotionEffect)itemMeta, true);
        itemStack.setItemMeta((ItemMeta)potionMeta);
        return itemStack;
    }

    private int c1(Player player) {
        int n2 = 0;
        if (this.c(player, PotionEffectType.STRENGTH) >= 0) {
            n2 |= 1;
        }
        if (this.c(player, PotionEffectType.SPEED) >= 0) {
            n2 |= 2;
        }
        if (this.c(player, PotionEffectType.FIRE_RESISTANCE) >= 0) {
            n2 |= 4;
        }
        return n2;
    }

    private ItemStack b(Player player, PotionEffectType potionEffectType) {
        int n2 = this.c(player, potionEffectType);
        if (n2 < 0) {
            return null;
        }
        player.getInventory().setHeldItemSlot(n2);
        ItemStack itemStack = player.getInventory().getItem(n2);
        return itemStack == null ? null : itemStack.clone();
    }

    private int c(Player player, PotionEffectType potionEffectType) {
        if (potionEffectType == null) {
            return -1;
        }
        for (int i2 = 0; i2 < 9; ++i2) {
            PotionMeta potionMeta;
            ItemMeta itemMeta;
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != Material.SPLASH_POTION || !((itemMeta = itemStack.getItemMeta()) instanceof PotionMeta) || !(potionMeta = (PotionMeta)itemMeta).getCustomEffects().stream().anyMatch(potionEffect -> potionEffect.getType().equals(potionEffectType))) continue;
            return i2;
        }
        return -1;
    }

    private int c(Player player, Material material) {
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            return i2;
        }
        return -1;
    }

    private boolean b(Player player, Material material) {
        int n2 = player.getInventory().getHeldItemSlot();
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) {
            return false;
        }
        if (itemStack.getAmount() == 1) {
            player.getInventory().setItem(n2, null);
        } else {
            itemStack.setAmount(itemStack.getAmount() - 1);
            player.getInventory().setItem(n2, itemStack);
        }
        return true;
    }

    private boolean a(Player player, ItemStack itemStack) {
        player.getInventory().setItemInMainHand(itemStack.clone());
        try {
            ThrownPotion thrownPotion = (ThrownPotion)player.launchProjectile(ThrownPotion.class, new Vector(0.0, -0.55, 0.0));
            if (thrownPotion == null || !thrownPotion.isValid()) {
                if (thrownPotion != null) {
                    thrownPotion.remove();
                }
                return false;
            }
            thrownPotion.setItem(itemStack.clone());
            player.swingMainHand();
            float f2 = 0.4f / (ThreadLocalRandom.current().nextFloat() * 0.4f + 0.8f);
            player.getWorld().playSound(player.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW, SoundCategory.PLAYERS, 0.5f, f2);
            return true;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private void m(Player player, int n2) {
        if ((n2 & 1) != 0) {
            player.addPotionEffect(this.d(PotionEffectType.STRENGTH), true);
        }
        if ((n2 & 2) != 0) {
            player.addPotionEffect(this.d(PotionEffectType.SPEED), true);
        }
        if ((n2 & 4) != 0) {
            player.addPotionEffect(this.d(PotionEffectType.FIRE_RESISTANCE), true);
        }
    }

    private PotionEffect d(PotionEffectType potionEffectType) {
        boolean bl2 = potionEffectType.equals(PotionEffectType.FIRE_RESISTANCE);
        int n2 = bl2 ? 0 : 1;
        int n3 = bl2 ? 9600 : 1800;
        return new PotionEffect(potionEffectType, n3, n2, false, true, true);
    }

    private PotionEffectType cE(int n2) {
        return switch (n2) {
            case 1 -> PotionEffectType.STRENGTH;
            case 2 -> PotionEffectType.SPEED;
            case 4 -> PotionEffectType.FIRE_RESISTANCE;
            default -> null;
        };
    }

    private void j(Player player, Player player2) {
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            vector = player.getLocation().getDirection().multiply(-1.0).setY(0.0);
        }
        if (vector.lengthSquared() < 1.0E-6) {
            return;
        }
        vector.normalize();
        float f2 = (float)Math.toDegrees(Math.atan2(-vector.getX(), vector.getZ()));
        this.a(player, f2, 0.0f, 34.0f, 32.0f);
    }

    private void a(Player player, float f2, float f3, float f4, float f5) {
        Location location = player.getLocation();
        float f6 = qb.s(f2 - location.getYaw());
        float f7 = f3 - location.getPitch();
        float f8 = location.getYaw() + qb.c(f6, f4);
        float f9 = Math.max(-90.0f, Math.min(90.0f, location.getPitch() + qb.c(f7, f5)));
        uk.applyPlayerRotation(player, f8, f9);
    }

    private static float c(float f2, float f3) {
        return Math.max(-f3, Math.min(f3, f2));
    }

    private static float s(float f2) {
        float f3 = f2 % 360.0f;
        if (f3 >= 180.0f) {
            f3 -= 360.0f;
        }
        if (f3 < -180.0f) {
            f3 += 360.0f;
        }
        return f3;
    }

    private boolean c(Player player, nM nM2, long l2) {
        Vector vector = player.getVelocity();
        double d2 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        boolean bl2 = qm.a(nM2.cee, l2 - nM2.cef, qh.am((Entity)player), d2);
        if (bl2) {
            player.setGravity(true);
        }
        return bl2;
    }

    private void d(Player player, nM nM2, long l2) {
        if (this.c(player, nM2, l2)) {
            return;
        }
        Vector vector = player.getVelocity();
        vector.setX(0.0);
        vector.setZ(0.0);
        player.setVelocity(vector);
    }

    public boolean g(ud ud2, Player player, Player player2, nM nM2, long l2) {
        float f2;
        boolean bl2;
        if (!(ud2 != null && player != null && player2 != null && nM2 != null && nM2.ut() && nM2.uQ() && nM.am(player2) && player.getWorld().equals((Object)player2.getWorld()))) {
            return false;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        double d3 = this.m(nM2);
        boolean bl3 = bl2 = nM2.cee && l2 - nM2.cef >= 0L && l2 - nM2.cef < 75L;
        if (bl2 || d2 > d3 || !pq.i(player, player2) || player2.getGameMode() == GameMode.SPECTATOR) {
            return false;
        }
        try {
            f2 = player.getCooledAttackStrength(0.0f);
        }
        catch (Throwable throwable) {
            f2 = player.getAttackCooldown();
        }
        if (f2 < 0.91f) {
            return false;
        }
        boolean bl4 = this.k(player, player2);
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cau = l2 + 180L;
        this.cGW.i1(player);
        player.setSprinting(bl4);
        player.swingMainHand();
        this.l(player, player2);
        nM2.cdA = l2;
        this.cGU.ar(player2);
        player.setSprinting(false);
        return true;
    }

    private boolean k(Player player, Player player2) {
        if (!player.isSprinting() || !qh.am((Entity)player)) {
            return false;
        }
        Vector vector = player.getVelocity().clone().setY(0.0);
        Vector vector2 = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.012 || vector2.lengthSquared() < 1.0E-6) {
            return false;
        }
        return vector.normalize().dot(vector2.normalize()) >= 0.55;
    }

    private boolean a(Player player, Player player2, nM nM2, long l2, double d2, double d3, boolean bl2) {
        if (nM2.at(l2) || d2 > d3 || !player.hasLineOfSight((Entity)player2)) {
            return false;
        }
        return !nM2.cdG || this.a(player, nM2, bl2, l2);
    }

    private void b(Player player, Player player2, nM nM2, long l2, double d2, double d3, boolean bl2) {
        if (nM2.at(l2) || d2 > d3 || !player.hasLineOfSight((Entity)player2)) {
            return;
        }
        if (nM2.cdG) {
            if (!this.a(player, nM2, bl2, l2)) {
                return;
            }
            this.e(player, nM2, l2);
        } else if (nM2.cdH && this.a(player, nM2, bl2, l2)) {
            this.e(player, nM2, l2);
        }
        this.c(player, player2, nM2, l2, d2, d3, bl2);
    }

    private boolean a(Player player, nM nM2, boolean bl2, long l2) {
        if (nM2.at(l2)) {
            return false;
        }
        if (l2 < nM2.cdL) {
            return true;
        }
        if (this.a(player, nM2, bl2)) {
            return true;
        }
        if (!nM2.wx() || nM2.cdB) {
            return false;
        }
        if (nM2.cet || nM2.ceg || nM2.ceu) {
            return true;
        }
        return bl2;
    }

    private void e(Player player, nM nM2, long l2) {
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cau = Math.max(nM2.cau, l2 + 250L);
        this.cGW.i1(player);
    }

    private void c(Player player, Player player2, nM nM2, long l2, double d2, double d3, boolean bl2) {
        if (d2 > d3) {
            return;
        }
        if (player2.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        boolean bl3 = this.d0(player2);
        if (nM2.wy()) {
            this.b(player, player2, nM2, l2, bl3);
        }
        if (nM2.cdB) {
            return;
        }
        boolean bl4 = this.f(player, nM2, l2);
        if (this.a(player, nM2, bl2)) {
            if (bl4) {
                this.a(player, player2, nM2, false, l2, false);
            }
            return;
        }
        if (nM2.wx() && player.getVelocity().getY() > 0.08) {
            return;
        }
        if (!nM2.wx()) {
            if (nM2.ceg) {
                nM2.z0(false);
            }
            nM2.wU();
            if (!bl4) {
                return;
            }
            this.c(player, player2, nM2, l2, false);
            return;
        }
        if (nM2.ceg) {
            if (bl2) {
                if (l2 - nM2.ceh <= 150L) {
                    return;
                }
                nM2.z0(true);
                if (bl4) {
                    this.c(player, player2, nM2, l2, false);
                }
                return;
            }
            if (bl4 && this.a(player, player2, nM2, d2, l2)) {
                this.c(player, player2, nM2, l2, true);
            } else if (l2 - nM2.ceh > 1000L) {
                nM2.z0(true);
            }
            return;
        }
        if (!bl2) {
            return;
        }
        if (nM2.cet) {
            if (!bl4) {
                return;
            }
            this.c(player, player2, nM2, l2, false);
            return;
        }
        if (!nM2.ceu) {
            double d4 = Math.max(0.0, Math.min(1.0, nM2.wZ()));
            if (Math.random() >= d4) {
                nM2.cet = true;
                if (bl4) {
                    this.c(player, player2, nM2, l2, false);
                }
                return;
            }
            nM2.ceu = true;
        }
        if (nM2.wO() == 2 && !qn.v(this.d1(player), l2 - nM2.cdA)) {
            return;
        }
        long l3 = nM2.xa();
        if (l2 - nM2.cei < l3) {
            return;
        }
        if (!this.a(player, player2, nM2)) {
            nM2.cet = true;
            if (bl4) {
                this.c(player, player2, nM2, l2, false);
            }
            return;
        }
        player.setSprinting(false);
        this.cGX.g0(player);
        nM2.a(l2, player.getLocation().getY());
    }

    private void a(Player player, Player player2, nM nM2, long l2, double d2, double d3) {
        if (d2 > d3 || !player.hasLineOfSight((Entity)player2) || player2.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        boolean bl2 = this.d0(player2);
        if (nM2.wy()) {
            this.b(player, player2, nM2, l2, bl2);
        }
        if (nM2.cdB || !this.f(player, nM2, l2)) {
            return;
        }
        if (nM2.cdG || nM2.cdH) {
            this.e(player, nM2, l2);
        }
        this.c(player, player2, nM2, l2, false);
    }

    private void b(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        ItemStack itemStack;
        if (nM2.cfh && player2.getCooldown(Material.SHIELD) == 0) {
            nM2.cfh = false;
        }
        if (nM2.cfh && player2.getCooldown(Material.SHIELD) > 0 && nM2.cfd) {
            this.l(player, nM2);
            nM2.cfd = false;
        }
        if (!(!bl2 || nM2.cfd || nM2.cfh || (itemStack = player.getInventory().getItemInMainHand()) != null && itemStack.getType() != Material.AIR && itemStack.getType().name().endsWith("_AXE"))) {
            int n2 = player.getInventory().getHeldItemSlot();
            ItemStack itemStack2 = itemStack != null && itemStack.getType() != Material.AIR ? itemStack.clone() : (nM2.cfe = nM2.wl() != null ? nM2.wl().clone() : this.cGU.BE().Cn().BV());
            if (nM2.tU()) {
                int n3 = this.j(player, "_AXE");
                if (n3 < 0) {
                    nM2.cfe = null;
                    return;
                }
                nM2.cff = n2;
                player.getInventory().setHeldItemSlot(n3);
            } else {
                player.getInventory().setItemInMainHand(new ItemStack(Material.NETHERITE_AXE));
            }
            nM2.cfd = true;
            nM2.cfg = l2 + 5000L;
        }
        if (nM2.cfd && l2 >= nM2.cfg) {
            this.l(player, nM2);
            nM2.cfd = false;
            nM2.cfe = null;
            nM2.cff = -1;
            nM2.cfh = false;
        }
    }

    private void l(Player player, nM nM2) {
        if (nM2.tU()) {
            if (nM2.cff >= 0 && nM2.cff < 9) {
                player.getInventory().setHeldItemSlot(nM2.cff);
            }
            nM2.cff = -1;
            nM2.cfe = null;
            return;
        }
        player.getInventory().setItemInMainHand(nM2.cfe != null ? nM2.cfe : (nM2.wl() != null ? nM2.wl().clone() : this.cGU.BE().Cn().BV()));
    }

    private int j(Player player, String string) {
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getAmount() <= 0 || !itemStack.getType().name().endsWith(string)) continue;
            return i2;
        }
        return -1;
    }

    private void c(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (player2.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        if (!bl2 && nM2.wx() && player.getVelocity().getY() > 0.08) {
            return;
        }
        if (nM2.wv() && !bl2) {
            long l3 = nM2.wS();
            Runnable runnable = () -> {
                if (!(player.isValid() && Bukkit.isOwnedByCurrentRegion((Entity)player2) && nM.am(player2) && nM2.ar(l3))) {
                    nM2.as(l3);
                    return;
                }
                if (player2.getGameMode() == GameMode.SPECTATOR) {
                    nM2.as(l3);
                    return;
                }
                long l3 = System.currentTimeMillis();
                if (nM2.at(l3) || !this.f(player, nM2, l3)) {
                    nM2.as(l3);
                    return;
                }
                if (!bl2 && nM2.wx() && player.getVelocity().getY() > 0.08) {
                    nM2.as(l3);
                    return;
                }
                this.a(player, player2, nM2, bl2, l3, true);
                nM2.as(l3);
                if (!nM2.ut() && nM2.ww() && !nM2.cdV && qh.am((Entity)player) && nM.am(player2)) {
                    this.cGX.d(player, player2, nM2, l3);
                }
            };
            long l4 = this.a(nM2, bl2);
            if (l4 <= 0L) {
                runnable.run();
            } else {
                this.cGU.BD().b((Entity)player, runnable, l4);
            }
            return;
        }
        this.a(player, player2, nM2, bl2, l2, false);
        if (!nM2.ut() && nM2.ww() && !nM2.cdV && qh.am((Entity)player)) {
            this.cGX.d(player, player2, nM2, l2);
        }
    }

    private void a(Player player, Player player2, nM nM2, boolean bl2, long l2, boolean bl3) {
        if (!Bukkit.isOwnedByCurrentRegion((Entity)player2) || player2.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        if (!bl2 && nM2.wx() && player.getVelocity().getY() > 0.08) {
            return;
        }
        if (bl2 && !this.h(player, nM2, l2)) {
            return;
        }
        if (nM2.wI().a(player, player2, l2, true) > 10.0) {
            return;
        }
        double d2 = this.m(nM2);
        if (player.getLocation().distanceSquared(player2.getLocation()) > d2 * d2 || !player.hasLineOfSight((Entity)player2)) {
            return;
        }
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        boolean bl4 = itemStack != null && itemStack.getType().name().endsWith("_AXE");
        boolean bl5 = this.d0(player2);
        int n2 = player2.getCooldown(Material.SHIELD);
        int n3 = player2.getStatistic(Statistic.DEATHS);
        if (bl2) {
            player.setSprinting(false);
        } else if (bl3) {
            player.setSprinting(true);
        }
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cau = l2 + 350L;
        this.cGW.i1(player);
        player.swingMainHand();
        this.l(player, player2);
        nM2.cdA = l2;
        if (bl2) {
            nM2.z0(false);
        }
        nM2.wU();
        if (bl3) {
            player.setSprinting(false);
        }
        if (bl4 && bl5 && n2 == 0 && player2.getCooldown(Material.SHIELD) > 0) {
            nM2.cfh = true;
            nM2.cfi = l2;
        }
        this.cGU.BD().b((Entity)player2, () -> {
            int n3;
            if (player2.isValid() && (n3 = player2.getStatistic(Statistic.DEATHS)) > n3) {
                player2.setStatistic(Statistic.DEATHS, n3);
            }
        }, 1L);
        this.cGU.ar(player2);
    }

    public void l(Player player, Player player2) {
        if (player == null || player2 == null) {
            return;
        }
        boolean bl2 = this.d0(player2) && this.cGW.a(player2, (LivingEntity)player);
        int n2 = player2.getCooldown(Material.SHIELD);
        player.attack((Entity)player2);
        this.a(player2, bl2, n2);
    }

    private void a(Player player, boolean bl2, int n2) {
        if (player == null || !bl2 || n2 != 0 || player.getCooldown(Material.SHIELD) != 0) {
            return;
        }
        float f2 = 0.8f + ThreadLocalRandom.current().nextFloat() * 0.4f;
        player.getWorld().playSound(player.getLocation(), Sound.ITEM_SHIELD_BLOCK, SoundCategory.PLAYERS, 1.0f, f2);
    }

    private double d(Player player, Player player2, nM nM2, long l2, boolean bl2) {
        if (nM2 == null) {
            this.m(player, player2);
            return 0.0;
        }
        return nM2.wI().a(player, player2, l2, bl2);
    }

    private void m(Player player, Player player2) {
        Location location = player.getEyeLocation();
        Location location2 = qd.f0(player2);
        double d2 = location2.getX() - location.getX();
        double d3 = location2.getY() - location.getY();
        double d4 = location2.getZ() - location.getZ();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.001) {
            d5 = 0.001;
        }
        float f2 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f3 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        f3 = Math.max(-90.0f, Math.min(90.0f, f3));
        uk.applyPlayerRotation(player, f2, f3);
    }

    public void a(ud ud2, Player player, Player player2) {
        if (ud2 == null || player == null) {
            return;
        }
        ud2.NX().cancelNavigation();
        this.aj(ud2);
        if (!this.n(player, player2)) {
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        this.d(player, player2, nM2, System.currentTimeMillis(), false);
    }

    private void h(ud ud2, Player player, Player player2, nM nM2, long l2) {
        nM2.wT();
        nM2.z0(false);
        nM2.wU();
        nM2.cdL = Math.min(nM2.cdL, l2);
        ud2.NX().cancelNavigation();
        this.aj(ud2);
        player.setGravity(true);
        player.setSprinting(false);
        if (this.n(player, player2)) {
            this.d(player, player2, nM2, l2, false);
            this.cGW.a(player, nM2, player2.getLocation(), l2);
        }
        if (!nM2.cdG) {
            nM2.cdI = l2;
        }
        nM2.cdG = true;
        nM2.cdH = true;
        this.cGW.q(player, nM2);
    }

    public boolean a(Player player, Player player2, nM nM2, long l2) {
        return this.b(player, player2, nM2, l2);
    }

    public boolean d0(Player player) {
        return this.cGW.j0(player);
    }

    private boolean f(Player player, nM nM2, long l2) {
        if (this.g(player, nM2, l2) < 0.999) {
            return false;
        }
        try {
            return player.getCooledAttackStrength(0.0f) >= 0.91f;
        }
        catch (Throwable throwable) {
            return player.getAttackCooldown() >= 0.91f;
        }
    }

    private boolean n(Player player, Player player2) {
        return nM.al(player2) && player.getWorld().equals((Object)player2.getWorld());
    }

    private boolean b(Player player, Player player2, nM nM2, long l2) {
        if (!this.n(player, player2)) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d2 = location2.getY() - location.getY();
        if (d2 <= 0.9) {
            if (nM2 != null) {
                nM2.cft = 0L;
            }
            return false;
        }
        double d3 = this.h(location, location2);
        if (d3 <= 1.9) {
            if (nM2 != null) {
                nM2.cft = Math.max(nM2.cft, l2 + 650L);
            }
            return true;
        }
        return nM2 != null && l2 < nM2.cft && d3 <= 2.25;
    }

    private double g(Player player, nM nM2, long l2) {
        long l3 = this.d1(player);
        if (l3 <= 0L) {
            return 1.0;
        }
        return Math.max(0.0, Math.min(1.0, (double)(l2 - nM2.cdA) / (double)l3));
    }

    private long d1(Player player) {
        return Math.max(50L, Math.round(1000.0 / this.e0(player)));
    }

    private double e0(Player player) {
        AttributeInstance attributeInstance = player.getAttribute(Attribute.ATTACK_SPEED);
        double d2 = attributeInstance != null ? attributeInstance.getValue() : 4.0;
        return d2 > 0.01 ? d2 : 4.0;
    }

    public double m(nM nM2) {
        return switch (nM2.wL()) {
            case 0 -> this.cGV.ye();
            case 1 -> this.cGV.yf();
            case 2 -> this.cGV.yg();
            default -> this.cGV.yh();
        };
    }

    public double n(Material material) {
        if (material == null) {
            return 1.0;
        }
        return switch (material) {
            case Material.WOODEN_SWORD, Material.GOLDEN_SWORD -> 4.0;
            case Material.STONE_SWORD -> 5.0;
            case Material.IRON_SWORD -> 6.0;
            case Material.DIAMOND_SWORD -> 7.0;
            case Material.NETHERITE_SWORD -> 8.0;
            case Material.WOODEN_AXE, Material.GOLDEN_AXE -> 7.0;
            case Material.STONE_AXE, Material.IRON_AXE, Material.DIAMOND_AXE -> 9.0;
            case Material.NETHERITE_AXE -> 10.0;
            case Material.WOODEN_PICKAXE, Material.GOLDEN_PICKAXE -> 2.0;
            case Material.STONE_PICKAXE -> 3.0;
            case Material.IRON_PICKAXE -> 4.0;
            case Material.DIAMOND_PICKAXE, Material.NETHERITE_PICKAXE -> 5.0;
            case Material.WOODEN_SHOVEL, Material.GOLDEN_SHOVEL -> 2.5;
            case Material.STONE_SHOVEL -> 3.5;
            case Material.IRON_SHOVEL -> 4.5;
            case Material.DIAMOND_SHOVEL, Material.NETHERITE_SHOVEL -> 5.5;
            case Material.WOODEN_HOE, Material.STONE_HOE, Material.GOLDEN_HOE -> 1.0;
            case Material.IRON_HOE -> 2.0;
            case Material.DIAMOND_HOE -> 3.0;
            case Material.NETHERITE_HOE, Material.TRIDENT -> 4.0;
            default -> 1.0;
        };
    }

    private boolean a(Player player, Player player2, nM nM2) {
        if (!qh.am((Entity)player)) {
            return false;
        }
        if (player.getVelocity().getY() > 0.08) {
            return false;
        }
        if (!player.hasLineOfSight((Entity)player2)) {
            return false;
        }
        if (!this.b(player, player2, nM2)) {
            return false;
        }
        return this.e1(player);
    }

    private boolean a(Player player, nM nM2, boolean bl2) {
        return qn.b(nM2.cee, bl2, nM2.ceY, player.isInsideVehicle(), player.getVelocity().getY());
    }

    private boolean a(Player player, Player player2, nM nM2, double d2, long l2) {
        return this.h(player, nM2, l2) && d2 <= this.m(nM2) && player.hasLineOfSight((Entity)player2) && this.c(player, player2, nM2);
    }

    private boolean h(Player player, nM nM2, long l2) {
        return qn.a(nM2.ceg, qh.am((Entity)player), l2 - nM2.ceh, nM2.cek, nM2.cer, nM2.ces, nM2.ceq, nM2.ceo - nM2.cel, player.getLocation().getY() - nM2.cel, nM2.ceo - player.getLocation().getY(), player.getFallDistance(), player.getVelocity().getY(), nM2.cen);
    }

    private boolean b(Player player, Player player2, nM nM2) {
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d2 = this.h(location, location2);
        double d3 = Math.abs(location2.getY() - location.getY());
        return d2 <= this.n(nM2) && d3 <= 1.45;
    }

    private boolean c(Player player, Player player2, nM nM2) {
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d2 = this.h(location, location2);
        double d3 = Math.abs(location2.getY() - location.getY());
        return qn.i(d2, d3, this.m(nM2));
    }

    private double n(nM nM2) {
        double d2 = Math.min(this.m(nM2) - 0.12, 2.95);
        return Math.max(2.3, d2);
    }

    private boolean e1(Player player) {
        Location location = player.getLocation();
        Block block = location.clone().add(0.0, 1.0, 0.0).getBlock();
        Block block2 = location.clone().add(0.0, 2.0, 0.0).getBlock();
        return !block.getType().isSolid() && !block2.getType().isSolid();
    }

    private long a(nM nM2, boolean bl2) {
        if (!bl2) {
            return 1L;
        }
        return switch (nM2.wO()) {
            case 0 -> 2L;
            case 1 -> 1L;
            default -> 0L;
        };
    }

    private double h(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.sqrt(d2 * d2 + d3 * d3);
    }

    private double b(Player player, Player player2, nM nM2, long l2, double d2, double d3) {
        double d4 = 0.0;
        int n2 = nM2.n(l2, 2500L);
        d4 += Math.min(3.6, (double)n2 * 0.85);
        if (l2 - nM2.ceC <= 500L) {
            d4 += 0.9;
        }
        if (nM2.ceB >= 2) {
            d4 += Math.min(2.4, (double)(nM2.ceB - 1) * 0.7);
        }
        double d5 = player.getHealth() + player.getAbsorptionAmount();
        double d6 = player2.getHealth() + player2.getAbsorptionAmount();
        if (d6 > d5) {
            d4 += Math.min(3.5, (d6 - d5) * 0.3);
        }
        if (d2 < d3 * 0.75) {
            d4 += 1.4;
        } else if (d2 < d3) {
            d4 += 0.9;
        } else if (d2 < d3 + 0.6) {
            d4 += 0.35;
        }
        double d7 = 1.0 - this.g(player, nM2, l2);
        if (d7 > 0.05 && d2 < d3 + 0.35) {
            d4 += Math.min(1.5, d7 * 1.6);
        }
        if (nM2.am(l2)) {
            d4 += 1.8;
        }
        if (nM2.ua() && d2 < d3 + 0.35 && player2.isSprinting()) {
            d4 += 0.7;
        }
        if (nM2.cdG && d2 < d3 + 0.15) {
            d4 += 0.25;
        }
        return Math.max(0.0, d4 += (switch (nM2.wM()) {
            case 0 -> 0.75;
            case 2 -> -0.45;
            default -> 0.2;
        }));
    }

    private boolean a(nM nM2, long l2, double d2) {
        if (nM2.au(l2)) {
            return false;
        }
        double d3 = switch (nM2.wM()) {
            case 0 -> 3.6;
            case 2 -> 5.0;
            default -> 4.2;
        };
        return d2 >= d3;
    }

    private boolean a(Player player, Player player2, nM nM2, long l2, double d2, double d3, double d4) {
        if (!nM2.au(l2)) {
            return true;
        }
        double d5 = this.ac(d3);
        if (d2 >= d5 && this.g(player, nM2, l2) >= 0.9) {
            return true;
        }
        double d6 = switch (nM2.wM()) {
            case 0 -> 2.2;
            case 2 -> 3.0;
            default -> 2.6;
        };
        return d4 < d6 && d2 >= d3 + 0.35;
    }

    private double ac(double d2) {
        return Math.max(d2 + 1.25, 3.35);
    }

    private long a(nM nM2, double d2) {
        long l2 = switch (nM2.wM()) {
            case 0 -> 750L;
            case 2 -> 500L;
            default -> 620L;
        };
        long l3 = (long)Math.min(350.0, Math.max(0.0, (d2 - 3.0) * 85.0));
        return l2 + l3;
    }

    static boolean a(boolean bl2, double d2, double d3) {
        if (!Double.isFinite(d2) || !Double.isFinite(d3)) {
            return false;
        }
        double d4 = Math.max(0.0, d3);
        double d5 = d4 + 0.65;
        return bl2 ? d2 > d4 : d2 > d5;
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, float f2) {
        ub ub2 = ud2.ag(ub.class);
        if (ub2.getFollowing() != player2) {
            Supplier<Location> supplier = () -> {
                if (!this.n(player, player2)) {
                    return player.getEyeLocation().add(player.getLocation().getDirection());
                }
                Location location = nM2.wI().b(player, player2, System.currentTimeMillis());
                return location != null ? location : qd.f0(player2);
            };
            ud2.NX().getDefaultParameters().lookAt(supplier);
            ub2.follow((Entity)player2);
            try {
                ub2.getClass().getMethod("setFollowingMargin", Double.TYPE).invoke((Object)ub2, 0.5);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        nM2.y0(true);
        try {
            ud2.NX().getLocalParameters().updatePathRate(5);
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.a(ud2, f2);
    }

    private void a(ud ud2, float f2) {
        uf uf2 = ud2.NX();
        uf2.getDefaultParameters().speedModifier(f2);
        try {
            uf2.getLocalParameters().speedModifier(f2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void aj(ud ud2) {
        ub ub2;
        uf uf2 = ud2.NX();
        nM nM2 = ud2.ah(nM.class);
        boolean bl2 = uf2.isNavigating() || nM2 != null && nM2.wJ();
        uf2.getDefaultParameters().clearLookAt();
        if (bl2) {
            uf2.getLocalParameters().clearLookAt();
        }
        if ((ub2 = ud2.ah(ub.class)) != null && ub2.getFollowing() != null) {
            bl2 = true;
            ub2.follow(null);
        }
        if (bl2) {
            ud2.NZ();
        }
        if (nM2 != null) {
            nM2.y0(false);
        }
    }
}

