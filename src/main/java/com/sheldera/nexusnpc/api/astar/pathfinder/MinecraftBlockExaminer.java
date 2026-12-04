/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.block.data.Waterlogged
 *  org.bukkit.block.data.type.Fence
 *  org.bukkit.block.data.type.Slab
 *  org.bukkit.block.data.type.Slab$Type
 *  org.bukkit.block.data.type.TrapDoor
 *  org.bukkit.block.data.type.Wall
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Squid
 *  org.bukkit.entity.WaterMob
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$PassableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockExaminer$StandableState;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer$LadderClimber;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.nL;
import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Waterlogged;
import org.bukkit.block.data.type.Fence;
import org.bukkit.block.data.type.Slab;
import org.bukkit.block.data.type.TrapDoor;
import org.bukkit.block.data.type.Wall;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Squid;
import org.bukkit.entity.WaterMob;
import org.bukkit.util.Vector;

public class MinecraftBlockExaminer
implements BlockExaminer {
    private NPC npc;
    private static final Set<Material> avd;
    private static final Set<Material> ave;
    private static final Set<Material> avf;
    private static final Set<Material> avg;
    private static final Material avh;
    private static final /* synthetic */ String avi;
    private static final /* synthetic */ String avj;
    private static final /* synthetic */ String avk;
    private static final /* synthetic */ String avl;
    private static final /* synthetic */ String avm;
    private static final /* synthetic */ String avn;
    private static final /* synthetic */ String avo;
    private static final /* synthetic */ String avp;
    private static final /* synthetic */ String avq;
    private static final /* synthetic */ String avr;
    private static final /* synthetic */ String avs;
    private static final /* synthetic */ String avt;
    private static final /* synthetic */ String avu;
    private static final /* synthetic */ String avv;
    private static final /* synthetic */ String avw;
    private static final /* synthetic */ String avx;
    private static final /* synthetic */ String avy;
    private static final /* synthetic */ String avz;
    private static final /* synthetic */ String avA;
    private static final /* synthetic */ String avB;

    public MinecraftBlockExaminer() {
    }

    public MinecraftBlockExaminer(NPC nPC) {
        this.npc = nPC;
    }

    @Override
    public BlockExaminer$StandableState a(BlockSource blockSource, PathPoint pathPoint) {
        boolean bl2;
        Vector vector = pathPoint.ke();
        if (!blockSource.B(vector.getBlockY())) {
            return BlockExaminer$StandableState.NOT_STANDABLE;
        }
        Material material = blockSource.q(vector.getBlockX(), vector.getBlockY() - 1, vector.getBlockZ());
        Material material2 = blockSource.c(vector);
        boolean bl3 = bl2 = MinecraftBlockExaminer.b(material, blockSource.o(vector.getBlockX(), vector.getBlockY() - 1, vector.getBlockZ())) || MinecraftBlockExaminer.b(material2, material) || this.c(material);
        if (!bl2) {
            return BlockExaminer$StandableState.NOT_STANDABLE;
        }
        if (!MinecraftBlockExaminer.d(material)) {
            if (pathPoint.kc() == null) {
                return BlockExaminer$StandableState.NOT_STANDABLE;
            }
            Vector vector2 = pathPoint.kc().ke();
            if ((vector2.getX() != vector.getX() || vector2.getZ() != vector.getZ()) && vector.clone().subtract(pathPoint.kc().ke()).getY() == 1.0) {
                return BlockExaminer$StandableState.NOT_STANDABLE;
            }
        }
        return BlockExaminer$StandableState.STANDABLE;
    }

    @Override
    public float b(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        Material material = blockSource.q(vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ());
        Material material2 = blockSource.q(vector.getBlockX(), vector.getBlockY() - 1, vector.getBlockZ());
        Material material3 = blockSource.c(vector);
        if (material == avh || material3 == avh || material2 == Material.SOUL_SAND || material2 == Material.ICE) {
            return 2.0f;
        }
        if ((this.npc == null || !MinecraftBlockExaminer.d(this.npc.getCosmeticEntity())) && MinecraftBlockExaminer.c(blockSource.c(vector), blockSource.a(vector))) {
            if (material3 == Material.LAVA || material3.name().equals(avi)) {
                return 4.0f;
            }
            return 2.0f;
        }
        return 0.0f;
    }

    boolean c(Material material) {
        return avd.contains(material);
    }

    @Override
    public BlockExaminer$PassableState c(BlockSource blockSource, PathPoint pathPoint) {
        Vector vector = pathPoint.ke();
        Material material = blockSource.c(vector);
        Material material2 = blockSource.q(vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ());
        Material material3 = blockSource.q(vector.getBlockX(), vector.getBlockY() - 1, vector.getBlockZ());
        if (this.c(material) && (this.c(material2) || this.c(material3))) {
            pathPoint.a(new MinecraftBlockExaminer$LadderClimber(this));
            return BlockExaminer$PassableState.PASSABLE;
        }
        if (!MinecraftBlockExaminer.a(material, blockSource.o(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ())) || !MinecraftBlockExaminer.a(material2, blockSource.o(vector.getBlockX(), vector.getBlockY() + 1, vector.getBlockZ()))) {
            return BlockExaminer$PassableState.IMPASSABLE;
        }
        return BlockExaminer$PassableState.PASSABLE;
    }

    private static boolean d(Material material) {
        return !avf.contains(material);
    }

    public static boolean a(Block ... blockArray) {
        Block block;
        boolean bl2 = true;
        Block[] blockArray2 = blockArray;
        int n2 = blockArray2.length;
        for (int i2 = 0; i2 < n2 && (bl2 = MinecraftBlockExaminer.a((block = blockArray2[i2]).getType(), block.getBlockData())); ++i2) {
        }
        return bl2;
    }

    public static boolean a(Material ... materialArray) {
        boolean bl2 = true;
        for (Material material : materialArray) {
            bl2 &= !material.isSolid();
        }
        return bl2;
    }

    public static boolean a(Material material, BlockData blockData) {
        boolean bl2;
        boolean bl3 = bl2 = !material.isSolid();
        if (SpigotUtil.oG()) {
            if (blockData instanceof Slab) {
                Slab slab = (Slab)blockData;
                if (slab.getType() != Slab.Type.BOTTOM) {
                    bl2 = false;
                }
            } else if (blockData instanceof TrapDoor) {
                TrapDoor trapDoor = (TrapDoor)blockData;
                bl2 &= trapDoor.isOpen();
            }
        }
        return bl2;
    }

    public static boolean b(Block block) {
        boolean bl2 = MinecraftBlockExaminer.b(block.getType(), block.getBlockData());
        if (!bl2) {
            return false;
        }
        Block block2 = block.getRelative(BlockFace.UP);
        return MinecraftBlockExaminer.a(block2, block2.getRelative(BlockFace.UP));
    }

    public static boolean e(Material material) {
        return !avg.contains(material) && material.isSolid();
    }

    public static boolean b(Material material, BlockData blockData) {
        boolean bl2 = MinecraftBlockExaminer.e(material);
        if (!bl2 && SpigotUtil.oG() && blockData instanceof TrapDoor) {
            bl2 = !((TrapDoor)blockData).isOpen();
        }
        return bl2;
    }

    public static Location a(Location location, int n2, int n3) {
        return MinecraftBlockExaminer.a(location, n2, n3, null, new Random());
    }

    public static Location a(Location location, int n2, int n3, Function<Block, Boolean> function) {
        return MinecraftBlockExaminer.a(location, n2, n3, function, new Random());
    }

    public static Location a(Location location, int n2, int n3, Function<Block, Boolean> function, Random random) {
        for (int i2 = 0; i2 < 10; ++i2) {
            Block block;
            int n4 = location.getBlockX() + random.nextInt(2 * n2 + 1) - n2;
            int n5 = location.getBlockY() + random.nextInt(2 * n3 + 1) - n3;
            int n6 = location.getBlockZ() + random.nextInt(2 * n2 + 1) - n2;
            if (!location.getWorld().isChunkLoaded(n4 >> 4, n6 >> 4) || !MinecraftBlockExaminer.b(block = location.getWorld().getBlockAt(n4, n5, n6)) || function != null && !function.apply(block).booleanValue()) continue;
            return block.getLocation().add(0.0, 1.0, 0.0);
        }
        return null;
    }

    public static Location a(Location location, int n2) {
        return MinecraftBlockExaminer.b(location, n2, n2);
    }

    public static Location b(Location location, int n2, int n3) {
        return MinecraftBlockExaminer.b(location, n2, n3, (Block block) -> true);
    }

    public static Location b(Location location, int n2, int n3, Function<Block, Boolean> function) {
        Block block = location.getBlock();
        if (function.apply(block).booleanValue() && MinecraftBlockExaminer.b(block.getRelative(BlockFace.DOWN))) {
            return location;
        }
        for (int i2 = -n3; i2 <= n3; ++i2) {
            for (int i3 = -n2; i3 <= n2; ++i3) {
                for (int i4 = -n2; i4 <= n2; ++i4) {
                    Block block2;
                    if (!block.getWorld().isChunkLoaded(block.getX() + i3 >> 4, block.getZ() + i4 >> 4) || !function.apply(block2 = block.getRelative(i3, i2, i4)).booleanValue() || !MinecraftBlockExaminer.b(block2.getRelative(BlockFace.DOWN))) continue;
                    return block2.getLocation();
                }
            }
        }
        return location;
    }

    public static Location b(Location location, int n2) {
        Block block = location.getBlock();
        if (MinecraftBlockExaminer.b(block.getRelative(BlockFace.DOWN))) {
            return location;
        }
        for (int i2 = 0; i2 <= n2; ++i2) {
            Block block2 = block.getRelative(0, i2, 0);
            if (!MinecraftBlockExaminer.b(block2.getRelative(BlockFace.DOWN))) continue;
            return location.clone().add(0.0, (double)i2, 0.0);
        }
        return location;
    }

    public static boolean f(Material material) {
        return material.name().contains(avj) && !material.name().contains(avk);
    }

    public static boolean g(Material material) {
        return material.name().contains(avl) && !material.name().contains(avm);
    }

    public static boolean b(Material ... materialArray) {
        for (Material material : materialArray) {
            if (!ave.contains(material)) continue;
            return true;
        }
        return false;
    }

    public static boolean c(Block block) {
        return MinecraftBlockExaminer.c(block.getType(), block.getBlockData());
    }

    public static boolean c(Material material, BlockData blockData) {
        if (MinecraftBlockExaminer.b(material)) {
            return true;
        }
        if (!SpigotUtil.oG()) {
            return false;
        }
        return blockData instanceof Waterlogged && ((Waterlogged)blockData).isWaterlogged();
    }

    public static boolean d(Entity entity) {
        if (entity == null) {
            return false;
        }
        if (!SpigotUtil.oG()) {
            return entity instanceof Squid;
        }
        return entity instanceof WaterMob || entity.getType().name().equals(avn) || entity.getType().name().equals(avo) || entity.getType().name().equals(avp);
    }

    static {
        avi = nL.h("GSOEyMjthIROFkOuTmxz", -1151535823);
        avj = nL.h("uvSWNQ==", -1690521653);
        avk = nL.h("C7nYPgoOXsk=", -1188596746);
        avl = nL.h("rYLcKg==", 1734468825);
        avm = nL.h("4QU2dqi8og==", -1362359159);
        avn = nL.h("9RGMwwAb", 1748801398);
        avo = nL.h("veEegw==", -602333487);
        avp = nL.h("ARL2wr/+FA==", -1464376764);
        avq = nL.h("iyrg", -1866524910);
        avr = nL.h("LGHbKQ11jodahoclPkxKyw==", -1148067523);
        avs = nL.h("Ww4LvM0=", -1747638456);
        avt = nL.h("mK1R/C6IrS/Srw==", 1950176479);
        avu = nL.h("jt3U0qkUe8QLhkhd", -1420274766);
        avv = nL.h("axZOnIJkIRLbcH8=", 956136365);
        avw = nL.h("YzmUl0y00Jw=", 263997309);
        avx = nL.h("RrngVM/4P6PPCzY=", -814289454);
        avy = nL.h("4AK+cc0aWAc7", 1260367503);
        avz = nL.h("fSzZDPObCGV9phCIle9wOzJ5", -2097454048);
        avA = nL.h("WtAKc89TXoDdOYu9oW70vA==", 482490075);
        avB = nL.h("aAVh6yV0", 1905110377);
        avd = EnumSet.of(Material.LADDER, Material.VINE);
        ave = EnumSet.of(Material.WATER, Material.LAVA);
        avf = EnumSet.of(Material.SPRUCE_FENCE, Material.BIRCH_FENCE, Material.JUNGLE_FENCE, Material.ACACIA_FENCE, Material.DARK_OAK_FENCE);
        avg = EnumSet.of(Material.AIR, Material.CACTUS);
        Material material = avh = SpigotUtil.oG() ? Material.COBWEB : Material.valueOf((String)avq);
        if (!SpigotUtil.oG()) {
            ave.add(Material.valueOf((String)avi));
            ave.add(Material.valueOf((String)avr));
            avg.add(Material.valueOf((String)avi));
            avf.addAll(Lists.newArrayList((Object[])new Material[]{Material.valueOf((String)avs), Material.valueOf((String)avt), Material.valueOf((String)avu), Material.valueOf((String)avv)}));
        } else {
            try {
                avg.add(Material.valueOf((String)avw));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
            try {
                avd.add(Material.valueOf((String)avx));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
            avf.addAll(Lists.newArrayList((Object[])new Material[]{Material.valueOf((String)avy), Material.valueOf((String)avz), Material.valueOf((String)avA)}));
            for (Material material2 : Material.values()) {
                if (material2.name().startsWith(avB) || !material2.isBlock()) continue;
                try {
                    if (!(material2.createBlockData() instanceof Wall) && !(material2.createBlockData() instanceof Fence)) continue;
                    avf.add(material2);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }
    }
}

