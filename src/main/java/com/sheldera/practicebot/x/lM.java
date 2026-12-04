/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.level.ChunkCache
 *  net.minecraft.world.level.ICollisionAccess
 *  net.minecraft.world.level.pathfinder.PathDestination
 *  net.minecraft.world.level.pathfinder.PathPoint
 *  net.minecraft.world.level.pathfinder.PathType
 *  net.minecraft.world.level.pathfinder.PathfinderAbstract
 *  net.minecraft.world.level.pathfinder.PathfindingContext
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lO;
import com.sheldera.practicebot.x.lQ;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.BlockPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.level.ChunkCache;
import net.minecraft.world.level.ICollisionAccess;
import net.minecraft.world.level.pathfinder.PathDestination;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.level.pathfinder.PathfinderAbstract;
import net.minecraft.world.level.pathfinder.PathfindingContext;

public abstract class lM
extends PathfinderAbstract {
    protected boolean j;
    protected boolean i;
    protected boolean h;
    protected boolean k;
    protected PathfindingContext b;
    protected int g;
    protected int f;
    protected int e;
    protected EntityLiving mob;
    protected lQ mvmt;
    protected final Int2ObjectMap d = new Int2ObjectOpenHashMap();

    public boolean f() {
        return this.j;
    }

    public boolean e() {
        return this.i;
    }

    public boolean d() {
        return this.h;
    }

    public boolean g() {
        return this.k;
    }

    public void b() {
        this.b = null;
        this.mob = null;
        this.mvmt = null;
    }

    protected PathPoint b(BlockPosition blockPosition) {
        return this.c(blockPosition.u(), blockPosition.v(), blockPosition.w());
    }

    protected PathPoint c(int n2, int n3, int n4) {
        return (PathPoint)this.d.computeIfAbsent(PathPoint.b((int)n2, (int)n3, (int)n4), n5 -> new PathPoint(n2, n3, n4));
    }

    public PathType a(EntityInsentient entityInsentient, BlockPosition blockPosition) {
        return this.a(new PathfindingContext((ICollisionAccess)entityInsentient.ao(), entityInsentient), blockPosition.u(), blockPosition.v(), blockPosition.w());
    }

    protected PathDestination b(double d2, double d3, double d4) {
        return new PathDestination(this.c(MathHelper.c((double)d2), MathHelper.c((double)d3), MathHelper.c((double)d4)));
    }

    public void prepare(ChunkCache chunkCache, EntityLiving entityLiving) {
        this.mob = entityLiving;
        this.mvmt = lQ.from((Entity)entityLiving);
        this.b = new lO((ICollisionAccess)chunkCache, entityLiving);
        this.d.clear();
        this.e = MathHelper.b((float)(entityLiving.dF() + 1.0f));
        this.f = MathHelper.b((float)(entityLiving.dG() + 1.0f));
        this.g = MathHelper.b((float)(entityLiving.dF() + 1.0f));
    }

    public void a(ChunkCache chunkCache, EntityInsentient entityInsentient) {
        this.b = new PathfindingContext((ICollisionAccess)chunkCache, entityInsentient);
        this.mob = entityInsentient;
        this.d.clear();
        this.e = MathHelper.b((float)(entityInsentient.dF() + 1.0f));
        this.f = MathHelper.b((float)(entityInsentient.dG() + 1.0f));
        this.g = MathHelper.b((float)(entityInsentient.dF() + 1.0f));
    }

    public void c(boolean bl2) {
        this.j = bl2;
    }

    public void b(boolean bl2) {
        this.i = bl2;
    }

    public void a(boolean bl2) {
        this.h = bl2;
    }

    public void d(boolean bl2) {
        this.k = bl2;
    }
}

