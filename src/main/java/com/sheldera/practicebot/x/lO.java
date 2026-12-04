/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.core.BlockPosition$MutableBlockPosition
 *  net.minecraft.server.level.WorldServer
 *  net.minecraft.tags.TagsBlock
 *  net.minecraft.tags.TagsFluid
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.monster.EntitySlime
 *  net.minecraft.world.level.IBlockAccess
 *  net.minecraft.world.level.ICollisionAccess
 *  net.minecraft.world.level.World
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.BlockCampfire
 *  net.minecraft.world.level.block.BlockDoor
 *  net.minecraft.world.level.block.BlockFenceGate
 *  net.minecraft.world.level.block.BlockLeaves
 *  net.minecraft.world.level.block.BlockMinecartTrackAbstract
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.IBlockData
 *  net.minecraft.world.level.block.state.properties.IBlockState
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.pathfinder.PathMode
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.PathTypeCache
 *  net.minecraft.world.level.pathfinder.PathfindingContext
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lz;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.tags.TagsBlock;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.ICollisionAccess;
import net.minecraft.world.level.World;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BlockCampfire;
import net.minecraft.world.level.block.BlockDoor;
import net.minecraft.world.level.block.BlockFenceGate;
import net.minecraft.world.level.block.BlockLeaves;
import net.minecraft.world.level.block.BlockMinecartTrackAbstract;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.level.block.state.properties.IBlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.PathMode;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathTypeCache;
import net.minecraft.world.level.pathfinder.PathfindingContext;

public class lO
extends PathfindingContext {
    private final PathTypeCache bOZ;
    private final ICollisionAccess bPa;
    private final BlockPosition bPb;
    private final BlockPosition.MutableBlockPosition bPc = new BlockPosition.MutableBlockPosition();

    public lO(ICollisionAccess iCollisionAccess, EntityLiving entityLiving) {
        super(iCollisionAccess, (EntityInsentient)new lz((EntityTypes<? extends EntitySlime>)EntityTypes.bp, entityLiving.ao()));
        this.bPa = iCollisionAccess;
        World world = entityLiving.ao();
        this.bOZ = world instanceof WorldServer ? ((WorldServer)world).N() : null;
        this.bPb = entityLiving.dK();
    }

    public IBlockData a(BlockPosition blockPosition) {
        return this.bPa.a_(blockPosition);
    }

    public PathType a(int n2, int n3, int n4) {
        BlockPosition.MutableBlockPosition mutableBlockPosition = this.bPc.d(n2, n3, n4);
        return this.bOZ == null ? lO.a((IBlockAccess)this.bPa, (BlockPosition)mutableBlockPosition) : this.bOZ.a((IBlockAccess)this.bPa, (BlockPosition)mutableBlockPosition);
    }

    public ICollisionAccess a() {
        return this.bPa;
    }

    public BlockPosition b() {
        return this.bPb;
    }

    static PathType a(IBlockAccess iBlockAccess, BlockPosition blockPosition) {
        IBlockData iBlockData = iBlockAccess.a_(blockPosition);
        Block block = iBlockData.b();
        if (iBlockData.l()) {
            return PathType.b;
        }
        if (!(iBlockData.a(TagsBlock.O) || iBlockData.a(Blocks.fV) || iBlockData.a(Blocks.uc))) {
            if (iBlockData.a(Blocks.rP)) {
                return PathType.f;
            }
            if (!iBlockData.a(Blocks.es) && !iBlockData.a(Blocks.pg)) {
                if (iBlockData.a(Blocks.qg)) {
                    return PathType.w;
                }
                if (iBlockData.a(Blocks.gr)) {
                    return PathType.x;
                }
                if (!iBlockData.a(Blocks.cn) && !iBlockData.a(Blocks.tQ)) {
                    Fluid fluid = iBlockData.y();
                    if (fluid.a(TagsFluid.b)) {
                        return PathType.i;
                    }
                    if (lO.a(iBlockData)) {
                        return PathType.o;
                    }
                    if (block instanceof BlockDoor) {
                        BlockDoor blockDoor = (BlockDoor)block;
                        if (((Boolean)iBlockData.c((IBlockState)BlockDoor.e)).booleanValue()) {
                            return PathType.r;
                        }
                        return blockDoor.b().c() ? PathType.s : PathType.t;
                    }
                    if (block instanceof BlockMinecartTrackAbstract) {
                        return PathType.l;
                    }
                    if (block instanceof BlockLeaves) {
                        return PathType.v;
                    }
                    if (iBlockData.a(TagsBlock.S) || iBlockData.a(TagsBlock.I) || block instanceof BlockFenceGate && !((Boolean)iBlockData.c((IBlockState)BlockFenceGate.b)).booleanValue()) {
                        return PathType.h;
                    }
                    if (!iBlockData.a(PathMode.a)) {
                        return PathType.a;
                    }
                    return fluid.a(TagsFluid.a) ? PathType.j : PathType.b;
                }
                return PathType.y;
            }
            return PathType.q;
        }
        return PathType.e;
    }

    static boolean a(IBlockData iBlockData) {
        return iBlockData.a(TagsBlock.aY) || iBlockData.a(Blocks.K) || iBlockData.a(Blocks.lF) || BlockCampfire.h((IBlockData)iBlockData) || iBlockData.a(Blocks.gk);
    }
}

