/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.block.BlockState
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.block.data.Levelled
 *  org.bukkit.block.data.Waterlogged
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.ExperienceOrb
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.Event
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockPlaceEvent
 *  org.bukkit.event.player.PlayerBucketEmptyEvent
 *  org.bukkit.event.player.PlayerBucketFillEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.vX;
import com.sheldera.practicebot.x.vY;
import com.sheldera.practicebot.x.vZ;
import com.sheldera.practicebot.x.vp;
import com.sheldera.practicebot.x.wa;
import com.sheldera.practicebot.x.wb;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Levelled;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.entity.Entity;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.Plugin;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class vW
implements Listener {
    private static final double dJo = 4.5;
    private static final double dJp = 20.25;
    private static final double dJq = 0.08;
    private static final BlockFace[] dJr = new BlockFace[]{BlockFace.DOWN, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST, BlockFace.UP};
    private static final double[][] dJs = new double[][]{{0.0, 0.0}, {-0.28, 0.0}, {0.28, 0.0}, {0.0, -0.28}, {0.0, 0.28}, {-0.24, -0.24}, {-0.24, 0.24}, {0.24, -0.24}, {0.24, 0.24}};
    private final PracticeBotPlugin dJt;
    private final Map<vY, wa> dJu = new ConcurrentHashMap<vY, wa>();
    private final Map<Integer, Long> dJv = new ConcurrentHashMap<Integer, Long>();
    private final ThreadLocal<Integer> dJw = ThreadLocal.withInitial(() -> 0);

    vW(PracticeBotPlugin practiceBotPlugin) {
        this.dJt = Objects.requireNonNull(practiceBotPlugin, "plugin");
        this.Gc();
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)practiceBotPlugin);
    }

    boolean a(int n2, Player player, Block block, Material material, Material material2, long l2) {
        this.Gc();
        vX vX2 = this.b(n2, player, block, material, material2);
        if (vX2 == null || !this.a(player, vX2)) {
            return false;
        }
        BlockData blockData = vX2.Gg();
        wb wb2 = vX2.Rv();
        BlockState blockState = block.getState();
        BlockData blockData2 = block.getBlockData().clone();
        ItemStack itemStack = player.getInventory().getItemInMainHand().clone();
        block.setBlockData(blockData, false);
        BlockPlaceEvent blockPlaceEvent = new BlockPlaceEvent(block, blockState, wb2.Gm(), itemStack, player, true, EquipmentSlot.HAND);
        this.b((Event)blockPlaceEvent);
        if (blockPlaceEvent.isCancelled() || !blockPlaceEvent.canBuild()) {
            block.setBlockData(blockData2, false);
            return false;
        }
        if (!vW.a(block.getBlockData(), blockData)) {
            return false;
        }
        if (!this.h(player, material2)) {
            block.setBlockData(blockData2, false);
            return false;
        }
        block.setBlockData(blockData, true);
        if (block.getType() != material || !this.b(player, material2)) {
            if (vW.a(block.getBlockData(), blockData)) {
                block.setBlockData(blockData2, false);
            }
            return false;
        }
        this.a(n2, block, blockData2, block.getBlockData().clone(), l2);
        return true;
    }

    boolean a(int n2, Player player, Block block, Material material, long l2) {
        this.Gc();
        vX vX2 = this.d(n2, player, block, material);
        if (vX2 == null || !this.a(player, vX2)) {
            return false;
        }
        Material material2 = this.am(material);
        wb wb2 = vX2.Rv();
        BlockData blockData = block.getBlockData().clone();
        BlockData blockData2 = material2.createBlockData();
        ItemStack itemStack = new ItemStack(Material.BUCKET);
        PlayerBucketEmptyEvent playerBucketEmptyEvent = new PlayerBucketEmptyEvent(player, block, wb2.Gm(), wb2.Gn(), material, itemStack, EquipmentSlot.HAND);
        this.b((Event)playerBucketEmptyEvent);
        ItemStack itemStack2 = vW.cloneOrNull(playerBucketEmptyEvent.getItemStack());
        if (playerBucketEmptyEvent.isCancelled() || !vW.a(block.getBlockData(), blockData) || !this.h(player, material) || !this.d(player, itemStack2) || material == Material.LAVA_BUCKET && !this.av(block)) {
            return false;
        }
        block.setBlockData(blockData2, true);
        if (block.getType() != material2 || !this.a(player, material, itemStack2)) {
            block.setBlockData(blockData, false);
            return false;
        }
        this.a(n2, block, blockData, block.getBlockData().clone(), l2);
        return true;
    }

    boolean av(Block block) {
        this.Gc();
        if (block == null) {
            return false;
        }
        boolean bl2 = this.aw(block);
        return !vp.a(this.ax(block), bl2, this.ax(block.getRelative(BlockFace.NORTH)), this.ax(block.getRelative(BlockFace.SOUTH)), this.ax(block.getRelative(BlockFace.WEST)), this.ax(block.getRelative(BlockFace.EAST)));
    }

    private boolean aw(Block block) {
        Block block2 = block.getRelative(BlockFace.UP);
        for (int i2 = 1; i2 <= 4; ++i2) {
            if (this.ax(block2)) {
                return true;
            }
            if (!block2.getType().isAir()) {
                return false;
            }
            block2 = block2.getRelative(BlockFace.UP);
        }
        return false;
    }

    private boolean ax(Block block) {
        Waterlogged waterlogged;
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        if (vp.ah(material)) {
            return true;
        }
        BlockData blockData = block.getBlockData();
        return blockData instanceof Waterlogged && (waterlogged = (Waterlogged)blockData).isWaterlogged();
    }

    boolean a(int n2, Player player, Block block, Material material, Material material2) {
        this.Gc();
        vX vX2 = this.c(n2, player, block, material, material2);
        if (vX2 == null || !this.a(player, vX2)) {
            return false;
        }
        RayTraceResult rayTraceResult = this.u(player, block);
        boolean bl2 = player.getEyeLocation().getBlock().equals((Object)block);
        BlockData blockData = block.getBlockData().clone();
        BlockFace blockFace = bl2 ? BlockFace.UP : rayTraceResult.getHitBlockFace();
        PlayerBucketFillEvent playerBucketFillEvent = new PlayerBucketFillEvent(player, block, block, blockFace, Material.BUCKET, new ItemStack(material2), EquipmentSlot.HAND);
        this.b((Event)playerBucketFillEvent);
        ItemStack itemStack = vW.cloneOrNull(playerBucketFillEvent.getItemStack());
        if (playerBucketFillEvent.isCancelled() || !vW.a(block.getBlockData(), blockData) || !this.h(player, Material.BUCKET) || !this.d(player, itemStack)) {
            return false;
        }
        this.az(block);
        block.setType(Material.AIR, true);
        if (!this.a(player, Material.BUCKET, itemStack)) {
            block.setBlockData(blockData, false);
            return false;
        }
        return true;
    }

    boolean c(int n2, Player player, Block block, Material material) {
        boolean bl2;
        ItemStack itemStack;
        this.Gc();
        ItemStack itemStack2 = itemStack = player == null ? null : player.getInventory().getItemInMainHand();
        if (!this.d(n2, player, block) || material == null || block.getType() != material || vW.w(itemStack) || !itemStack.getType().name().endsWith("_SWORD")) {
            return false;
        }
        RayTraceResult rayTraceResult = this.w(player, block);
        boolean bl3 = player.getEyeLocation().getBlock().equals((Object)block);
        if (!(bl3 || rayTraceResult != null && rayTraceResult.getHitBlockFace() != null)) {
            return false;
        }
        BlockData blockData = block.getBlockData().clone();
        BlockBreakEvent blockBreakEvent = new BlockBreakEvent(block, player);
        this.b((Event)blockBreakEvent);
        if (blockBreakEvent.isCancelled() || !vW.a(block.getBlockData(), blockData)) {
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
        this.az(block);
        ItemStack itemStack4 = player.getInventory().getItemInMainHand();
        if (!vW.w(itemStack4) && itemStack4.getType().name().endsWith("_SWORD")) {
            ItemStack itemStack5 = itemStack4.damage(1, (LivingEntity)player);
            player.getInventory().setItemInMainHand(vW.w(itemStack5) ? null : itemStack5);
        }
        if (blockBreakEvent.getExpToDrop() > 0) {
            block.getWorld().spawn(block.getLocation().add(0.5, 0.5, 0.5), ExperienceOrb.class, experienceOrb -> experienceOrb.setExperience(blockBreakEvent.getExpToDrop()));
        }
        return true;
    }

    void cw(int n2) {
        this.Gc();
        ArrayList<wa> arrayList = new ArrayList<wa>();
        for (wa wa2 : this.dJu.values()) {
            if (wa2.dJH != n2) continue;
            arrayList.add(wa2);
        }
        for (wa wa2 : arrayList) {
            this.a(wa2, true);
        }
        this.dJv.remove(n2);
    }

    void Dh() {
        this.Gc();
        ArrayList<wa> arrayList = new ArrayList<wa>(this.dJu.values());
        for (wa wa2 : arrayList) {
            this.a(wa2, true);
        }
        this.dJv.clear();
    }

    boolean a(int n2, Block block) {
        this.Gc();
        if (block == null) {
            return false;
        }
        wa wa2 = this.dJu.get(vY.ba(block));
        return wa2 != null && wa2.dJH == n2;
    }

    Location s(Player player, Block block) {
        this.Gc();
        if (player == null || block == null || !player.getWorld().equals((Object)block.getWorld())) {
            return null;
        }
        wb wb2 = this.t(player, block);
        return wb2 == null ? null : wb2.Gs().clone();
    }

    vX b(int n2, Player player, Block block, Material material, Material material2) {
        BlockData blockData;
        this.Gc();
        if (!this.d(n2, player, block) || material == null || !material.isBlock() || material.isAir() || material2 == null || !this.h(player, material2) || this.dJu.containsKey(vY.ba(block)) || !this.ay(block) || material.isSolid() && this.l(block)) {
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
        wb wb2 = this.t(player, block);
        return wb2 == null ? null : new vX(vZ.PLACE_BLOCK, block, wb2, wb2.Gs().clone(), material2, blockData);
    }

    vX d(int n2, Player player, Block block, Material material) {
        this.Gc();
        Material material2 = this.am(material);
        if (material2 == null || !this.d(n2, player, block) || !this.h(player, material) || this.dJu.containsKey(vY.ba(block)) || block.isLiquid() || !block.isReplaceable() || material == Material.LAVA_BUCKET && !this.av(block) || material == Material.WATER_BUCKET && block.getWorld().isUltraWarm()) {
            return null;
        }
        wb wb2 = this.t(player, block);
        return wb2 == null ? null : new vX(vZ.EMPTY_BUCKET, block, wb2, wb2.Gs().clone(), material, material2.createBlockData());
    }

    vX c(int n2, Player player, Block block, Material material, Material material2) {
        this.Gc();
        if (!(this.d(n2, player, block) && this.am(material2) == material && block.getType() == material && this.at(block) && this.h(player, Material.BUCKET))) {
            return null;
        }
        Location location = this.v(player, block);
        if (location == null) {
            return null;
        }
        return new vX(vZ.PICK_UP_FLUID, block, null, location, Material.BUCKET, block.getBlockData().clone());
    }

    boolean a(Player player, vX vX2) {
        this.Gc();
        if (player == null || vX2 == null || vX2.Gl() == null || !player.isValid() || player.isDead() || !player.getWorld().equals((Object)vX2.Gl().getWorld()) || !this.h(player, vX2.Go())) {
            return false;
        }
        if (vX2.Ru() == vZ.PICK_UP_FLUID) {
            if (player.getEyeLocation().getBlock().equals((Object)vX2.Gl())) {
                return true;
            }
            RayTraceResult rayTraceResult = this.u(player, vX2.Gl());
            return rayTraceResult != null && rayTraceResult.getHitBlockFace() != null;
        }
        return vX2.Rv() != null && this.a(player, vX2.Rv());
    }

    Location d(Player player, Block block) {
        double[][] dArrayArray;
        this.Gc();
        if (player == null || block == null || !player.getWorld().equals((Object)block.getWorld()) || vW.b(player.getEyeLocation(), block) > 20.25) {
            return null;
        }
        Location location = vW.n(block);
        if (player.getEyeLocation().getBlock().equals((Object)block)) {
            return location;
        }
        for (double[] dArray : dArrayArray = new double[][]{{0.0, 0.0, 0.0}, {-0.44, 0.0, 0.0}, {0.44, 0.0, 0.0}, {0.0, -0.44, 0.0}, {0.0, 0.44, 0.0}, {0.0, 0.0, -0.44}, {0.0, 0.0, 0.44}}) {
            Location location2 = location.clone().add(dArray[0], dArray[1], dArray[2]);
            if (!this.a(player.getEyeLocation(), location2, block, FluidCollisionMode.NEVER, false)) continue;
            return location2;
        }
        return null;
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

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBlockPlace(BlockPlaceEvent blockPlaceEvent) {
        if (this.dJw.get() == 0) {
            this.az(blockPlaceEvent.getBlockPlaced());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBlockBreak(BlockBreakEvent blockBreakEvent) {
        if (this.dJw.get() == 0) {
            this.az(blockBreakEvent.getBlock());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBucketEmpty(PlayerBucketEmptyEvent playerBucketEmptyEvent) {
        if (this.dJw.get() == 0) {
            this.az(playerBucketEmptyEvent.getBlock());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExternalBucketFill(PlayerBucketFillEvent playerBucketFillEvent) {
        if (this.dJw.get() == 0) {
            this.az(playerBucketFillEvent.getBlock());
        }
    }

    private boolean d(int n2, Player player, Block block) {
        if (n2 < 0 || player == null || block == null || !this.dJt.isEnabled() || !player.isValid() || player.isDead() || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        World world = block.getWorld();
        int n3 = block.getY();
        if (n3 < world.getMinHeight() || n3 >= world.getMaxHeight()) {
            return false;
        }
        Location location = vW.n(block);
        return world.getWorldBorder().isInside(location) && vW.b(player.getEyeLocation(), block) <= 20.25;
    }

    private boolean ay(Block block) {
        return block.isReplaceable() && !block.isLiquid();
    }

    private boolean l(Block block) {
        if (!Bukkit.isOwnedByCurrentRegion((Location)block.getLocation(), (int)1)) {
            return true;
        }
        double d2 = 0.001;
        BoundingBox boundingBox = new BoundingBox((double)block.getX() + d2, (double)block.getY() + d2, (double)block.getZ() + d2, (double)block.getX() + 1.0 - d2, (double)block.getY() + 1.0 - d2, (double)block.getZ() + 1.0 - d2);
        return !block.getWorld().getNearbyEntities(boundingBox, entity -> entity instanceof LivingEntity && Bukkit.isOwnedByCurrentRegion((Entity)entity) && entity.isValid() && !entity.isDead()).isEmpty();
    }

    private wb t(Player player, Block block) {
        Location location = player.getEyeLocation();
        wb wb2 = null;
        double d2 = Double.MAX_VALUE;
        block0: for (BlockFace blockFace : dJr) {
            Vector vector;
            Vector vector2;
            Block block2 = block.getRelative(blockFace);
            if (block2.isReplaceable() || block2.isLiquid()) continue;
            BlockFace blockFace2 = blockFace.getOppositeFace();
            Location location2 = vW.n(block).add((double)blockFace.getModX() * 0.51, (double)blockFace.getModY() * 0.51, (double)blockFace.getModZ() * 0.51);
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
            for (double[] dArray : dJs) {
                Location location3 = location2.clone().add(vector2.clone().multiply(dArray[0])).add(vector.clone().multiply(dArray[1]));
                double d3 = location.distanceSquared(location3);
                if (d3 > 20.25 || d3 >= d2 || !this.a(location, location3, block2, blockFace2, FluidCollisionMode.NEVER, false)) continue;
                wb2 = new wb(block2, blockFace2, location3.clone());
                d2 = d3;
                continue block0;
            }
        }
        return wb2;
    }

    private boolean a(Player player, wb wb2) {
        Location location = player.getEyeLocation();
        Vector vector = location.getDirection();
        if (vector.lengthSquared() < 1.0E-6) {
            return false;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), 4.58, FluidCollisionMode.NEVER, false);
        return rayTraceResult != null && wb2.Gm().equals((Object)rayTraceResult.getHitBlock()) && wb2.Gn() == rayTraceResult.getHitBlockFace();
    }

    private RayTraceResult u(Player player, Block block) {
        Location location = player.getEyeLocation();
        Vector vector = location.getDirection();
        if (vector.lengthSquared() < 1.0E-6) {
            return null;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), 4.58, FluidCollisionMode.SOURCE_ONLY, false);
        return rayTraceResult != null && block.equals((Object)rayTraceResult.getHitBlock()) ? rayTraceResult : null;
    }

    private Location v(Player player, Block block) {
        double[][] dArrayArray;
        Location location = player.getEyeLocation();
        if (location.getBlock().equals((Object)block)) {
            return vW.n(block);
        }
        Location location2 = vW.n(block);
        for (double[] dArray : dArrayArray = new double[][]{{0.0, 0.0, 0.0}, {-0.34, 0.0, 0.0}, {0.34, 0.0, 0.0}, {0.0, -0.34, 0.0}, {0.0, 0.34, 0.0}, {0.0, 0.0, -0.34}, {0.0, 0.0, 0.34}}) {
            Location location3 = location2.clone().add(dArray[0], dArray[1], dArray[2]);
            if (!this.a(location, location3, block, FluidCollisionMode.ALWAYS, false)) continue;
            return location3;
        }
        return null;
    }

    private RayTraceResult w(Player player, Block block) {
        Location location = player.getEyeLocation();
        Vector vector = location.getDirection();
        if (vector.lengthSquared() < 1.0E-6) {
            return null;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), 4.58, FluidCollisionMode.NEVER, false);
        return rayTraceResult != null && block.equals((Object)rayTraceResult.getHitBlock()) ? rayTraceResult : null;
    }

    private boolean a(Location location, Location location2, Block block, FluidCollisionMode fluidCollisionMode, boolean bl2) {
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 1.0E-6 || d2 > 4.58) {
            return false;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), d2 + 0.08, fluidCollisionMode, bl2);
        return rayTraceResult != null && block.equals((Object)rayTraceResult.getHitBlock());
    }

    private boolean a(Location location, Location location2, Block block, BlockFace blockFace, FluidCollisionMode fluidCollisionMode, boolean bl2) {
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 1.0E-6 || d2 > 4.58) {
            return false;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), d2 + 0.08, fluidCollisionMode, bl2);
        return rayTraceResult != null && block.equals((Object)rayTraceResult.getHitBlock()) && blockFace == rayTraceResult.getHitBlockFace();
    }

    private boolean at(Block block) {
        Levelled levelled;
        BlockData blockData = block.getBlockData();
        return !(blockData instanceof Levelled) || (levelled = (Levelled)blockData).getLevel() == levelled.getMinimumLevel();
    }

    private Material am(Material material) {
        if (material == Material.WATER_BUCKET) {
            return Material.WATER;
        }
        if (material == Material.LAVA_BUCKET) {
            return Material.LAVA;
        }
        return null;
    }

    private boolean h(Player player, Material material) {
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        return itemStack != null && itemStack.getType() == material && itemStack.getAmount() > 0;
    }

    private boolean b(Player player, Material material) {
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) {
            return false;
        }
        if (itemStack.getAmount() == 1) {
            player.getInventory().setItemInMainHand(new ItemStack(Material.AIR));
        } else {
            itemStack.setAmount(itemStack.getAmount() - 1);
        }
        return true;
    }

    private boolean a(Player player, Material material, ItemStack itemStack) {
        if (!this.h(player, material) || !this.d(player, itemStack)) {
            return false;
        }
        PlayerInventory playerInventory = player.getInventory();
        ItemStack itemStack2 = playerInventory.getItemInMainHand();
        if (itemStack2.getAmount() == 1) {
            playerInventory.setItemInMainHand(vW.w(itemStack) ? new ItemStack(Material.AIR) : itemStack.clone());
            return true;
        }
        itemStack2.setAmount(itemStack2.getAmount() - 1);
        if (!vW.w(itemStack)) {
            playerInventory.addItem(new ItemStack[]{itemStack.clone()});
        }
        return true;
    }

    private boolean d(Player player, ItemStack itemStack) {
        if (vW.w(itemStack)) {
            return true;
        }
        PlayerInventory playerInventory = player.getInventory();
        ItemStack itemStack2 = playerInventory.getItemInMainHand();
        if (itemStack2 == null || itemStack2.getAmount() <= 1) {
            return true;
        }
        int n2 = playerInventory.getHeldItemSlot();
        ItemStack[] itemStackArray = playerInventory.getStorageContents();
        int n3 = itemStack.getAmount();
        for (int i2 = 0; i2 < itemStackArray.length; ++i2) {
            if (i2 == n2) continue;
            ItemStack itemStack3 = itemStackArray[i2];
            if (vW.w(itemStack3)) {
                n3 -= itemStack.getMaxStackSize();
            } else if (itemStack3.isSimilar(itemStack) && itemStack3.getAmount() < itemStack3.getMaxStackSize()) {
                n3 -= itemStack3.getMaxStackSize() - itemStack3.getAmount();
            }
            if (n3 > 0) continue;
            return true;
        }
        return false;
    }

    private void a(int n2, Block block, BlockData blockData, BlockData blockData2, long l2) {
        vY vY2 = vY.ba(block);
        long l3 = this.dK(n2);
        wa wa2 = new wa(n2, l3, vY2, blockData.clone(), blockData2.clone());
        this.dJu.put(vY2, wa2);
        if (l2 > 0L) {
            wa2.dJM = this.dJt.BD().b(block.getLocation(), () -> this.a(vY2, n2, l3), l2);
        }
    }

    private long dK(int n3) {
        return this.dJv.compute(n3, (n2, l2) -> l2 == null || l2 == Long.MAX_VALUE ? 1L : l2 + 1L);
    }

    private void a(vY vY2, int n2, long l2) {
        this.Gc();
        wa wa2 = this.dJu.get(vY2);
        if (wa2 == null || wa2.dJH != n2 || wa2.dJI != l2) {
            return;
        }
        wa2.dJM = null;
        this.a(wa2, true);
    }

    private void az(Block block) {
        if (block == null) {
            return;
        }
        wa wa2 = this.dJu.get(vY.ba(block));
        if (wa2 != null) {
            this.a(wa2, false);
        }
    }

    private void a(wa wa2, boolean bl2) {
        World world;
        wa wa3 = this.dJu.get(wa2.dJJ);
        if (wa3 == null || wa3.dJI != wa2.dJI || wa3.dJH != wa2.dJH) {
            return;
        }
        World world2 = world = bl2 ? Bukkit.getWorld((UUID)wa2.dJJ.Da()) : null;
        if (bl2 && world != null && !Bukkit.isOwnedByCurrentRegion((World)world, (int)(wa2.dJJ.Gp() >> 4), (int)(wa2.dJJ.Gr() >> 4))) {
            if (this.dJt.isEnabled()) {
                Location location = new Location(world, (double)wa2.dJJ.Gp(), (double)wa2.dJJ.Gq(), (double)wa2.dJJ.Gr());
                this.dJt.BD().c(location, () -> this.a(wa2, true));
                return;
            }
            bl2 = false;
        }
        this.dJu.remove(wa2.dJJ);
        if (wa2.dJM != null) {
            wa2.dJM.cancel();
            wa2.dJM = null;
        }
        if (bl2) {
            this.a(wa2);
        }
    }

    private void a(wa wa2) {
        World world = Bukkit.getWorld((UUID)wa2.dJJ.Da());
        if (world == null) {
            return;
        }
        Block block = world.getBlockAt(wa2.dJJ.Gp(), wa2.dJJ.Gq(), wa2.dJJ.Gr());
        if (vW.a(block.getBlockData(), wa2.dJL)) {
            Material material = wa2.dJL.getMaterial();
            boolean bl2 = material == Material.WATER || material == Material.LAVA;
            block.setBlockData(wa2.dJK.clone(), bl2);
        }
    }

    private void b(Event event) {
        this.dJw.set(this.dJw.get() + 1);
        try {
            Bukkit.getPluginManager().callEvent(event);
            this.c(event);
        }
        finally {
            int n2 = this.dJw.get() - 1;
            if (n2 == 0) {
                this.dJw.remove();
            } else {
                this.dJw.set(n2);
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
    }

    private void Gc() {
    }

    private static boolean a(BlockData blockData, BlockData blockData2) {
        return blockData != null && blockData2 != null && blockData.getAsString().equals(blockData2.getAsString());
    }

    private static ItemStack cloneOrNull(ItemStack itemStack) {
        return vW.w(itemStack) ? null : itemStack.clone();
    }

    private static boolean w(ItemStack itemStack) {
        return itemStack == null || itemStack.getType().isAir() || itemStack.getAmount() <= 0;
    }

    private static Location n(Block block) {
        return block.getLocation().add(0.5, 0.5, 0.5);
    }

    private static double b(Location location, Block block) {
        double d2 = vW.d(location.getX(), block.getX(), (double)block.getX() + 1.0);
        double d3 = vW.d(location.getY(), block.getY(), (double)block.getY() + 1.0);
        double d4 = vW.d(location.getZ(), block.getZ(), (double)block.getZ() + 1.0);
        double d5 = location.getX() - d2;
        double d6 = location.getY() - d3;
        double d7 = location.getZ() - d4;
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

