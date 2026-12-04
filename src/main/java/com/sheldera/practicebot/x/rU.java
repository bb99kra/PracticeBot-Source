/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Particle
 *  org.bukkit.Sound
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.player.PlayerItemConsumeEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pZ;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sQ;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.uk;
import java.lang.reflect.Method;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public final class rU {
    private static final int cTN = 2;
    private static final long cTO = 1600L;
    private static final double cTP = 4.0;
    private final rl cTQ;
    private final sQ cTR;

    public rU(rl rl2, sQ sQ2) {
        this.cTQ = rl2;
        this.cTR = sQ2;
    }

    public double m(qQ qQ2) {
        return qQ2.HE();
    }

    public boolean b(Player player, Player player2, sR sR2, long l2, double d2) {
        if (player == null || player2 == null || sR2 == null) {
            return true;
        }
        if (!player2.isValid() || player2.isDead()) {
            return false;
        }
        return d2 <= 4.0 || sR2.daB || sR2.daJ || sR2.dbC || sR2.daC || sR2.dbs;
    }

    public boolean g(Player player, sR sR2, long l2) {
        ItemStack itemStack;
        int n2;
        if (l2 < sR2.dar) {
            return false;
        }
        if (qi.g1(player) && player.getHealth() >= 10.0) {
            return false;
        }
        PlayerInventory playerInventory = player.getInventory();
        int n3 = -1;
        for (n2 = 0; n2 < 9; ++n2) {
            itemStack = playerInventory.getItem(n2);
            if (itemStack == null || itemStack.getType() != Material.GOLDEN_APPLE) continue;
            n3 = n2;
            break;
        }
        if (n3 == -1) {
            for (n2 = 9; n2 < Math.min(36, playerInventory.getStorageContents().length); ++n2) {
                itemStack = playerInventory.getItem(n2);
                if (itemStack == null || itemStack.getType() != Material.GOLDEN_APPLE) continue;
                ItemStack itemStack2 = playerInventory.getItem(5);
                playerInventory.setItem(5, itemStack);
                playerInventory.setItem(n2, itemStack2);
                n3 = 5;
                break;
            }
        }
        if (n3 == -1) {
            sR2.dav = 2;
            sR2.daw = 2;
            return false;
        }
        if (sR2.daw <= 0 || sR2.dav <= 0) {
            sR2.daw = 1 + this.cTQ.Ib().nextInt(2);
        }
        if (sR2.dav >= sR2.daw) {
            this.cTQ.v0(player);
            return false;
        }
        this.cTQ.p(sR2);
        player.setSprinting(false);
        playerInventory.setHeldItemSlot(n3);
        sR2.dao = true;
        ++sR2.dax;
        sR2.dap = l2;
        sR2.daq = 0L;
        sR2.cAY = l2;
        sR2.dat = this.j(player, Material.GOLDEN_APPLE);
        sR2.dau = player.getAbsorptionAmount();
        sR2.cAU = this.bl(player);
        sR2.das = this.f(player, Material.GOLDEN_APPLE);
        this.a(player, sR2, 0.72f);
        return true;
    }

    public boolean h(Player player, sR sR2, long l2) {
        long l3 = l2 - sR2.dap;
        if (l3 >= 1600L) {
            this.l(player, sR2);
            return false;
        }
        this.a(player, sR2, 0.42f);
        boolean bl2 = this.f(player, Material.GOLDEN_APPLE);
        sR2.das |= bl2;
        if (!bl2 && l3 >= 120L && l2 - sR2.cAY >= 160L) {
            sR2.cAY = l2;
            if (this.cTQ.Ip().a(player, Material.GOLDEN_APPLE)) {
                sR2.cAU |= this.bl(player);
                bl2 = this.f(player, Material.GOLDEN_APPLE);
                sR2.das |= bl2;
            }
        }
        if (!bl2 && l2 - sR2.daq >= 240L) {
            player.getWorld().playSound(player.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.48f, 1.0f + this.cTQ.Ib().nextFloat() * 0.2f);
            sR2.daq = l2;
            Location location = player.getEyeLocation().add(player.getLocation().getDirection().multiply(0.3));
            player.getWorld().spawnParticle(Particle.ITEM, location, 5, 0.1, 0.1, 0.1, 0.05, (Object)new ItemStack(Material.GOLDEN_APPLE));
        }
        return true;
    }

    public void l(Player player, sR sR2) {
        int n2;
        boolean bl2 = this.j(player, Material.GOLDEN_APPLE) < sR2.dat || player.getAbsorptionAmount() > sR2.dau + 0.25;
        boolean bl3 = false;
        if (!bl2 && sR2.cAU && this.f(player, Material.GOLDEN_APPLE)) {
            bl3 = true;
            try {
                player.completeUsingActiveItem();
                bl2 = this.j(player, Material.GOLDEN_APPLE) < sR2.dat || player.getAbsorptionAmount() > sR2.dau + 0.25;
            }
            catch (RuntimeException runtimeException) {
                sR2.cAU = false;
                sR2.das = false;
                bl3 = false;
            }
        } else if (sR2.cAU) {
            sR2.cAU = false;
        }
        if (!(bl2 || sR2.cAU || sR2.das || bl3)) {
            bl2 = this.L(player);
        }
        this.bn(player);
        sR2.dao = false;
        sR2.cAU = false;
        sR2.das = false;
        sR2.cAY = 0L;
        sR2.dat = 0;
        sR2.dau = 0.0;
        if (!bl2) {
            sR2.dar = System.currentTimeMillis() + 2500L;
            sR2.dav = Math.max(sR2.dav, Math.max(1, sR2.daw));
            this.cTQ.v0(player);
            return;
        }
        this.cTQ.Ip().o(player, Material.GOLDEN_APPLE);
        sR2.dar = 0L;
        ++sR2.dav;
        double d2 = player.getAttribute(Attribute.MAX_HEALTH).getValue();
        double d3 = player.getHealth() / d2;
        int n3 = n2 = sR2.daw <= 0 ? 1 : Math.min(2, sR2.daw);
        if (d3 < 0.5 && sR2.dav < n2) {
            long l2 = sR2.dax;
            this.cTQ.Ia().BD().b((Entity)player, () -> {
                Player player2;
                Entity entity;
                if (player == null || !player.isValid() || player.isDead()) {
                    return;
                }
                if (sR2.dax != l2) {
                    return;
                }
                if (sR2.dao) {
                    return;
                }
                Entity entity2 = entity = sR2.dak == null ? null : Bukkit.getEntity((UUID)sR2.dak);
                if (entity instanceof Player && Bukkit.isOwnedByCurrentRegion((Entity)(player2 = (Player)entity)) && player2.isValid() && !player2.isDead() && player2.getWorld().equals((Object)player.getWorld())) {
                    double d2 = player.getLocation().distance(player2.getLocation());
                    if (this.b(player, player2, sR2, System.currentTimeMillis(), d2)) {
                        this.cTQ.v0(player);
                        return;
                    }
                }
                this.g(player, sR2, System.currentTimeMillis());
            }, 2L);
        } else {
            this.cTQ.v0(player);
        }
    }

    private void a(Player player, sR sR2, float f2) {
        float f3;
        Player player2;
        if (player == null) {
            return;
        }
        if (this.cTQ.f(player, sR2)) {
            return;
        }
        if (sR2 != null) {
            sR2.dbf = null;
            sR2.dbg = 0L;
            sR2.dbh = null;
            sR2.dbi = 0L;
            sR2.dbj = -1L;
            sR2.daB = false;
            sR2.daJ = false;
        }
        if ((player2 = this.aa(sR2)) == null || !player2.isValid() || player2.isDead() || !player2.getWorld().equals((Object)player.getWorld())) {
            float f4 = player.getLocation().getYaw();
            float f5 = 0.0f;
            uk.applyPlayerRotation(player, f4, f5);
            float[] fArray = this.cTR.a(player.getUniqueId(), uUID -> new float[]{f4, f5});
            fArray[0] = f4;
            fArray[1] = f5;
            return;
        }
        Location location = player2.getEyeLocation();
        Location location2 = player.getEyeLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.001) {
            d5 = 0.001;
        }
        float f6 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f7 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        f7 = Math.max(-65.0f, Math.min(65.0f, f7));
        float[] fArray = this.cTR.a(player.getUniqueId(), uUID -> new float[]{player.getLocation().getYaw(), player.getLocation().getPitch()});
        for (f3 = f6 - fArray[0]; f3 > 180.0f; f3 -= 360.0f) {
        }
        while (f3 < -180.0f) {
            f3 += 360.0f;
        }
        float f8 = Math.max(0.05f, Math.min(1.0f, f2));
        float f9 = fArray[0] + f3 * f8;
        float f10 = fArray[1] + (f7 - fArray[1]) * f8;
        f10 = Math.max(-65.0f, Math.min(65.0f, f10));
        fArray[0] = f9;
        fArray[1] = f10;
        uk.applyPlayerRotation(player, f9, f10);
    }

    private Player aa(sR sR2) {
        Player player;
        if (sR2 == null || sR2.dak == null) {
            return null;
        }
        Entity entity = Bukkit.getEntity((UUID)sR2.dak);
        return entity instanceof Player && Bukkit.isOwnedByCurrentRegion((Entity)(player = (Player)entity)) ? player : null;
    }

    public void m(Player player, sR sR2) {
        this.bn(player);
        sR2.dao = false;
        sR2.cAU = false;
        sR2.das = false;
        ++sR2.dax;
        sR2.daq = 0L;
        sR2.cAY = 0L;
        sR2.dat = 0;
        sR2.dau = 0.0;
        this.cTQ.v0(player);
    }

    private boolean L(Player player) {
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack == null || itemStack.getType() != Material.GOLDEN_APPLE) {
            return false;
        }
        PlayerItemConsumeEvent playerItemConsumeEvent = new PlayerItemConsumeEvent(player, new ItemStack(Material.GOLDEN_APPLE), EquipmentSlot.HAND);
        Bukkit.getPluginManager().callEvent((Event)playerItemConsumeEvent);
        if (playerItemConsumeEvent.isCancelled()) {
            return false;
        }
        if (itemStack.getAmount() > 1) {
            itemStack.setAmount(itemStack.getAmount() - 1);
        } else {
            player.getInventory().setItemInMainHand(null);
        }
        player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true));
        player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true));
        pZ.bv(player);
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.55f, 1.0f);
        return true;
    }

    private boolean bl(Player player) {
        Method method = this.cTQ.Ia().BT();
        if (method == null) {
            return false;
        }
        try {
            method.invoke((Object)player, EquipmentSlot.HAND);
            ItemStack itemStack = player.getInventory().getItemInMainHand();
            return itemStack != null && itemStack.getType() == Material.GOLDEN_APPLE;
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            return false;
        }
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

    private void bn(Player player) {
        try {
            player.clearActiveItem();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private int j(Player player, Material material) {
        int n2 = 0;
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack == null || itemStack.getType() != material) continue;
            n2 += itemStack.getAmount();
        }
        return n2;
    }
}

