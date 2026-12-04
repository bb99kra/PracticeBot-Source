/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Keyed
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Tag
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.block.BlockState
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.minecart.ExplosiveMinecart
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.Event$Result
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.Action
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockFadeEvent
 *  org.bukkit.event.block.BlockIgniteEvent
 *  org.bukkit.event.block.BlockIgniteEvent$IgniteCause
 *  org.bukkit.event.block.BlockPlaceEvent
 *  org.bukkit.event.entity.EntityExplodeEvent
 *  org.bukkit.event.entity.EntityPlaceEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.vehicle.VehicleDestroyEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.pQ;
import com.sheldera.practicebot.x.pS;
import com.sheldera.practicebot.x.pT;
import com.sheldera.practicebot.x.pU;
import com.sheldera.practicebot.x.pV;
import com.sheldera.practicebot.x.pW;
import com.sheldera.practicebot.x.pX;
import com.sheldera.practicebot.x.pY;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockFadeEvent;
import org.bukkit.event.block.BlockIgniteEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class pR
implements Listener {
    private static final double cFz = 4.5;
    private static final double cFA = 20.25;
    private static final double cFB = 0.08;
    private static final BlockFace[] cFC = new BlockFace[]{BlockFace.DOWN, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST, BlockFace.UP};
    private static final double[][] cFD = new double[][]{{0.0, 0.0}, {-0.28, 0.0}, {0.28, 0.0}, {0.0, -0.28}, {0.0, 0.28}, {-0.24, -0.24}, {-0.24, 0.24}, {0.24, -0.24}, {0.24, 0.24}};
    private static final double[][] cFE = new double[][]{{0.5, 0.1, 0.5}, {0.25, 0.1, 0.5}, {0.75, 0.1, 0.5}, {0.5, 0.1, 0.25}, {0.5, 0.1, 0.75}, {0.5, 0.25, 0.5}};
    private final PracticeBotPlugin cFF;
    private final Map<pU, pX> cFG = new ConcurrentHashMap<pU, pX>();
    private final Map<UUID, pY> cFH = new ConcurrentHashMap<UUID, pY>();
    private final Map<pV, AtomicLong> cFI = new ConcurrentHashMap<pV, AtomicLong>();
    private final AtomicLong cFJ = new AtomicLong();
    private final ThreadLocal<Integer> cFK = ThreadLocal.withInitial(() -> 0);

    pR(PracticeBotPlugin practiceBotPlugin) {
        this.cFF = Objects.requireNonNull(practiceBotPlugin, "plugin");
        this.Gc();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)practiceBotPlugin);
    }

    pT a(int n2, Player player, Block block, Material material) {
        this.Gc();
        if (material == null || !material.isBlock() || material.isAir()) {
            return null;
        }
        return this.a(pS.SUPPORT_BLOCK, n2, player, block, material, material);
    }

    pT b(int n2, Player player, Block block, Material material) {
        return this.a(n2, player, block, material);
    }

    pT a(int n2, Player player, Block block) {
        this.Gc();
        return this.a(pS.RAIL, n2, player, block, Material.RAIL, Material.RAIL);
    }

    pT b(int n2, Player player, Block block) {
        this.Gc();
        return this.a(pS.FIRE, n2, player, block, Material.FIRE, Material.FLINT_AND_STEEL);
    }

    pT c(int n2, Player player, Block block) {
        this.Gc();
        if (!(this.d(n2, player, block) && Tag.RAILS.isTagged((Keyed)block.getType()) && this.h(player, Material.TNT_MINECART))) {
            return null;
        }
        pW pW2 = this.f(player, block);
        if (pW2 == null) {
            return null;
        }
        return new pT(pS.TNT_MINECART, n2, player.getUniqueId(), block, pW2.Gm(), pW2.Gn(), pW2.Gs(), Material.TNT_MINECART, block.getBlockData().clone(), null, pW2.Gm().getBlockData().clone());
    }

    boolean a(Player player, pT pT2) {
        this.Gc();
        if (!(player != null && pT2 != null && pT2.Gl() != null && player.isValid() && !player.isDead() && player.getUniqueId().equals(pT2.Gk()) && player.getWorld().equals((Object)pT2.Gl().getWorld()) && this.h(player, pT2.Go()))) {
            return false;
        }
        RayTraceResult rayTraceResult = this.bu(player);
        return rayTraceResult != null && pT2.Gm().equals((Object)rayTraceResult.getHitBlock()) && pT2.Gn() == rayTraceResult.getHitBlockFace();
    }

    boolean a(int n2, Player player, pT pT2, boolean bl2, long l2) {
        this.Gc();
        if (pT2 == null || pT2.Gi() != pS.SUPPORT_BLOCK) {
            return false;
        }
        return this.a(n2, player, pT2, bl2, l2, pT2.Gg().getMaterial());
    }

    boolean b(int n2, Player player, pT pT2, boolean bl2, long l2) {
        this.Gc();
        if (pT2 == null || pT2.Gi() != pS.RAIL) {
            return false;
        }
        return this.a(n2, player, pT2, bl2, l2, Material.RAIL);
    }

    boolean c(int n2, Player player, pT pT2, boolean bl2, long l2) {
        this.Gc();
        pT pT3 = this.a(n2, player, pT2);
        if (pT3 == null || pT3.Gi() != pS.FIRE || !this.a(pT2, pT3) || !this.a(player, pT3)) {
            return false;
        }
        ItemStack itemStack = player.getInventory().getItemInMainHand().clone();
        PlayerInteractEvent playerInteractEvent = new PlayerInteractEvent(player, Action.RIGHT_CLICK_BLOCK, itemStack, pT3.Gm(), pT3.Gn(), EquipmentSlot.HAND);
        this.b((Event)playerInteractEvent);
        if (playerInteractEvent.isCancelled() || playerInteractEvent.useInteractedBlock() == Event.Result.DENY || playerInteractEvent.useItemInHand() == Event.Result.DENY || !pR.a(pT3.Gl().getBlockData(), pT3.Gf()) || !this.h(player, Material.FLINT_AND_STEEL)) {
            return false;
        }
        BlockIgniteEvent blockIgniteEvent = new BlockIgniteEvent(pT3.Gl(), BlockIgniteEvent.IgniteCause.FLINT_AND_STEEL, (Entity)player);
        this.b((Event)blockIgniteEvent);
        if (blockIgniteEvent.isCancelled() || !pR.a(pT3.Gl().getBlockData(), pT3.Gf()) || !this.h(player, Material.FLINT_AND_STEEL)) {
            return false;
        }
        BlockData blockData = pT3.Gl().getBlockData().clone();
        pT3.Gl().setBlockData(pT3.Gg().clone(), true);
        if (pT3.Gl().getType() != Material.FIRE) {
            if (pR.a(pT3.Gl().getBlockData(), pT3.Gg())) {
                pT3.Gl().setBlockData(blockData, false);
            }
            return false;
        }
        if (pQ.b(true, bl2)) {
            this.i(player, Material.FLINT_AND_STEEL);
        }
        player.swingMainHand();
        this.a(n2, pT3.Gl(), blockData, pT3.Gl().getBlockData().clone(), l2);
        return true;
    }

    ExplosiveMinecart d(int n2, Player player, pT pT2, boolean bl2, long l2) {
        ExplosiveMinecart explosiveMinecart;
        this.Gc();
        pT pT3 = this.a(n2, player, pT2);
        if (pT3 == null || pT3.Gi() != pS.TNT_MINECART || !this.a(pT2, pT3) || !this.a(player, pT3)) {
            return null;
        }
        ItemStack itemStack = player.getInventory().getItemInMainHand().clone();
        PlayerInteractEvent playerInteractEvent = new PlayerInteractEvent(player, Action.RIGHT_CLICK_BLOCK, itemStack, pT3.Gm(), pT3.Gn(), EquipmentSlot.HAND);
        this.b((Event)playerInteractEvent);
        if (playerInteractEvent.isCancelled() || playerInteractEvent.useInteractedBlock() == Event.Result.DENY || playerInteractEvent.useItemInHand() == Event.Result.DENY || !Tag.RAILS.isTagged((Keyed)pT3.Gl().getType()) || !pR.a(pT3.Gl().getBlockData(), pT3.Gf()) || !this.h(player, Material.TNT_MINECART)) {
            return null;
        }
        Location location = pT3.Gl().getLocation().add(0.5, 0.1, 0.5);
        try {
            explosiveMinecart = (ExplosiveMinecart)pT3.Gl().getWorld().spawn(location, ExplosiveMinecart.class);
        }
        catch (IllegalArgumentException | IllegalStateException runtimeException) {
            return null;
        }
        if (explosiveMinecart == null || !explosiveMinecart.isValid() || explosiveMinecart.isDead()) {
            if (explosiveMinecart != null && !explosiveMinecart.isDead()) {
                explosiveMinecart.remove();
            }
            return null;
        }
        EntityPlaceEvent entityPlaceEvent = new EntityPlaceEvent((Entity)explosiveMinecart, player, pT3.Gm(), pT3.Gn(), EquipmentSlot.HAND);
        this.b((Event)entityPlaceEvent);
        if (entityPlaceEvent.isCancelled() || !explosiveMinecart.isValid() || explosiveMinecart.isDead() || !Tag.RAILS.isTagged((Keyed)pT3.Gl().getType()) || !pR.a(pT3.Gl().getBlockData(), pT3.Gf()) || !this.h(player, Material.TNT_MINECART)) {
            if (explosiveMinecart.isValid() && !explosiveMinecart.isDead()) {
                explosiveMinecart.remove();
            }
            return null;
        }
        if (pQ.b(true, bl2) && !this.b(player, Material.TNT_MINECART)) {
            explosiveMinecart.remove();
            return null;
        }
        player.swingMainHand();
        this.a(n2, explosiveMinecart, l2);
        return explosiveMinecart;
    }

    boolean a(int n2, Block block) {
        this.Gc();
        if (block == null) {
            return false;
        }
        pX pX2 = this.cFG.get(pU.o(block));
        return pX2 != null && pX2.cGg == n2;
    }

    boolean b(int n2, UUID uUID) {
        this.Gc();
        pY pY2 = uUID == null ? null : this.cFH.get(uUID);
        return pY2 != null && pY2.cGm == n2;
    }

    Location d(Player player, Block block) {
        this.Gc();
        if (player == null || block == null || !player.isValid() || player.isDead() || !player.getWorld().equals((Object)block.getWorld()) || pR.b(player.getEyeLocation(), block) > 20.25) {
            return null;
        }
        if (player.getEyeLocation().getBlock().equals((Object)block)) {
            return pR.n(block);
        }
        pW pW2 = this.f(player, block);
        return pW2 == null ? null : pW2.Gs().clone();
    }

    boolean c(int n2, Player player, Block block, Material material) {
        boolean bl2;
        ItemStack itemStack;
        this.Gc();
        ItemStack itemStack2 = itemStack = player == null ? null : player.getInventory().getItemInMainHand();
        if (!this.d(n2, player, block) || material == null || block.getType() != material || pR.w(itemStack) || !itemStack.getType().name().endsWith("_SWORD")) {
            return false;
        }
        RayTraceResult rayTraceResult = this.bu(player);
        boolean bl3 = player.getEyeLocation().getBlock().equals((Object)block);
        if (!(bl3 || rayTraceResult != null && block.equals((Object)rayTraceResult.getHitBlock()))) {
            return false;
        }
        BlockData blockData = block.getBlockData().clone();
        BlockBreakEvent blockBreakEvent = new BlockBreakEvent(block, player);
        this.b((Event)blockBreakEvent);
        if (blockBreakEvent.isCancelled() || !pR.a(block.getBlockData(), blockData)) {
            return false;
        }
        ItemStack itemStack3 = player.getInventory().getItemInMainHand().clone();
        if (blockBreakEvent.isDropItems()) {
            bl2 = block.breakNaturally(itemStack3, true);
        } else {
            block.setType(Material.AIR, true);
            boolean bl4 = bl2 = block.getType() != material;
        }
        if (!bl2 && block.getType() == material) {
            return false;
        }
        this.m(block);
        this.af(block.getLocation());
        ItemStack itemStack4 = player.getInventory().getItemInMainHand();
        if (!pR.w(itemStack4) && itemStack4.getType().name().endsWith("_SWORD")) {
            ItemStack itemStack5 = itemStack4.damage(1, (LivingEntity)player);
            player.getInventory().setItemInMainHand(pR.w(itemStack5) ? null : itemStack5);
        }
        return true;
    }

    void a(Block block, float f2, Entity entity) {
        this.Gc();
        if (block == null || entity == null || !block.getWorld().equals((Object)entity.getWorld())) {
            return;
        }
        float f3 = Math.max(0.0f, Math.min(1.0f, f2));
        Location location = block.getLocation();
        for (Player player : block.getWorld().getPlayers()) {
            if (!(player.getLocation().distanceSquared(location) <= 9216.0)) continue;
            player.sendBlockDamage(location, f3, entity);
        }
    }

    void ag(UUID uUID) {
        pY pY2;
        this.Gc();
        pY pY3 = pY2 = uUID == null ? null : this.cFH.remove(uUID);
        if (pY2 != null && pY2.cGl != null) {
            pY2.cGl.cancel();
        }
    }

    void cw(int n2) {
        this.Gc();
        ArrayList<pX> arrayList = new ArrayList<pX>();
        for (pX iterator2 : this.cFG.values()) {
            if (iterator2.cGg != n2) continue;
            arrayList.add(iterator2);
        }
        for (pX pX2 : arrayList) {
            this.a(pX2, true);
        }
        ArrayList arrayList2 = new ArrayList();
        for (pY pY2 : this.cFH.values()) {
            if (pY2.cGm != n2) continue;
            arrayList2.add(pY2);
        }
        Iterator iterator = arrayList2.iterator();
        while (iterator.hasNext()) {
            pY pY2;
            pY2 = (pY)iterator.next();
            this.a(pY2, true);
        }
    }

    void Dh() {
        this.Gc();
        for (pX object : new ArrayList<pX>(this.cFG.values())) {
            this.a(object, true);
        }
        for (pY pY2 : new ArrayList<pY>(this.cFH.values())) {
            this.a(pY2, true);
        }
    }

    long i(Location location, Location location2) {
        long l2 = -3750763034362895579L;
        l2 = this.a(l2, location);
        return this.a(l2, location2);
    }

    private long a(long l2, Location location) {
        if (location == null || location.getWorld() == null) {
            return l2;
        }
        UUID uUID = location.getWorld().getUID();
        int n2 = location.getBlockX() >> 4;
        int n3 = location.getBlockZ() >> 4;
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                AtomicLong atomicLong = this.cFI.get(new pV(uUID, n2 + i2, n3 + i3));
                long l3 = atomicLong == null ? 0L : atomicLong.get();
                l2 = (l2 ^ l3) * 1099511628211L;
            }
        }
        return l2;
    }

    private void af(Location location) {
        if (location == null || location.getWorld() == null) {
            return;
        }
        pV pV3 = new pV(location.getWorld().getUID(), location.getBlockX() >> 4, location.getBlockZ() >> 4);
        this.cFI.computeIfAbsent(pV3, pV2 -> new AtomicLong()).incrementAndGet();
    }

    private pT a(pS pS2, int n2, Player player, Block block, Material material, Material material2) {
        BlockData blockData;
        if (!this.d(n2, player, block) || material == null || !material.isBlock() || material.isAir() || material2 == null || !this.h(player, material2) || this.cFG.containsKey(pU.o(block)) || !block.isReplaceable() || block.isLiquid() || material.isSolid() && this.l(block)) {
            return null;
        }
        try {
            blockData = material.createBlockData();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
        if (!block.canPlace(blockData)) {
            return null;
        }
        pW pW2 = this.e(player, block);
        if (pW2 == null) {
            return null;
        }
        return new pT(pS2, n2, player.getUniqueId(), block, pW2.Gm(), pW2.Gn(), pW2.Gs(), material2, block.getBlockData().clone(), blockData, pW2.Gm().getBlockData().clone());
    }

    private boolean a(int n2, Player player, pT pT2, boolean bl2, long l2, Material material) {
        pT pT3 = this.a(n2, player, pT2);
        if (pT3 == null || !this.a(pT2, pT3) || !this.a(player, pT3)) {
            return false;
        }
        Block block = pT3.Gl();
        BlockData blockData = block.getBlockData().clone();
        BlockState blockState = block.getState();
        ItemStack itemStack = player.getInventory().getItemInMainHand().clone();
        block.setBlockData(pT3.Gg().clone(), false);
        BlockPlaceEvent blockPlaceEvent = new BlockPlaceEvent(block, blockState, pT3.Gm(), itemStack, player, true, EquipmentSlot.HAND);
        this.b((Event)blockPlaceEvent);
        if (blockPlaceEvent.isCancelled() || !blockPlaceEvent.canBuild()) {
            block.setBlockData(blockData, false);
            return false;
        }
        if (!pR.a(block.getBlockData(), pT3.Gg())) {
            return false;
        }
        if (!this.h(player, pT3.Go())) {
            block.setBlockData(blockData, false);
            return false;
        }
        block.setBlockData(pT3.Gg().clone(), true);
        if (block.getType() != material) {
            if (pR.a(block.getBlockData(), pT3.Gg())) {
                block.setBlockData(blockData, false);
            }
            return false;
        }
        if (pQ.b(true, bl2) && !this.b(player, pT3.Go())) {
            if (pR.a(block.getBlockData(), pT3.Gg())) {
                block.setBlockData(blockData, false);
            }
            return false;
        }
        player.swingMainHand();
        this.a(n2, block, blockData, block.getBlockData().clone(), l2);
        return true;
    }

    private pT a(int n2, Player player, pT pT2) {
        if (pT2 == null || pT2.Gj() != n2 || player == null || !player.getUniqueId().equals(pT2.Gk())) {
            return null;
        }
        return switch (pT2.Gi().ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> this.a(n2, player, pT2.Gl(), pT2.Gg().getMaterial());
            case 1 -> this.a(n2, player, pT2.Gl());
            case 2 -> this.b(n2, player, pT2.Gl());
            case 3 -> this.c(n2, player, pT2.Gl());
        };
    }

    private boolean a(pT pT2, pT pT3) {
        return pT2 != null && pT3 != null && pT2.Gi() == pT3.Gi() && pT2.Gj() == pT3.Gj() && pT2.Gk().equals(pT3.Gk()) && pT2.Gl().equals((Object)pT3.Gl()) && pT2.Gm().equals((Object)pT3.Gm()) && pT2.Gn() == pT3.Gn() && pT2.Go() == pT3.Go() && pR.a(pT2.Gf(), pT3.Gf()) && pR.a(pT2.Gh(), pT3.Gh());
    }

    private boolean d(int n2, Player player, Block block) {
        if (n2 < 0 || player == null || block == null || !this.cFF.isEnabled() || !player.isValid() || player.isDead() || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        World world = block.getWorld();
        if (block.getY() < world.getMinHeight() || block.getY() >= world.getMaxHeight()) {
            return false;
        }
        return world.getWorldBorder().isInside(pR.n(block)) && pR.b(player.getEyeLocation(), block) <= 20.25;
    }

    private boolean l(Block block) {
        if (!Bukkit.isOwnedByCurrentRegion((Location)block.getLocation(), (int)1)) {
            return true;
        }
        double d2 = 0.001;
        BoundingBox boundingBox = new BoundingBox((double)block.getX() + d2, (double)block.getY() + d2, (double)block.getZ() + d2, (double)block.getX() + 1.0 - d2, (double)block.getY() + 1.0 - d2, (double)block.getZ() + 1.0 - d2);
        return !block.getWorld().getNearbyEntities(boundingBox, entity -> entity instanceof LivingEntity && Bukkit.isOwnedByCurrentRegion((Entity)entity) && entity.isValid() && !entity.isDead()).isEmpty();
    }

    private pW e(Player player, Block block) {
        Location location = player.getEyeLocation();
        pW pW2 = null;
        double d2 = Double.MAX_VALUE;
        block0: for (BlockFace blockFace : cFC) {
            Vector vector;
            Vector vector2;
            Block block2 = block.getRelative(blockFace);
            if (block2.isReplaceable() || block2.isLiquid()) continue;
            BlockFace blockFace2 = blockFace.getOppositeFace();
            Location location2 = pR.n(block).add((double)blockFace.getModX() * 0.51, (double)blockFace.getModY() * 0.51, (double)blockFace.getModZ() * 0.51);
            if (blockFace.getModX() != 0) {
                vector2 = new Vector(0.0, 1.0, 0.0);
                vector = new Vector(0.0, 0.0, 1.0);
            } else if (blockFace.getModY() != 0) {
                vector2 = new Vector(1.0, 0.0, 0.0);
                vector = new Vector(0.0, 0.0, 1.0);
            } else {
                vector2 = new Vector(1.0, 0.0, 0.0);
                vector = new Vector(0.0, 1.0, 0.0);
            }
            for (double[] dArray : cFD) {
                Location location3 = location2.clone().add(vector2.clone().multiply(dArray[0])).add(vector.clone().multiply(dArray[1]));
                double d3 = location.distanceSquared(location3);
                if (d3 > 20.25 || d3 >= d2 || !this.a(location, location3, block2, blockFace2)) continue;
                pW2 = new pW(block2, blockFace2, location3.clone());
                d2 = d3;
                continue block0;
            }
        }
        return pW2;
    }

    private pW f(Player player, Block block) {
        Location location = player.getEyeLocation();
        for (double[] dArray : cFE) {
            RayTraceResult rayTraceResult;
            Location location2 = block.getLocation().add(dArray[0], dArray[1], dArray[2]);
            Vector vector = location2.toVector().subtract(location.toVector());
            double d2 = vector.length();
            if (d2 < 1.0E-6 || d2 > 4.58 || (rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), d2 + 0.08, FluidCollisionMode.NEVER, false)) == null || !block.equals((Object)rayTraceResult.getHitBlock()) || rayTraceResult.getHitBlockFace() == null) continue;
            Location location3 = rayTraceResult.getHitPosition() == null ? location2 : rayTraceResult.getHitPosition().toLocation(block.getWorld());
            return new pW(block, rayTraceResult.getHitBlockFace(), location3);
        }
        return null;
    }

    private RayTraceResult bu(Player player) {
        Location location = player.getEyeLocation();
        Vector vector = location.getDirection();
        if (vector.lengthSquared() < 1.0E-6) {
            return null;
        }
        return location.getWorld().rayTraceBlocks(location, vector.normalize(), 4.58, FluidCollisionMode.NEVER, false);
    }

    private boolean a(Location location, Location location2, Block block, BlockFace blockFace) {
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 1.0E-6 || d2 > 4.58) {
            return false;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), d2 + 0.08, FluidCollisionMode.NEVER, false);
        return rayTraceResult != null && block.equals((Object)rayTraceResult.getHitBlock()) && blockFace == rayTraceResult.getHitBlockFace();
    }

    private boolean h(Player player, Material material) {
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        return !pR.w(itemStack) && itemStack.getType() == material;
    }

    private boolean b(Player player, Material material) {
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (pR.w(itemStack) || itemStack.getType() != material) {
            return false;
        }
        if (itemStack.getAmount() == 1) {
            player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
        } else {
            itemStack.setAmount(itemStack.getAmount() - 1);
        }
        return true;
    }

    private void i(Player player, Material material) {
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (pR.w(itemStack) || itemStack.getType() != material) {
            return;
        }
        ItemStack itemStack2 = itemStack.damage(1, (LivingEntity)player);
        player.getInventory().setItemInMainHand(pR.w(itemStack2) ? new ItemStack(Material.AIR) : itemStack2);
    }

    private void a(int n2, Block block, BlockData blockData, BlockData blockData2, long l2) {
        pU pU2 = pU.o(block);
        this.m(block);
        long l3 = this.Gb();
        pX pX2 = new pX(n2, l3, pU2, blockData.clone(), blockData2.clone());
        this.cFG.put(pU2, pX2);
        this.af(block.getLocation());
        pX2.cGl = this.cFF.BD().b(block.getLocation(), () -> this.a(pU2, l3), pQ.bh(l2));
    }

    private void a(pU pU2, long l2) {
        this.Gc();
        pX pX2 = this.cFG.get(pU2);
        if (pX2 == null || pX2.cGh != l2) {
            return;
        }
        this.a(pX2, true);
    }

    private void a(pX pX2, boolean bl2) {
        World world;
        boolean bl3;
        pX pX3 = this.cFG.get(pX2.cGi);
        boolean bl4 = bl3 = pX3 == pX2 && pX3.cGh == pX2.cGh;
        if (!bl3) {
            return;
        }
        World world2 = world = bl2 ? Bukkit.getWorld((UUID)pX2.cGi.Da()) : null;
        if (bl2 && world != null && !Bukkit.isOwnedByCurrentRegion((World)world, (int)(pX2.cGi.Gp() >> 4), (int)(pX2.cGi.Gr() >> 4))) {
            if (this.cFF.isEnabled()) {
                Location location = new Location(world, (double)pX2.cGi.Gp(), (double)pX2.cGi.Gq(), (double)pX2.cGi.Gr());
                this.cFF.BD().c(location, () -> this.a(pX2, true));
                return;
            }
            bl2 = false;
        }
        this.cFG.remove(pX2.cGi);
        if (pX2.cGl != null) {
            pX2.cGl.cancel();
        }
        if (!bl2) {
            return;
        }
        if (world == null) {
            return;
        }
        Block block = world.getBlockAt(pX2.cGi.Gp(), pX2.cGi.Gq(), pX2.cGi.Gr());
        boolean bl5 = pR.a(block.getBlockData(), pX2.cGk);
        if (pQ.c(bl3, bl5)) {
            block.setBlockData(pX2.cGj.clone(), true);
            this.af(block.getLocation());
        }
    }

    private void m(Block block) {
        if (block == null) {
            return;
        }
        pX pX2 = this.cFG.remove(pU.o(block));
        if (pX2 != null && pX2.cGl != null) {
            pX2.cGl.cancel();
        }
    }

    private void a(int n2, ExplosiveMinecart explosiveMinecart, long l2) {
        this.ag(explosiveMinecart.getUniqueId());
        long l3 = this.Gb();
        pY pY2 = new pY(n2, l3, explosiveMinecart.getUniqueId());
        this.cFH.put(pY2.cGo, pY2);
        this.af(explosiveMinecart.getLocation());
        pY2.cGl = this.cFF.BD().a((Entity)explosiveMinecart, () -> this.d(pY2.cGo, l3), () -> this.cFH.remove(pY2.cGo, pY2), pQ.bh(l2));
    }

    private void d(UUID uUID, long l2) {
        this.Gc();
        pY pY2 = this.cFH.get(uUID);
        if (pY2 == null || pY2.cGn != l2) {
            return;
        }
        this.a(pY2, true);
    }

    private void a(pY pY2, boolean bl2) {
        boolean bl3;
        pY pY3 = this.cFH.get(pY2.cGo);
        boolean bl4 = bl3 = pY3 == pY2 && pY3.cGn == pY2.cGn;
        if (!bl3) {
            return;
        }
        this.cFH.remove(pY2.cGo);
        if (pY2.cGl != null) {
            pY2.cGl.cancel();
        }
        if (!bl2) {
            return;
        }
        Entity entity = Bukkit.getEntity((UUID)pY2.cGo);
        if (!(entity instanceof ExplosiveMinecart)) {
            return;
        }
        ExplosiveMinecart explosiveMinecart = (ExplosiveMinecart)entity;
        if (!Bukkit.isOwnedByCurrentRegion((Entity)explosiveMinecart)) {
            this.cFF.BD().c((Entity)explosiveMinecart, () -> this.a(explosiveMinecart, bl3));
            return;
        }
        this.a(explosiveMinecart, bl3);
    }

    private void a(ExplosiveMinecart explosiveMinecart, boolean bl2) {
        boolean bl3 = this.a(explosiveMinecart);
        if (pQ.b(bl2, explosiveMinecart.isValid(), explosiveMinecart.isDead(), bl3)) {
            this.af(explosiveMinecart.getLocation());
            explosiveMinecart.remove();
        }
    }

    private boolean a(ExplosiveMinecart explosiveMinecart) {
        return explosiveMinecart != null && explosiveMinecart.isIgnited();
    }

    private long Gb() {
        return this.cFJ.updateAndGet(l2 -> l2 == Long.MAX_VALUE ? 1L : l2 + 1L);
    }

    private void b(Event event) {
        this.cFK.set(this.cFK.get() + 1);
        try {
            Bukkit.getPluginManager().callEvent(event);
            this.c(event);
        }
        finally {
            int n2 = this.cFK.get() - 1;
            if (n2 == 0) {
                this.cFK.remove();
            } else {
                this.cFK.set(n2);
            }
        }
    }

    private void c(Event event) {
        Cancellable cancellable;
        if (event instanceof Cancellable) {
            cancellable = (Cancellable)event;
            cancellable.setCancelled(false);
        }
        if (event instanceof BlockPlaceEvent) {
            cancellable = (BlockPlaceEvent)event;
            cancellable.setBuild(true);
        }
        if (event instanceof PlayerInteractEvent) {
            cancellable = (PlayerInteractEvent)event;
            cancellable.setUseInteractedBlock(Event.Result.ALLOW);
            cancellable.setUseItemInHand(Event.Result.ALLOW);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBlockPlace(BlockPlaceEvent blockPlaceEvent) {
        if (this.cFK.get() == 0) {
            this.m(blockPlaceEvent.getBlockPlaced());
            this.af(blockPlaceEvent.getBlockPlaced().getLocation());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBlockBreak(BlockBreakEvent blockBreakEvent) {
        if (this.cFK.get() == 0) {
            this.m(blockBreakEvent.getBlock());
            this.af(blockBreakEvent.getBlock().getLocation());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBlockIgnite(BlockIgniteEvent blockIgniteEvent) {
        if (this.cFK.get() == 0) {
            this.m(blockIgniteEvent.getBlock());
            this.af(blockIgniteEvent.getBlock().getLocation());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBlockFade(BlockFadeEvent blockFadeEvent) {
        if (this.cFK.get() == 0) {
            this.m(blockFadeEvent.getBlock());
            this.af(blockFadeEvent.getBlock().getLocation());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onVehicleDestroy(VehicleDestroyEvent vehicleDestroyEvent) {
        this.af(vehicleDestroyEvent.getVehicle().getLocation());
        this.ag(vehicleDestroyEvent.getVehicle().getUniqueId());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onEntityExplode(EntityExplodeEvent entityExplodeEvent) {
        this.af(entityExplodeEvent.getLocation());
        if (entityExplodeEvent.getEntity() instanceof ExplosiveMinecart && this.cFH.containsKey(entityExplodeEvent.getEntity().getUniqueId()) && this.cFF.Bs().zt()) {
            entityExplodeEvent.setYield(0.0f);
        }
        this.ag(entityExplodeEvent.getEntity().getUniqueId());
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onEntityRemoved(EntityRemoveFromWorldEvent entityRemoveFromWorldEvent) {
        if (entityRemoveFromWorldEvent.getEntity() instanceof ExplosiveMinecart) {
            this.af(entityRemoveFromWorldEvent.getEntity().getLocation());
        }
        this.ag(entityRemoveFromWorldEvent.getEntity().getUniqueId());
    }

    private void Gc() {
    }

    private static boolean a(BlockData blockData, BlockData blockData2) {
        return blockData != null && blockData2 != null && blockData.getAsString().equals(blockData2.getAsString());
    }

    private static boolean w(ItemStack itemStack) {
        return itemStack == null || itemStack.getType().isAir() || itemStack.getAmount() <= 0;
    }

    private static Location n(Block block) {
        return block.getLocation().add(0.5, 0.5, 0.5);
    }

    private static double b(Location location, Block block) {
        double d2 = pR.d(location.getX(), block.getX(), (double)block.getX() + 1.0);
        double d3 = pR.d(location.getY(), block.getY(), (double)block.getY() + 1.0);
        double d4 = pR.d(location.getZ(), block.getZ(), (double)block.getZ() + 1.0);
        double d5 = location.getX() - d2;
        double d6 = location.getY() - d3;
        double d7 = location.getZ() - d4;
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

