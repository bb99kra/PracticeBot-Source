/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.level.CollisionGetter
 *  net.minecraft.world.level.PathNavigationRegion
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.NodeEvaluator
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.PathfindingContext
 *  net.minecraft.world.level.pathfinder.Target
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.mB;
import com.sheldera.practicebot.x.mD;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.PathNavigationRegion;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfindingContext;
import net.minecraft.world.level.pathfinder.Target;

public abstract class mz
extends NodeEvaluator {
    protected boolean canFloat;
    protected boolean canOpenDoors;
    protected boolean canPassDoors;
    protected boolean canWalkOverFences;
    protected PathfindingContext currentContext;
    protected int entityDepth;
    protected int entityHeight;
    protected int entityWidth;
    protected LivingEntity mob;
    protected mD mvmt;
    protected final Int2ObjectMap nodes = new Int2ObjectOpenHashMap();

    public boolean canFloat() {
        return this.canFloat;
    }

    public boolean canOpenDoors() {
        return this.canOpenDoors;
    }

    public boolean canPassDoors() {
        return this.canPassDoors;
    }

    public boolean canWalkOverFences() {
        return this.canWalkOverFences;
    }

    public void done() {
        this.currentContext = null;
        this.mob = null;
        this.mvmt = null;
    }

    protected Node getNode(BlockPos blockPos) {
        return this.getNode(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    protected Node getNode(int n2, int n3, int n4) {
        return (Node)this.nodes.computeIfAbsent(Node.createHash((int)n2, (int)n3, (int)n4), n5 -> new Node(n2, n3, n4));
    }

    public PathType getPathType(Mob mob, BlockPos blockPos) {
        return this.getPathType(new PathfindingContext((CollisionGetter)mob.level(), mob), blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    protected Target getTargetNodeAt(double d2, double d3, double d4) {
        return new Target(this.getNode(Mth.floor((double)d2), Mth.floor((double)d3), Mth.floor((double)d4)));
    }

    public void prepare(PathNavigationRegion pathNavigationRegion, LivingEntity livingEntity) {
        this.mob = livingEntity;
        this.mvmt = mD.from((Entity)livingEntity);
        this.currentContext = new mB((CollisionGetter)pathNavigationRegion, livingEntity);
        this.nodes.clear();
        this.entityWidth = Mth.floor((float)(livingEntity.getBbWidth() + 1.0f));
        this.entityHeight = Mth.floor((float)(livingEntity.getBbHeight() + 1.0f));
        this.entityDepth = Mth.floor((float)(livingEntity.getBbWidth() + 1.0f));
    }

    public void prepare(PathNavigationRegion pathNavigationRegion, Mob mob) {
        this.currentContext = new PathfindingContext((CollisionGetter)pathNavigationRegion, mob);
        this.mob = mob;
        this.nodes.clear();
        this.entityWidth = Mth.floor((float)(mob.getBbWidth() + 1.0f));
        this.entityHeight = Mth.floor((float)(mob.getBbHeight() + 1.0f));
        this.entityDepth = Mth.floor((float)(mob.getBbWidth() + 1.0f));
    }

    public void setCanFloat(boolean bl2) {
        this.canFloat = bl2;
    }

    public void setCanOpenDoors(boolean bl2) {
        this.canOpenDoors = bl2;
    }

    public void setCanPassDoors(boolean bl2) {
        this.canPassDoors = bl2;
    }

    public void setCanWalkOverFences(boolean bl2) {
        this.canWalkOverFences = bl2;
    }
}

